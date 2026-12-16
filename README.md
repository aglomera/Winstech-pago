# Winstech SoftPOS — protótipo demonstrativo (v3 Wi-Fi)

> ⚠️ **Versão de teste. Não está em produção, não movimenta dinheiro e não fala com bandeiras nem bancos.**
> A autorização é feita por um servidor local que **simula** uma adquirente.
> Use apenas cartões próprios ou com autorização do titular, em rede Wi-Fi de confiança.

Protótipo de SoftPOS: um app Android lê o cartão por NFC (fluxo EMV simplificado),
cifra o bloco de dados do cartão (equivalente ao campo 55 da ISO 8583) com
AES-256-GCM + RSA-2048 OAEP e envia para um servidor local, que decifra,
confere o valor e responde aprovado/recusado.

## Estrutura

| Pasta | Conteúdo |
|---|---|
| [`app/`](app/README.md) | App Android (APK demonstrativo) e como o SDK interno funciona |
| [`servidor/`](servidor/README.md) | Servidor Python que simula a adquirente |

## Como testar

1. No computador, confira o IP da rede local: o APK espera `192.168.1.109`.
2. Rode o servidor: `cd servidor && pip install cryptography && python server.py`
   (libere a porta TCP 8080 no firewall, só rede privada).
3. Instale o APK no celular (Android 8+, NFC), no mesmo Wi-Fi.
4. Abra o app, digite um valor, escolha cartão e aproxime.

### Sobre o APK neste repositório

O APK está em [`app/winstech-softpos-wifi-v3.apk.b64`](app/winstech-softpos-wifi-v3.apk.b64),
codificado em base64. Para recuperar o arquivo:

```bash
base64 -d app/winstech-softpos-wifi-v3.apk.b64 > winstech-softpos-wifi-v3.apk
```

## Chaves — leia antes

- A chave privada **real** do servidor **não está neste repositório** e nunca deve ser publicada.
- [`servidor/server-key.example.pem`](servidor/server-key.example.pem) é uma chave de
  **exemplo, gerada só para este repositório**, sem relação com o APK publicado:
  ela **não** decifra as mensagens do APK. Serve apenas para mostrar o formato.
- Para rodar o conjunto, gere seu próprio par de chaves, coloque a privada como
  `servidor/server-key.pem` (fora do Git — já está no `.gitignore`) e embuta a
  pública correspondente no app.

## O que é real e o que é cenográfico

- **Real:** leitura EMV por NFC, cifragem e chamada ao servidor.
- **Cenográfico:** saldos, extrato, bancos, Open Finance e Pix na tela.
- **Não valida o criptograma do cartão**, não autentica o aparelho, usa HTTP
  sem TLS na rede local e não tem certificação PCI. Não use em produção.

Detalhes completos nos READMEs do [app](app/README.md) e do [servidor](servidor/README.md).
