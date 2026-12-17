<img src="src/main/resources/icon.png" alt="Exordium logo" align="right" width="160">

# Modern Exordium

**Exordium Modern** brings Exordium's configurable HUD frame-rate limit to Minecraft Java 26.3, 26.4 and 26.4.1 on Fabric. It frees up CPU and GPU time for rendering the world.

Version 1.3.1 adds support for 26.4.1 and restores default HUD settings if the settings section is null. The mod stores settings locally in `config/exordium.json` and sends no telemetry.

Download the JAR from [GitHub Releases](https://github.com/Peaks2000/Modern-Exordium/releases) and place it in your instance's `mods` folder alongside [Fabric API](https://modrinth.com/mod/fabric-api). Mod Menu provides access to the settings.

Original Exordium was created by tr7zw and katietheqt. Peaks2000 co-created Exordium Modern and maintains the 26.3 port. [Original repository](https://github.com/tr7zw/Exordium)

## Compatibility

__This is still work in progress software! There will be issues, please report them!__

### Affected vanilla features

- Overlays except Vignette (Pumpkin, freezing, spyglass, portal...)
- Hotbar (all parts of it)
- Crosshair
- Bossbars
- Debug Screen (F3 Menu)
- Titles
- Scoreboard
- Chat

### Compatibility reported by upstream Exordium

- Sodium
- Iris
- Optifine
- AppleSkin
- Better Ping Display
- Chat Heads
- Detail Armor Bar
- WTHIT (What the hell is that?)
- JourneyMap
- ToroHealth Damage Indicator
- BetterF3

### Not compatible

- VulkanMod

### Screen setting notice

This feature is still not done (disabled by default) and has mainly transparency issues. It heavily speeds up mods like REI (Roughly Enough Items), but with visual issues.

## License

See the [license included with Exordium](LICENSE).
