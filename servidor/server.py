"""Adquirente SIMULADA. Não grava PAN. Requer: pip install cryptography"""
import base64, json, secrets, time
from pathlib import Path
from http.server import BaseHTTPRequestHandler, HTTPServer
from cryptography.hazmat.primitives import hashes, serialization as ser
from cryptography.hazmat.primitives.asymmetric import rsa, padding
from cryptography.hazmat.primitives.ciphers.aead import AESGCM

KEY_FILE = Path(__file__).with_name("server-key.pem")
if KEY_FILE.exists():
    KEY = ser.load_pem_private_key(KEY_FILE.read_bytes(), password=None)
else:
    KEY = rsa.generate_private_key(public_exponent=65537, key_size=2048)  # produção: HSM
    KEY_FILE.write_bytes(KEY.private_bytes(
        ser.Encoding.PEM, ser.PrivateFormat.PKCS8, ser.NoEncryption()))
SEEN = set()

def tlv(d):
    i, out = 0, {}
    while i < len(d):
        tag = d[i]; i += 1
        if tag & 0x1F == 0x1F:
            while True:
                b = d[i]; i += 1; tag = tag << 8 | b
                if not b & 0x80: break
        n = d[i]; i += 1
        if n > 0x80:
            k = n - 0x80; n = int.from_bytes(d[i:i+k], "big"); i += k
        out[tag] = d[i:i+n]; i += n
    return out

def authorize(r):
    if r["txId"] in SEEN or abs(time.time()*1000 - r["ts"]) > 120_000:
        raise ValueError("replay ou mensagem expirada")
    b = base64.b64decode
    k = KEY.decrypt(b(r["key"]), padding.OAEP(padding.MGF1(hashes.SHA1()), hashes.SHA256(), None))
    de55 = AESGCM(k).decrypt(b(r["iv"]), b(r["data"]), f'{r["txId"]}|{r["amount"]}|{r["ts"]}'.encode())
    SEEN.add(r["txId"])
    t = tlv(de55)
    if int(t[0x9F02].hex()) != r["amount"]: raise ValueError("valor divergente")
    pan = t[0x5A].hex().rstrip("f") if 0x5A in t else t[0x57].hex().split("d")[0]
    luhn = sum(sum(divmod(int(c)*(1 + i % 2), 10)) for i, c in enumerate(reversed(pan))) % 10 == 0
    arqc = t[0x9F27][0] & 0xC0 == 0x80
    ok = luhn and arqc
    return {"code": "00" if ok else "05", "simulado": True,
            "authCode": secrets.token_hex(3).upper() if ok else None,
            "cartao": f"**** {pan[-4:]}", "aid": t[0x84].hex().upper(),
            "atc": t[0x9F36].hex(), "tags": [f"{x:X}" for x in t], "bytesCampo55": len(de55)}

class H(BaseHTTPRequestHandler):
    def do_GET(self):
        if self.path != "/": return self.send_error(404)  # nunca expor a pasta (chave privada)
        out = Path(__file__).with_name("index.html").read_bytes()
        self.send_response(200); self.send_header("Content-Type", "text/html; charset=utf-8"); self.end_headers()
        self.wfile.write(out)
    def do_POST(self):
        try:
            n = int(self.headers["Content-Length"])
            if self.path != "/authorize" or n > 8192: raise ValueError("requisição inválida")
            status, res = 200, authorize(json.loads(self.rfile.read(n)))
        except Exception as e:
            status, res = 400, {"erro": type(e).__name__}
        print(res)
        out = json.dumps(res, indent=1).encode()
        self.send_response(status); self.send_header("Content-Type", "application/json"); self.end_headers()
        self.wfile.write(out)

print("PUBLIC_KEY =", base64.b64encode(KEY.public_key().public_bytes(
    ser.Encoding.DER, ser.PublicFormat.SubjectPublicKeyInfo)).decode())
print("Computador: http://127.0.0.1:8080 | celular (mesmo Wi-Fi): http://192.168.1.109:8080")
HTTPServer(("0.0.0.0", 8080), H).serve_forever()
