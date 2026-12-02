# Meu Planner — projeto Android (base inicial)

Este pacote preserva a interface HTML original do Meu Planner 2.0 e prepara a estrutura para empacotamento com Capacitor.

## Requisitos
- Node.js 24 ou superior
- Android Studio 2026.1.4 ou superior e Android SDK
- JDK gerenciado pelo Android Studio

## Gerar o projeto Android
Abra o terminal nesta pasta e execute:

```bash
npm install
npx cap add android
npx cap sync android
npx cap open android
```

No Android Studio, aguarde a sincronização do Gradle. Para testar, conecte um celular com depuração USB ativada ou use um emulador.

## Gerar APK
No Android Studio, use **Build > Generate Signed Bundle / APK > APK**. Crie e guarde com segurança uma chave de assinatura (keystore). Todas as versões futuras precisam ser assinadas com a mesma chave e usar um `versionCode` maior.

## Dados individuais
A versão HTML original usa `localStorage` com a chave `meuPlannerV2`. Dentro do app, esse armazenamento pertence à instalação no próprio aparelho. Não existe conta nem sincronização entre usuários. Antes de distribuir amplamente, implemente exportação/importação e teste migração/backup para evitar perda de dados.

## Atualizações online
O arquivo `www/update-config.js` contém a verificação inicial de atualizações. Configure `MANIFEST_URL` com um endereço HTTPS público. Publique nesse endereço um `latest.json` semelhante a:

```json
{
  "version": "1.0.1",
  "downloadUrl": "https://SEU-SERVIDOR/MeuPlanner-1.0.1.apk",
  "notes": "Melhorias e correções."
}
```

Ao encontrar uma versão mais nova, o app mostra um aviso e um link para baixar o APK. A instalação continua dependendo da confirmação do usuário no Android; o app não consegue atualizar-se silenciosamente. O APK deve ser assinado com a mesma chave, ter `versionCode` incrementado e ser distribuído por HTTPS.

## Observações importantes
- O endereço do manifesto ainda é um placeholder e precisa ser configurado antes de compilar uma versão com atualizações online.
- O verificador de atualização é uma base inicial; antes de distribuir publicamente, valide o fluxo de download/instalação em aparelhos reais e adicione verificação de integridade do arquivo (por exemplo, SHA-256) no processo de distribuição.
- A interface atual do assistente realiza análises locais; uma IA generativa real exigirá backend seguro, sem chave de API embutida no APK.
- Não publique uma atualização com uma nova chave de assinatura: isso impede que o Android reconheça o APK como atualização do app existente.
