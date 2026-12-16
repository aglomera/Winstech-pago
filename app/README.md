# App Winstech SoftPOS (demonstrativo) — v3 Wi-Fi

> Protótipo com adquirente simulada. Não movimenta dinheiro. Use apenas cartões próprios ou com autorização do titular.

## 1. Visão geral

App Android (pacote `com.winstech.app`, Android 8.0 ou superior, NFC obrigatório) com duas camadas:

| Camada | Onde está | Função |
|---|---|---|
| Interface | `assets/index.html`, em uma WebView | Telas, valores, extrato, bancos |
| Nativa | `MainActivity` | Ponte `window.Android`: NFC, pagamento, notificações |
| SDK | `br.softpos.sdk` | Lê o cartão, cifra os dados e chama o servidor |

### O que é real e o que é cenográfico

- **Real:** leitura do cartão por NFC, cifragem e chamada ao servidor.
- **Cenográfico:** saldos, extrato, bancos, Open Finance e o Pix (QR aleatório, aprovado sozinho após 6 s).
- **Crédito e débito** são só rótulos da tela. O SDK recebe apenas o valor.
- O banco de destino não é enviado ao servidor. Nada é salvo ao fechar o app.

## 2. Como o SDK funciona

A interface pública imita a de um SDK comercial:

```kotlin
val softPos = SoftPos(activity, Config(url, chavePublica, allowDebug))
softPos.startPayment(centavos) { resultado ->
    // Result.Done(approved, response) ou Result.Failed(reason)
}
```

Componentes: `SoftPos` (orquestração), `EmvReader` (conversa com o cartão), `Tlv` (formato dos dados EMV), `Config` e `Result`.

### Fluxo de uma cobrança

1. Valida o valor, o NFC e o endereço (HTTPS ou `http://192.168.1.109:8080/`).
2. Liga o modo leitor (NFC-A e NFC-B) e espera o cartão.
3. `SELECT 2PAY.SYS.DDF01`: pergunta quais aplicações de pagamento o cartão tem.
4. `SELECT AID`: escolhe a de maior prioridade.
5. `GET PROCESSING OPTIONS`: envia os dados do terminal pedidos pelo cartão.
6. `READ RECORD`: lê os registros indicados pelo cartão.
7. `GENERATE AC`: se ainda não houver criptograma, pede um ao chip.
8. Monta o bloco de dados EMV (equivalente ao campo 55 da ISO 8583).
9. Cifra, envia ao servidor e devolve o resultado à tela.

## 3. Dados extraídos e enviados

Só as tags desta lista saem do aparelho, sempre cifradas.

### Vindos do cartão

| Tag | Dado | Sensibilidade |
|---|---|---|
| `5A` | Número completo do cartão (PAN) | **Alta** |
| `57` | Equivalente à trilha 2: PAN, validade, código de serviço e dados discricionários | **Alta** |
| `5F24` | Data de validade | Alta |
| `5F34` | Número de sequência do cartão | Média |
| `84` | AID (bandeira e produto) | Baixa |
| `82` | Capacidades do cartão (AIP) | Baixa |
| `9F26` | Criptograma gerado pelo chip | Alta |
| `9F27` | Tipo do criptograma (CID) | Baixa |
| `9F36` | Contador de transações (ATC) | Média |
| `9F10` | Dados da aplicação do emissor | Média |
| `9F6E` | Formato do dispositivo (cartão, celular, relógio) | Baixa |

Nem todo cartão devolve todas as tags.

### Gerados pelo terminal

| Tag | Dado | Valor no app |
|---|---|---|
| `9F02` / `9F03` | Valor / valor adicional | cobrança / zero |
| `5F2A` / `9F1A` | Moeda / país | 986 (BRL) / 076 (Brasil) |
| `9A` / `9C` | Data / tipo da transação | hoje / compra |
| `9F37` | Número imprevisível | 4 bytes aleatórios |
| `95` | Resultados de verificação | zerado |
| `9F33`, `9F34`, `9F35` | Capacidades, verificação do portador, tipo de terminal | fixos, sem PIN |

### O que não é enviado

- Nome do portador e demais tags fora da lista. Se o cartão os incluir nos registros, passam pela memória e são descartados.
- CVV impresso no verso e senha: o app não tem acesso a eles.

## 4. Proteção dos dados

- **AES-256-GCM** cifra o bloco EMV, com uma chave nova por cobrança.
- **RSA-2048 OAEP** protege essa chave com a chave pública do servidor.
- `txId`, valor e horário são autenticados: alterá-los invalida a mensagem.
- Os buffers com dados do cartão são zerados após o uso.
- O app não grava o número do cartão.

## 5. Como ele simula um SDK real, e o que falta

| Aspecto | Este SDK | SDK de produção |
|---|---|---|
| Leitura EMV | Um fluxo genérico | Kernel certificado por bandeira |
| Autenticação do cartão (SDA/DDA/CDA) | Não faz | Obrigatória conforme o kernel |
| Senha / verificação do portador | Não há | Conforme valor e regras |
| Criptograma | Não é validado | Validado pelo emissor |
| Autorização | Script local | Adquirente, bandeira e banco |
| Chaves | Arquivo `.pem` | HSM e rotação |
| Integridade do aparelho | Desligada nesta build | Atestação contínua |
| Certificação | Nenhuma | PCI MPoC e homologação das bandeiras |

### Limitações desta build

- É uma build de depuração: a checagem de root e ADB existe no código, mas está desativada.
- Se o cartão não informar o `9F27`, o SDK preenche `80` por conta própria.
- A resposta do servidor não é assinada: o app confia em qualquer `code: "00"` vindo do endereço configurado.
- O endereço do servidor é fixo no APK.

## 6. Instalação e uso

1. Desinstale o app original, se estiver no celular, e instale o APK.
2. Inicie o servidor (veja o README do servidor) no mesmo Wi-Fi.
3. Abra o app, digite o valor, escolha cartão e aproxime.

## 7. Erros comuns

| Mensagem | Causa provável |
|---|---|
| Falha de leitura ou rede | Cartão afastado cedo, servidor parado, IP ou firewall |
| Servidor recusou (400) | Relógios com mais de 2 min de diferença, chave diferente ou dados incompletos |
| Nenhuma aplicação de pagamento | O cartão não é de pagamento por aproximação |
| Cartão recusou o comando / Dados EMV incompletos | Cartão não compatível com o fluxo simplificado |
| Ative o NFC | NFC desligado |
