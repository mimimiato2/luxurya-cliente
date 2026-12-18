# Luxury Client (Fabric 1.21.1)

## Compilar
    ./gradlew build        # .jar em build/libs/luxury-client-0.1.0.jar
Requer JDK 21. Coloque o .jar em .minecraft/mods junto com Fabric API.

## Uso
RIGHT SHIFT abre a GUI. Abas: modulos, HUD, combate, visual, performance, Backgrounds, Totems, 3D Swords.

## O que ja funciona
GUI em grade com toggle/busca/filtro, profiles (salvos em config/luxury/profiles.json), Edit HUD (arrastar),
modulos: Keystrokes, Clicks, FPS, Ping, Armor, Effects, Coordinates, Target HUD, Movement, Combo, Totem Counter,
Inventory HUD, Saturation, Time Dial, Latency Graph; tela de Backgrounds com slider; seletor de Totems e de Swords.

## Falta implementar (precisa de Mixins)
- Clicks/Combo: chamar Modules.click(true/false) e atualizar Modules.combo via mixins em MinecraftClient/ClientPlayerInteractionManager
- Custom Totems / Totem Pops: mixin em GameRenderer.showFloatingItem e ParticleManager
- 3D Swords: resource pack com modelos JSON por item + troca via Config.swordModel
- View Model / Motion Blur / Time Changer / Drop Prevention: mixins em HeldItemRenderer, PostEffect (shader), ClientWorld, PlayerEntity.dropSelectedItem
- Scoreboard, Now Playing, Waypoint, Local GIF
- Texturas de wallpapers e totems: coloque PNGs em assets/luxury/textures/gui/bg e textures/totem/2d
