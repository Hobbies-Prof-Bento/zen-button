# 🔧 Notas Técnicas - Zen Button

> **Atenção:** este documento descreve a primeira versão do app, que forçava a parada do WhatsApp. A versão atual (1.0.3) bloqueia com uma VPN local (`WhatsAppVpnService`): só o WhatsApp e o WhatsApp Business passam por ela, e o tráfego deles fica parado no próprio aparelho, sem servidor externo.

## 📋 Contexto do Problema

A ideia era um app para bloquear/desbloquear o WhatsApp rapidamente, similar a um toggle de Wi-Fi ou Bluetooth no painel de notificações. O objetivo é evitar o uso comercial do WhatsApp após o expediente.

## 🎯 Solução Implementada

### Abordagem Escolhida: Quick Settings Tile + Force Stop

A primeira versão usou um **TileService** que aparece no painel rápido de notificações e utiliza `ActivityManager.killBackgroundProcesses()` para forçar a parada do WhatsApp.

### Por que não outras abordagens?

#### ❌ Opção 1: PackageManager.setApplicationEnabledSetting()
```kotlin
pm.setApplicationEnabledSetting(
    WHATSAPP_PACKAGE,
    PackageManager.COMPONENT_ENABLED_STATE_DISABLED_USER,
    0
)
```
**Problema:** Requer permissões de sistema (`CHANGE_COMPONENT_ENABLED_STATE`) que apps normais não têm acesso. Só funciona com apps de sistema ou com root.

#### ❌ Opção 2: Bloquear Dados de Rede
```kotlin
// Requer permissões de sistema
ConnectivityManager.setProcessDefaultNetwork()
```
**Problema:** APIs de rede restritas. Além disso, o WhatsApp poderia continuar funcionando offline.

#### ❌ Opção 3: Device Admin / Device Policy Manager
```kotlin
DevicePolicyManager.setApplicationRestrictions()
```
**Problema:** Requer que o app seja administrador do dispositivo, o que é invasivo e o usuário precisa conceder permissões especiais.

#### ✅ Opção 4: Force Stop (Implementada)
```kotlin
ActivityManager.killBackgroundProcesses(WHATSAPP_PACKAGE)
```
**Vantagens:**
- Não requer permissões especiais perigosas
- Funciona em apps normais
- Efeito imediato (para processos em segundo plano)

**Limitações:**
- Não impede que o usuário reabra o WhatsApp manualmente
- `killBackgroundProcesses()` tem efeito limitado em Android 8+
- É mais um "lembrete" do que um bloqueio absoluto

## 🏗️ Arquitetura do App

### Componentes Principais

```
zen_button/
├── WhatsAppToggleTileService.kt    # Quick Settings Tile
├── MainActivity.kt                  # Interface principal
├── WhatsAppBlocker.kt              # Lógica de bloqueio
└── AndroidManifest.xml             # Configurações e permissões
```

### Fluxo de Funcionamento

1. **Usuário toca no tile**
   ```
   onClick() → blockWhatsApp() / unblockWhatsApp()
   ```

2. **Bloqueio**
   ```
   forceStopWhatsApp() → killBackgroundProcesses()
   WhatsAppBlocker.setBlocked(true)
   saveBlockedState(true)
   updateTileState()
   ```

3. **Desbloqueio**
   ```
   WhatsAppBlocker.setBlocked(false)
   saveBlockedState(false)
   updateTileState()
   ```

### Persistência de Estado

Usamos `SharedPreferences` para salvar o estado:
```kotlin
val prefs = getSharedPreferences("ZenButtonPrefs", MODE_PRIVATE)
prefs.edit().putBoolean("whatsapp_blocked", blocked).apply()
```

## 🔒 Permissões Utilizadas

### KILL_BACKGROUND_PROCESSES
```xml
<uses-permission android:name="android.permission.KILL_BACKGROUND_PROCESSES" />
```
- **Nível**: Normal (não requer aprovação explícita do usuário)
- **Uso**: Permite chamar `killBackgroundProcesses()`
- **Limitação**: Só mata processos em segundo plano, não o processo principal

### QUERY_ALL_PACKAGES
```xml
<uses-permission android:name="android.permission.QUERY_ALL_PACKAGES" />
```
- **Nível**: Normal
- **Uso**: Permite verificar se o WhatsApp está instalado
- **Nota**: Necessário em Android 11+ devido a restrições de visibilidade de pacotes

## 🎨 Design e UX

