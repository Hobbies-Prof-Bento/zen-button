# Como Fazer Teste Interno no Google Play

O teste interno permite distribuir o app para até 100 testadores antes da publicação oficial. Funciona mesmo enquanto sua conta ainda está sendo verificada pelo Google.

## Passo 1 - Criar a Versão de Teste Interno

1. No Google Play Console, acesse seu app **Zen Button**
2. No menu lateral, vá em **Versão > Testes > Teste interno**
3. Clique em **Criar nova versão**
4. Se pedir para configurar o App Signing, aceite o **Google Play App Signing** (recomendado)
5. Faça upload do arquivo **`ZenButton-release.aab`** (está na sua Área de Trabalho)
6. Em **Nome da versão**, deixe o padrão ou coloque: `1.0.0`
7. Em **Notas da versão**, escreva:

```
Versão 1.0 - Teste interno

- Bloqueie WhatsApp e WhatsApp Business separadamente
- Dois tiles independentes no painel rápido
- Botão de liberar na notificação
- VPN local, sem coleta de dados
```

8. Clique em **Revisar versão**
9. Clique em **Iniciar lançamento para teste interno**

## Passo 2 - Adicionar Testadores

1. No menu lateral, vá em **Versão > Testes > Teste interno**
2. Clique na aba **Testadores**
3. Clique em **Criar lista de e-mails**
4. Nome da lista: `Testadores MetaBee`
5. Adicione os e-mails das pessoas que vão testar (incluindo o seu)
6. Clique em **Salvar alterações**
7. Marque a lista criada e clique em **Salvar alterações** novamente

## Passo 3 - Preencher Requisitos Mínimos

O Google exige algumas informações antes de liberar até o teste interno:

### Política de Privacidade

1. No menu lateral, vá em **Política > Política de privacidade do app**
2. Cole a URL: `https://hobbies-prof-bento.github.io/zen-button-privacy/`
3. Salve

### Acesso ao App

1. Vá em **Política > Conteúdo do app > Acesso ao app**
2. Selecione **Todas as funcionalidades estão disponíveis sem acesso restrito**
3. Salve

### Anúncios

1. Vá em **Política > Conteúdo do app > Anúncios**
2. Selecione **Não, meu app não contém anúncios**
3. Salve

### Classificação de Conteúdo

1. Vá em **Política > Conteúdo do app > Classificação do conteúdo**
2. Clique em **Iniciar questionário**
3. Coloque o email: `contato@metabee.tec.br`
4. Categoria: **Utilitário**
5. Responda "Não" para todas as perguntas (violência, sexual, drogas, etc.)
6. O resultado será **Livre**
7. Confirme a classificação

### Público-Alvo

1. Vá em **Política > Conteúdo do app > Público-alvo e conteúdo**
2. Faixa etária: marque **18 anos ou mais** (mais simples, evita regras de COPPA)
3. Salve

### Categorização do App

1. Vá em **Política > Conteúdo do app > Categoria do app e dados de contato**
2. Categoria: **Ferramentas** ou **Produtividade**
3. Email de contato: `contato@metabee.tec.br`
4. Salve

### Ficha da Loja (mínimo)

1. Vá em **Presença na loja > Ficha principal da loja**
2. Preencha:
   - **Nome do app:** Zen Button
   - **Descrição curta:** Bloqueie a internet do WhatsApp com um toque. Sem mensagens, sem notificações.
   - **Descrição completa:** (pode copiar a descrição curta por enquanto)
3. **Ícone do app:** Faça upload do `store-icon-512.png` da pasta do projeto
4. **Feature graphic (1024x500):** Obrigatória — crie uma imagem simples com fundo verde e texto "Zen Button"
5. **Screenshots:** Mínimo de 2 prints do app no celular
6. Salve

## Passo 4 - Compartilhar o Link de Teste

1. Volte em **Versão > Testes > Teste interno > Testadores**
2. Copie o **link de convite** que aparece na parte inferior
3. Envie esse link para os testadores por email, WhatsApp, etc.
4. Os testadores devem:
   - Abrir o link no celular
   - Aceitar o convite de teste
   - Instalar o app pela Play Store (aparece como "Teste interno")

## Dicas Importantes

- O teste interno é aprovado **automaticamente** (sem revisão manual do Google)
- Pode levar **até 1 hora** para o link de teste ficar disponível após criar a versão
- Os testadores precisam ter conta Google e estar na lista de emails
- O app aparece como **"Somente para testadores"** na Play Store
- Você pode atualizar o app fazendo upload de um novo AAB a qualquer momento
- Quando sua identidade for verificada, basta promover a versão de teste interno para produção

## Se Precisar de Feature Graphic (1024x500)

Caso não tenha uma imagem 1024x500, crie uma simples:
- Fundo verde (#4CAF50)
- Texto branco centralizado: "Zen Button"
- Subtítulo: "Paz digital com um toque"

Pode usar o Canva (canva.com) gratuitamente para criar em 2 minutos.
