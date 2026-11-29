# Como Compilar e Instalar o Zen Button

Guia completo para compilar o APK **sem Android Studio**, usando apenas linha de comando no Windows.

## Passo 1 - Instalar JDK 17

O Android Gradle Plugin requer JDK 17.

1. Crie a pasta de destino:

```powershell
New-Item -ItemType Directory -Force -Path "C:\Android"
```

2. Baixe o JDK 17 (Adoptium/Temurin):

```powershell
Invoke-WebRequest -Uri "https://api.adoptium.net/v3/binary/latest/17/ga/windows/x64/jdk/hotspot/normal/eclipse" -OutFile "C:\Android\jdk17.zip" -UseBasicParsing
```

3. Extraia:

```powershell
Expand-Archive -Path "C:\Android\jdk17.zip" -DestinationPath "C:\Android\jdk17_temp" -Force
$jdkDir = Get-ChildItem "C:\Android\jdk17_temp" | Select-Object -First 1
Move-Item "$($jdkDir.FullName)" "C:\Android\jdk-17" -Force
Remove-Item "C:\Android\jdk17_temp" -Recurse -Force
Remove-Item "C:\Android\jdk17.zip" -Force
```

4. Confirme:

```powershell
C:\Android\jdk-17\bin\java.exe -version
```

## Passo 2 - Instalar Android SDK (Command Line Tools)

1. Baixe o Android Command Line Tools:

```powershell
New-Item -ItemType Directory -Force -Path "C:\Android\cmdline-tools"
Invoke-WebRequest -Uri "https://dl.google.com/android/repository/commandlinetools-win-11076708_latest.zip" -OutFile "C:\Android\cmdline-tools.zip" -UseBasicParsing
```

2. Extraia:

```powershell
Expand-Archive -Path "C:\Android\cmdline-tools.zip" -DestinationPath "C:\Android\cmdline-tools" -Force
Move-Item "C:\Android\cmdline-tools\cmdline-tools" "C:\Android\cmdline-tools\latest" -Force
Remove-Item "C:\Android\cmdline-tools.zip" -Force
```

3. Instale as plataformas e build tools:

```powershell
$env:JAVA_HOME = "C:\Android\jdk-17"
echo "y" | C:\Android\cmdline-tools\latest\bin\sdkmanager.bat --sdk_root=C:\Android "platforms;android-34" "build-tools;34.0.0" "platform-tools"
```

## Passo 3 - Instalar Gradle

1. Baixe o Gradle 8.2:

```powershell
Invoke-WebRequest -Uri "https://services.gradle.org/distributions/gradle-8.2-bin.zip" -OutFile "C:\Android\gradle-8.2.zip" -UseBasicParsing
```

2. Extraia:

```powershell
Expand-Archive -Path "C:\Android\gradle-8.2.zip" -DestinationPath "C:\Android" -Force
Remove-Item "C:\Android\gradle-8.2.zip" -Force
```

## Passo 4 - Gerar Gradle Wrapper no Projeto

Na pasta do projeto `zen_button`:

```powershell
$env:JAVA_HOME = "C:\Android\jdk-17"
C:\Android\gradle-8.2\bin\gradle.bat wrapper --gradle-version 8.2
```

Isso cria os arquivos `gradlew.bat`, `gradlew` e `gradle/wrapper/`.

## Passo 5 - Configurar local.properties

Crie o arquivo `local.properties` na raiz do projeto:

```powershell
Set-Content -Path "local.properties" -Value "sdk.dir=C\:\\Android"
```

## Passo 6 - Compilar o APK

```powershell
$env:JAVA_HOME = "C:\Android\jdk-17"
$env:ANDROID_HOME = "C:\Android"
.\gradlew.bat assembleDebug
```

O APK sai em:

```
app\build\outputs\apk\debug\app-debug.apk
```

Para copiar para aArea de Trabalho:

```powershell
Copy-Item "app\build\outputs\apk\debug\app-debug.apk" "$env:USERPROFILE\Desktop\ZenButton.apk"
```

## Passo 7 - Instalar no Celular

### Transferir o APK

Escolha uma das formas:

- **USB**: Conecte o celular via cabo e copie `ZenButton.apk`
- **Google Drive**: Suba o arquivo e baixe no celular
- **E-mail / Telegram**: Envie o arquivo para si mesmo e abra no celular

### Permitir fontes desconhecidas

1. No celular, va em **Configuracoes > Seguranca** (ou Aplicativos)
2. Ative **Instalar apps desconhecidos** para o app que voce vai usar para abrir o APK (ex: Gerenciador de Arquivos, Chrome, etc.)

### Instalar

1. Toque no arquivo `ZenButton.apk`
2. Confirme a instalacao
3. Abra o app **Zen Button**

## Passo 8 - Configurar o App no Celular

1. **Ativar Acessibilidade**: O app vai pedir. Toque no botao, encontre "Zen Button" na lista e ative
2. **Aprovar VPN**: Na primeira vez que bloquear, o Android pede permissao para a VPN local. Aceite
3. **Adicionar Tile**: Arraste o painel de notificacoes, toque no icone de editar (lapis), e adicione "WhatsApp Zen"
4. **Pronto!** Use o tile no painel rapido para bloquear/liberar o WhatsApp

## Recompilar Apos Alteracoes

Se voce fizer alteracoes no codigo, basta repetir o Passo 6:

```powershell
$env:JAVA_HOME = "C:\Android\jdk-17"
$env:ANDROID_HOME = "C:\Android"
.\gradlew.bat assembleDebug
```

## Estrutura Instalada

```
C:\Android\
  jdk-17\              <- JDK 17
  cmdline-tools\       <- Android SDK tools
  platforms\            <- Android Platform 34
  build-tools\          <- Build Tools 34.0.0
  platform-tools\       <- ADB e ferramentas
  gradle-8.2\           <- Gradle
```

Espaco total em disco: ~1.5 GB.

## Solucao de Problemas

**Erro "SDK not found"**
- Verifique se `local.properties` existe na raiz do projeto com `sdk.dir=C\:\\Android`

**Erro "JAVA_HOME not set"**
- Execute `$env:JAVA_HOME = "C:\Android\jdk-17"` antes de compilar

**Erro de compilacao Kotlin**
- Limpe o cache: `.\gradlew.bat clean` e tente novamente
