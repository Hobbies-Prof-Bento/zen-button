# Zen Button

App Android que corta a internet só do WhatsApp com um toque no painel rápido. Nenhuma mensagem chega e nenhuma notificação aparece, enquanto o resto do celular continua funcionando normalmente. Ao liberar, as mensagens que ficaram paradas chegam.

![Um toque e o WhatsApp para de tocar](imagens/um-toque.png)

> **Versão 1.0.3, em acesso antecipado na Google Play.** Para entrar no teste, use o [formulário de acesso antecipado](https://forms.gle/GY1W6SYfpToyHQvFA). Vídeo de apresentação: https://www.youtube.com/watch?v=0VyOzYt2l0I

## Para quem é

Para quem usa o WhatsApp para trabalhar e quer uma pausa de verdade depois do expediente, no almoço ou no fim de semana, sem desinstalar nada e sem mexer nas configurações do sistema. O WhatsApp e o WhatsApp Business são controlados separadamente: dá para silenciar o do trabalho e deixar o pessoal livre, ou o contrário.

## Como usar

![Fica no painel rápido, junto do Wi-Fi e da lanterna](imagens/atalho-no-painel-rapido.png)

1. Abra o Zen Button uma vez e aceite o pedido de VPN do Android (é assim que o bloqueio funciona; nada sai do celular).
2. Arraste o painel de notificações para baixo e toque no lápis para editar.
3. Adicione o atalho **"Zen WhatsApp"** e, se usar, **"Zen WA Business"**.
4. Pronto: um toque bloqueia, outro libera. O atalho mostra "WA Bloqueado" ou "WA Livre".

Também dá para bloquear e liberar pelos botões da tela do app.

## Como funciona

![Como o bloqueio funciona](imagens/como-funciona.png)

O app cria uma **VPN local, dentro do próprio aparelho**, usando o `VpnService` do Android. Só o WhatsApp e o WhatsApp Business passam por ela; o tráfego deles fica parado ali, e os outros apps seguem direto para a internet. Por isso o WhatsApp não precisa ser fechado nem desativado: ele só fica sem conexão até você liberar.

- A VPN roda como serviço em primeiro plano, com uma notificação fixa enquanto algo estiver bloqueado.
- Se o sistema encerrar o serviço, ele é reagendado; depois de reiniciar o celular, o bloqueio volta sozinho se estava ligado.
- Se você desligar a VPN pelas configurações do Android, o app libera tudo.

## Privacidade

O app não coleta, não transmite e não guarda dados. Não há servidor externo nem rastreamento: a VPN existe só para segurar o tráfego do WhatsApp dentro do celular. Política de privacidade: https://hobbies-prof-bento.github.io/zen-button-privacy/

![Funciona sem mandar nada para fora do celular](imagens/privacidade.png)

## Para desenvolvedores

- **Requisitos:** Android 7.0 ou superior (API 24), alvo Android 15 (API 35). Kotlin e Gradle.
- **Compilar:** o passo a passo completo, inclusive sem Android Studio, está em [COMO_COMPILAR.md](COMO_COMPILAR.md). Publicação e teste interno: [COMO_PUBLICAR_GOOGLE_PLAY.md](COMO_PUBLICAR_GOOGLE_PLAY.md) e [COMO_TESTE_INTERNO.md](COMO_TESTE_INTERNO.md).

```
app/src/main/java/com/metabee/zenbutton/
  MainActivity.kt                  tela do app e pedido de permissão da VPN
  WhatsAppBlocker.kt               guarda o estado de cada um (bloqueado ou livre)
  WhatsAppVpnService.kt            a VPN local, o serviço em primeiro plano e a volta após reiniciar
  WhatsAppToggleTileService.kt     atalho "Zen WhatsApp" no painel rápido
  WhatsAppBusinessTileService.kt   atalho "Zen WA Business" no painel rápido
```

O [NOTAS_TECNICAS.md](NOTAS_TECNICAS.md) e o [GUIA_DE_USO.md](GUIA_DE_USO.md) contam a história do projeto e descrevem em parte a primeira versão, que forçava a parada do WhatsApp.

### Versão de release

As senhas de assinatura não ficam no repositório. Crie um arquivo `keystore.properties` na raiz (ele já está no `.gitignore`):

```
storePassword=SUA_SENHA
keyAlias=zen-button
keyPassword=SUA_SENHA
```

## Licença

MIT, ver `LICENSE`.

## Autor

Clístenes Grizafis Bento · [MetaBee](https://metabee.tec.br)