### Material Design 3
- Cores baseadas no WhatsApp (verde #25D366)
- Feedback visual claro (verde = ativo, vermelho = bloqueado)
- Ícones simples e reconhecíveis

### Estados do Tile

| Estado | Cor | Label | Tile.STATE |
|--------|-----|-------|------------|
| Bloqueado | Ativo/Colorido | "WhatsApp Bloqueado" | STATE_ACTIVE |
| Desbloqueado | Inativo/Cinza | "WhatsApp Ativo" | STATE_INACTIVE |

## ⚠️ Limitações Conhecidas

### 1. killBackgroundProcesses() é Fraco

A partir do Android 8.0 (API 26), esta API tem efeito muito limitado:
- Só mata processos que não estão em foreground
- O sistema pode reiniciar o processo automaticamente
- Não impede que o app seja reaberto

**Fonte:** [Android Developers - Background Execution Limits](https://developer.android.com/about/versions/oreo/background)

### 2. Não é um Bloqueio "Real"

O app não pode:
- Impedir que o usuário abra o WhatsApp
- Desabilitar o app completamente
- Bloquear notificações de forma programática

### 3. Requer Ação Manual em Alguns Casos

Se `killBackgroundProcesses()` falhar, o app abre as configurações do WhatsApp para o usuário forçar a parada manualmente.

## 🚀 Melhorias Futuras

### 1. Accessibility Service (Mais Invasivo)

Poderia usar um `AccessibilityService` para:
- Detectar quando o WhatsApp é aberto
- Automaticamente voltar para a tela inicial
- Mostrar um aviso ao usuário

**Código exemplo:**
```kotlin
class WhatsAppBlockerAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent) {
        if (event.packageName == "com.whatsapp" && isBlocked()) {
            performGlobalAction(GLOBAL_ACTION_HOME)
            showToast("WhatsApp está bloqueado!")
        }
    }
}
```

**Problema:** Requer permissões de acessibilidade, que são sensíveis e o Google pode rejeitar na Play Store.

### 2. Usage Stats + Foreground Service

Usar `UsageStatsManager` para monitorar o uso do WhatsApp e um `ForegroundService` para verificar periodicamente:

```kotlin
class WhatsAppMonitorService : Service() {
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        startForeground(NOTIFICATION_ID, createNotification())
        startMonitoring()
        return START_STICKY
    }
    
    private fun startMonitoring() {
        handler.postDelayed({
            if (isWhatsAppInForeground() && isBlocked()) {
                killWhatsApp()
            }
            startMonitoring()
        }, 1000)
    }
}
```

**Problema:** Consome bateria e requer notificação permanente.

### 3. Device Admin (Mais Poderoso)

Tornar o app um Device Admin para ter controle total:

```kotlin
class ZenButtonDeviceAdmin : DeviceAdminReceiver() {
    // Pode bloquear apps completamente
}
```

**Problema:** Muito invasivo, difícil de remover, usuários podem não confiar.

### 4. Agendamento com WorkManager

Adicionar agendamento automático:

```kotlin
class ScheduledBlockWorker(context: Context, params: WorkerParameters) 
    : Worker(context, params) {
    
    override fun doWork(): Result {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        if (hour >= 18 || hour < 9) {
            blockWhatsApp()
        } else {
            unblockWhatsApp()
        }
        return Result.success()
    }
}
```

## 🧪 Testes Recomendados

### Teste 1: Bloqueio Básico
1. Abra o WhatsApp
2. Toque no tile para bloquear
3. Verifique se o WhatsApp fecha

### Teste 2: Persistência
1. Bloqueie o WhatsApp
2. Reinicie o dispositivo
3. Verifique se o tile ainda mostra "bloqueado"

### Teste 3: Desbloqueio
1. Com WhatsApp bloqueado
2. Toque no tile para desbloquear
3. Abra o WhatsApp normalmente

### Teste 4: Múltiplos Toggles
1. Alterne entre bloqueado/desbloqueado várias vezes
2. Verifique se o estado é consistente

## 📊 Comparação com Alternativas

| Solução | Efetividade | Facilidade | Invasividade | Bateria |
|---------|-------------|------------|--------------|---------|
| Force Stop (atual) | ⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐ | ⭐⭐⭐⭐⭐ |
| Accessibility Service | ⭐⭐⭐⭐ | ⭐⭐⭐ | ⭐⭐⭐⭐ | ⭐⭐⭐ |
| Device Admin | ⭐⭐⭐⭐⭐ | ⭐⭐ | ⭐⭐⭐⭐⭐ | ⭐⭐⭐⭐ |
| Foreground Service | ⭐⭐⭐ | ⭐⭐⭐ | ⭐⭐⭐ | ⭐⭐ |

## 🎓 Aprendizados

1. **Android tem fortes restrições de segurança**: Apps não podem controlar outros apps facilmente
2. **killBackgroundProcesses() é limitado**: Mas é o melhor que temos sem permissões especiais
3. **UX é importante**: Mesmo com limitações técnicas, um bom design ajuda
4. **Transparência é chave**: Melhor ser honesto sobre as limitações do que prometer o impossível

## 📚 Referências

- [Android Quick Settings Tile](https://developer.android.com/develop/ui/views/quicksettings-tiles)
- [ActivityManager](https://developer.android.com/reference/android/app/ActivityManager)
- [Background Execution Limits](https://developer.android.com/about/versions/oreo/background)
- [Material Design 3](https://m3.material.io/)

---

**Conclusão:** O app fornece uma solução prática dentro das limitações do Android, servindo mais como um "lembrete" para não usar o WhatsApp do que um bloqueio absoluto. Para necessidades mais rigorosas, o usuário deveria considerar soluções de controle parental ou Digital Wellbeing nativo do Android.
