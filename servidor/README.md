# Servidor SoftPOS Winstech (adquirente simulada)

> Faz o papel de adquirente em um MVP. Não fala com bandeiras nem bancos e não movimenta dinheiro.

## 1. Arquivos

| Arquivo | Função |
|---|---|
| `server.py` | Servidor HTTP e regras de autorização |
| `server-key.pem` | Chave privada RSA que abre as mensagens do app |
| `index.html` | A tela do app, para ver no navegador |

## 2. Como executar

1. Confira o IP do computador (`ipconfig` no Windows, `ip a` no Linux). O APK espera `192.168.1.109`.
2. `pip install cryptography`
3. `python server.py`
4. Libere a porta TCP 8080 no firewall, apenas para rede privada.
5. No celular, abra `http://192.168.1.109:8080`. Se a página carregar, a rede está certa.

No computador, abra `http://127.0.0.1:8080`. No navegador a aproximação é simulada e não chama `/authorize`.

## 3. Rotas

| Rota | Resposta |
|---|---|
| `GET /` | `index.html` |
| `POST /authorize` | Resultado da autorização (corpo de até 8192 bytes) |

Qualquer outro `GET` recebe 404, para a chave privada nunca ser servida.

### Requisição

```json
{
  "txId": "UUID da cobrança",
  "amount": 1234,
  "ts": 1797400000000,
  "key": "chave AES cifrada com RSA (base64)",
  "iv": "vetor do AES-GCM (base64)",
  "data": "bloco EMV cifrado (base64)"
}
```

`amount` é em centavos e `ts` em milissegundos.

### Resposta aprovada

```json
{
  "code": "00",
  "simulado": true,
  "authCode": "93D508",
  "cartao": "**** 1111",
  "aid": "A0000000031010",
  "atc": "0001",
  "tags": ["9F02", "5A", "9F27", "84", "9F36"],
  "bytesCampo55": 37
}
```

`code: "05"` significa recusada. Falhas de processamento retornam HTTP 400 com `{"erro": "NomeDaExceção"}`.

## 4. Regras de autorização, em ordem

1. Recusa `txId` repetido ou mensagem com mais de 2 minutos de diferença de relógio.
2. Abre a chave AES com a chave privada (RSA-OAEP, SHA-256, MGF1 com SHA-1).
3. Decifra o bloco com AES-GCM, conferindo `txId|amount|ts`.
4. Interpreta o formato TLV.
5. Exige que o valor da tag `9F02` seja igual a `amount`.
6. Obtém o número do cartão da tag `5A` ou, na falta dela, da `57`.
7. Aprova se o número passa no algoritmo de Luhn e o `9F27` indica ARQC.

O `authCode` é aleatório.

## 5. Dados e armazenamento

- Nada é gravado em disco.
- O número completo existe só em memória durante o processamento. O console mostra os 4 últimos dígitos.
- Em memória ficam apenas os `txId` já usados, que se perdem ao reiniciar.

## 6. Limitações (não usar em produção)

- **Não valida o criptograma.** Qualquer mensagem bem formada com um número que passe no Luhn é aprovada, mesmo sem cartão.
- **Não autentica o aparelho.** A chave pública está no APK, então outro programa pode montar uma cobrança.
- **HTTP sem TLS.** O bloco EMV vai cifrado, mas a resposta pode ser lida ou forjada na rede.
- **Chave privada em arquivo sem senha.** Não publique nem compartilhe esta pasta.
- **Sem estornos, limites, conciliação ou banco de dados.**
- **Atende uma requisição por vez.**

## 7. Para chegar perto de um ambiente real

HTTPS, chaves em HSM, autenticação e atestação do app, resposta assinada, integração com um adquirente certificado (que envia o campo 55 ao emissor) e conformidade PCI. Na prática, o caminho usual é usar o SDK certificado de um adquirente, para o número do cartão não passar pelo seu código.
