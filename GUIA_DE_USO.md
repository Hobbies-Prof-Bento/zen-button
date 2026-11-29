# 📱 Zen Button - Guia Completo de Uso

> **Atenção:** partes deste guia descrevem a primeira versão do app, que forçava a parada do WhatsApp. Na versão atual (1.0.3) o bloqueio é feito por uma VPN local no próprio aparelho: o WhatsApp não precisa ser fechado, ele só fica sem internet até você liberar, e aí as mensagens paradas chegam.

## 🎯 O que é o Zen Button?

O **Zen Button** é um aplicativo Android que permite bloquear e desbloquear o WhatsApp rapidamente através de um botão no painel de notificações (Quick Settings). Ideal para quem usa o WhatsApp comercialmente e precisa "desligar" o app após o expediente.

## 🚀 Como Instalar

### Pré-requisitos
- Android Studio instalado
- Dispositivo Android com versão 7.0 (API 24) ou superior
- Cabo USB ou emulador Android

### Passos de Instalação

1. **Abra o projeto no Android Studio**
   - File > Open
   - Navegue até a pasta `zen_button`
   - Clique em OK

2. **Conecte seu dispositivo**
   - Ative o modo desenvolvedor no seu Android
   - Conecte via USB ou use um emulador

3. **Execute o app**
   - Clique no botão "Run" (▶️) no Android Studio
   - Ou use o atalho: Shift + F10

4. **Aguarde a instalação**
   - O Gradle irá compilar o projeto
   - O app será instalado automaticamente no seu dispositivo

## ⚙️ Configuração Inicial

### Passo 1: Adicionar o Tile ao Painel Rápido

1. Abra o app **Zen Button** instalado
2. Leia as instruções na tela
3. Arraste o painel de notificações para baixo (duas vezes)
4. Toque no ícone de **editar** (lápis/caneta)
5. Procure o tile **"WhatsApp Zen"**
6. Arraste-o para a área ativa dos tiles
7. Toque em "Concluir" ou volte

### Passo 2: Testar o Funcionamento

1. Abra o painel rápido de notificações
2. Localize o tile "WhatsApp Zen"
3. Toque nele para testar

## 📖 Como Usar no Dia a Dia

### Para Bloquear o WhatsApp

1. Arraste o painel de notificações
2. Toque no tile **"WhatsApp Zen"**
3. O tile ficará **ativo** (colorido)
4. O WhatsApp será forçado a parar
5. Você verá uma notificação: "WhatsApp bloqueado"

**O que acontece:**
- O WhatsApp fecha imediatamente
- Processos em segundo plano são encerrados
- Notificações param de chegar

### Para Desbloquear o WhatsApp

1. Arraste o painel de notificações
2. Toque no tile **"WhatsApp Zen"** novamente
3. O tile ficará **inativo** (cinza)
4. Você verá: "WhatsApp desbloqueado"
5. Agora você pode abrir o WhatsApp normalmente

## 🔧 Funcionalidades

### Quick Settings Tile
- **Estado Ativo** (Bloqueado): Tile colorido, WhatsApp parado
- **Estado Inativo** (Desbloqueado): Tile cinza, WhatsApp funcionando

### Interface do App
- Visualize o status atual do WhatsApp
- Botão para bloquear/desbloquear
- Feedback visual claro com cores

### Persistência
- O estado (bloqueado/desbloqueado) é salvo
- Permanece mesmo após reiniciar o dispositivo

## ⚠️ Limitações Importantes

### O que o app FAZ:
✅ Força a parada do WhatsApp  
✅ Encerra processos em segundo plano  
✅ Fornece acesso rápido via Quick Settings  
✅ Mantém o estado salvo  

### O que o app NÃO FAZ:
❌ Não impede que você abra o WhatsApp manualmente  
❌ Não bloqueia permanentemente (você pode reabrir o app)  
❌ Não tem agendamento automático (ainda)  
❌ Não funciona com WhatsApp Business (por padrão)  

### Por que essas limitações?

Apps normais no Android não têm permissão para:
- Desabilitar completamente outros apps
- Bloquear permanentemente aplicativos
- Controlar o sistema sem permissões especiais

**Solução atual:** O app força a parada do WhatsApp, o que é suficiente para a maioria dos casos de uso. Se você precisar de bloqueio mais rigoroso, seria necessário root ou permissões de administrador do dispositivo.

## 🛠️ Solução de Problemas

### O WhatsApp não para quando toco no tile

**Solução:**
1. O app tentará forçar a parada automaticamente
2. Se não funcionar, abrirá as configurações do WhatsApp
3. Toque manualmente em "Forçar parada"

### O tile não aparece no painel

**Solução:**
1. Certifique-se de que o app está instalado
2. Reinicie o dispositivo
3. Verifique se adicionou o tile corretamente

### O WhatsApp volta a funcionar sozinho

**Comportamento esperado:**
- O app força a parada, mas não impede que você reabra o WhatsApp
- É uma solução "soft" para lembrar você de não usar o app
- Para bloqueio mais rigoroso, considere usar apps de controle parental

### Permissões negadas

**Solução:**
1. Vá em Configurações > Apps > Zen Button
2. Verifique as permissões concedidas
3. O app precisa de: "Matar processos em segundo plano"

## 🎨 Personalizações Futuras

Ideias para melhorar o app:

- [ ] **Agendamento automático**: Bloquear/desbloquear em horários específicos
- [ ] **Suporte ao WhatsApp Business**: Adicionar opção para escolher qual WhatsApp bloquear
- [ ] **Widget**: Adicionar widget na tela inicial
- [ ] **Estatísticas**: Mostrar quanto tempo o WhatsApp ficou bloqueado
- [ ] **Modo Zen**: Integração com modo "Não Perturbe" do Android
- [ ] **Múltiplos apps**: Bloquear outros apps além do WhatsApp

## 💡 Dicas de Uso

### Rotina Recomendada

**Fim do expediente (18h):**
1. Toque no tile para bloquear
2. WhatsApp para de funcionar
3. Você tem paz mental

**Início do expediente (9h):**
1. Toque no tile para desbloquear
2. WhatsApp volta a funcionar
3. Você está pronto para trabalhar

### Uso com Automação

Você pode combinar este app com apps de automação como:
- **Tasker**: Automatizar o bloqueio por horário
- **MacroDroid**: Criar regras personalizadas
- **Automate**: Fluxos de automação

## 📞 Suporte

### Problemas Conhecidos

1. **killBackgroundProcesses() tem efeito limitado**: Em versões mais recentes do Android, esta API tem menos poder. O app faz o melhor possível dentro das limitações do sistema.

2. **Não funciona como "bloqueio total"**: Por design de segurança do Android, apps normais não podem bloquear outros apps completamente.

### Melhorias Possíveis

Para um bloqueio mais efetivo, você poderia:
- Usar um app de controle parental (requer permissões de administrador)
- Configurar o Digital Wellbeing do Android
- Usar o modo "Foco" nativo do Android 12+

## 📄 Informações Técnicas

- **Linguagem**: Kotlin
- **Min SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **Arquitetura**: Quick Settings Tile Service
- **Armazenamento**: SharedPreferences

## 🔐 Privacidade

- ✅ Nenhum dado é coletado
- ✅ Nenhuma conexão com internet
- ✅ Tudo funciona localmente
- ✅ Código aberto e auditável

---

**Zen Button** - Seu controle de paz digital 🧘‍♂️

*Desenvolvido com foco em simplicidade e eficiência*
