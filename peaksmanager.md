# PeaksManager releases for Exordium Modern

PeaksManager reads this file to find the latest compatible Fabric JAR. For each release, use the version and Minecraft predicate from `fabric.mod.json`, the GitHub release timestamp, the download URL, and the JAR’s SHA-256. Keep earlier entries so PeaksManager can recognize installed versions.

```json
{
  "schema": 1,
  "id": "exordium",
  "releases": [
    {
      "minecraft": "~26.4",
      "version": "1.3.0",
      "publishedAt": "2026-12-15T07:29:38Z",
      "url": "https://github.com/Peaks2000/Modern-Exordium/releases/download/1.3.0/exordium-modern-fabric-1.3.0-mc26.4.jar",
      "sha256": "123551579919eaeebd4c66539b2cd95a4837222d29218dc1fb8e440b5d11c6fa"
    },
    {
      "minecraft": "~26.4",
      "version": "1.2.0",
      "publishedAt": "2026-12-08T18:50:37Z",
      "url": "https://github.com/Peaks2000/Modern-Exordium/releases/download/1.2.0/exordium-modern-fabric-1.2.0-mc26.4.jar",
      "sha256": "f7b70513b85ec1c21a5378d40b25b3af931eb16e10c17ec0299bf83dcde40119"
    },
    {
      "minecraft": "~26.3",
      "version": "0.1.1",
      "publishedAt": "2026-11-26T19:52:55Z",
      "url": "https://github.com/Peaks2000/Modern-Exordium/releases/download/0.1.1/exordium-modern-fabric-0.1.1-mc26.3.jar",
      "sha256": "a0a1d86e2d2254c069a520fc0927681fc04e1daad20c7d04758f10c38bee9416"
    },
    {
      "minecraft": "~26.3",
      "version": "0.1",
      "publishedAt": "2026-11-26T18:12:37Z",
      "url": "https://github.com/Peaks2000/Modern-Exordium/releases/download/0.1/exordium-modern-fabric-0.1-mc26.3.jar",
      "sha256": "f81dcd1bb91fd392858b4ff059ff21d47464a1cf7ea787d38401b2d20b247225"
    }
  ]
}
```
