# Como Publicar o Zen Button no Google Play

## Passo 1 - Criar Conta de Desenvolvedor

1. Acesse [play.google.com/console](https://play.google.com/console)
2. Faca login com sua conta Google
3. Pague a taxa unica de **US$ 25** (~R$ 125)
4. Preencha seus dados de desenvolvedor
5. Aguarde a verificacao (pode levar ate 48h)

## Passo 2 - Criar o App no Console

1. No Google Play Console, clique em **"Criar app"**
2. Preencha:
   - **Nome do app:** Zen Button
   - **Idioma padrao:** Portugues (Brasil)
   - **App ou jogo:** App
   - **Gratuito ou pago:** Gratuito
3. Aceite as declaracoes e clique em **Criar app**

## Passo 3 - Preencher a Ficha da Loja

No menu lateral, va em **Presenca na loja > Ficha principal da loja**:

### Textos

- **Nome do app:** Zen Button
- **Descricao curta (80 caracteres):**
  Bloqueie a internet do WhatsApp com um toque. Sem mensagens, sem notificacoes.
- **Descricao completa (4000 caracteres):**

```
Zen Button corta a internet do WhatsApp com um unico toque no painel rapido do Android.

Quando ativado:
- Nenhuma mensagem chega
- Nenhuma notificacao aparece
- E como se o celular estivesse sem rede
- Voce pode continuar usando todos os outros apps normalmente

Quando desativado:
- O WhatsApp volta a funcionar normalmente
- Suas mensagens pendentes chegam

Como funciona:
O Zen Button cria uma VPN local no seu dispositivo que bloqueia apenas o trafego do WhatsApp. Nenhum dado e enviado para servidores externos. O app nao coleta nenhuma informacao pessoal.

Ideal para:
- Momentos de foco e produtividade
- Descanso digital
- Quando voce precisa de paz sem desligar o celular
- Controlar o tempo gasto no WhatsApp

Facil de usar:
1. Abra o app uma vez para autorizar
2. Adicione o atalho ao painel rapido
3. Toque para bloquear, toque para liberar

Nenhuma configuracao complicada. Sem anuncios. Sem coleta de dados.
```

### Imagens

- **Icone do app (512x512):** Use o arquivo `store-icon-512.png` da pasta do projeto
- **Feature graphic (1024x500):** Crie uma imagem com fundo verde (#4CAF50) e o texto "Zen Button - Paz digital com um toque"
- **Screenshots:** Tire prints do app no celular (minimo 2)
  - Print com o status "WhatsApp livre"
  - Print com o status "WhatsApp BLOQUEADO"
  - Print do tile no painel rapido

## Passo 4 - Politica de Privacidade

1. Hospede o arquivo `PRIVACY_POLICY.md` em algum lugar publico. Opcoes:
   - **GitHub Pages:** Suba o repositorio no GitHub e ative o Pages
   - **Google Sites:** Crie uma pagina gratuita em sites.google.com
   - **Qualquer site:** Cole o conteudo em uma pagina HTML publica
2. No Google Play Console, va em **Politica > Politica de privacidade do app**
3. Cole a URL da pagina onde a politica esta hospedada

## Passo 5 - Declaracoes de Permissoes

### VPN Service

No Google Play Console, va em **Conteudo do app > Permissoes e APIs que acessam informacoes confidenciais**.

Quando perguntado sobre o uso de VpnService, declare:

> O Zen Button usa a VpnService do Android para criar uma VPN local no dispositivo do usuario. A VPN bloqueia exclusivamente o trafego de rede dos pacotes com.whatsapp e com.whatsapp.w4b (WhatsApp e WhatsApp Business). Nenhum trafego e roteado para servidores externos. Nenhum dado e coletado, inspecionado ou armazenado. A VPN opera inteiramente no dispositivo.

### Foreground Service (Special Use)

Quando perguntado sobre FOREGROUND_SERVICE_SPECIAL_USE:

> O servico em primeiro plano e necessario para manter a VPN local ativa enquanto o bloqueio do WhatsApp esta habilitado. Uma notificacao persistente e exibida ao usuario indicando o status do bloqueio e oferecendo um botao para desativar.

## Passo 6 - Classificacao do Conteudo

1. Va em **Conteudo do app > Classificacao do conteudo**
2. Preencha o questionario do IARC
3. O app nao tem conteudo violento, sexual ou de jogos de azar, entao a classificacao sera **Livre**

## Passo 7 - Enviar o APK

1. No menu lateral, va em **Versao > Producao**
2. Clique em **Criar nova versao**
3. O Google vai sugerir usar o **App Signing do Google Play** - aceite (recomendado)
4. Faca upload do arquivo `ZenButton-release.apk` da sua Area de Trabalho
5. Preencha as **Notas da versao:**

```
Versao 1.0 - Lancamento inicial

- Bloqueie a internet do WhatsApp com um toque
- Atalho no painel rapido do Android
- Botao de liberar na notificacao
- Sem anuncios, sem coleta de dados
```

6. Clique em **Revisar versao** e depois **Iniciar lancamento para producao**

## Passo 8 - Aguardar Revisao

- A primeira revisao pode levar de **3 a 7 dias**
- Apps com VpnService passam por revisao manual adicional
- Se o Google pedir mais informacoes, responda explicando que a VPN e local
- Apos aprovacao, o app aparece na Play Store

## Arquivos Importantes

| Arquivo | Uso |
| --- | --- |
| `ZenButton-release.apk` | APK assinado para upload na Play Store |
| `store-icon-512.png` | Icone 512x512 para a ficha da loja |
| `PRIVACY_POLICY.md` | Politica de privacidade (hospedar online) |
| `zen-button-release.keystore` | Chave de assinatura - **NAO PERCA ESTE ARQUIVO** |

## IMPORTANTE - Seguranca da Keystore

- **NUNCA perca** o arquivo `zen-button-release.keystore`
- **NUNCA compartilhe** a senha da keystore. Ela fica no arquivo `keystore.properties` (fora do Git), com as linhas `storePassword=`, `keyAlias=zen-button` e `keyPassword=`
- Faca **backup** da keystore em local seguro
- Se perder a keystore, voce nao consegue mais atualizar o app na Play Store
- Troque a senha para algo mais seguro antes de publicar

## Custos

- **Conta de desenvolvedor:** US$ 25 (taxa unica, para sempre)
- **Hospedar politica de privacidade:** Gratis (GitHub Pages ou Google Sites)
- **Publicacao:** Gratuita
