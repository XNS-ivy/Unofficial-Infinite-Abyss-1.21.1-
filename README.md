# Unofficial Infinite Abyss (1.21.1 NeoForge)

![Minecraft Version](https://img.shields.io/badge/Minecraft-1.21.1-brightgreen.svg)
![NeoForge Version](https://img.shields.io/badge/NeoForge-21.1.65-blue.svg)
![Java Version](https://img.shields.io/badge/Java-21-orange.svg)

An unofficial port of the popular **Infinite Abyss** mod to **Minecraft 1.21.1** running on **NeoForge**. Dive into deep, unexplored underground dimensions filled with unique flora, dangerous creatures, ancient structures, powerful gear, and challenging bosses!

---

## 🌌 Features

- 🌋 **7 Unique Underground Dimensions**: Explore distinct layers beneath the world, each with its own fog, sky effects, biomes, and environmental challenges (Depth Sickness, Freezing, and Ethereal Resistance).
- ⚔️ **Custom Weapons & Tools**: Craft and wield powerful equipment like Cursed Opal tools, Violet Diamond Drills, Shield Breakers, Charya Shooters, and Frozen Wither Ranged Launchers.
- 🛡️ **Armor Sets & Materials**: Protect yourself with Ancient Prismetal, Ancient Shadowgem, Astarium, Cursed Opal, and Guardian Armors.
- 👹 **Custom Mobs & Bosses**: Battle dangerous creatures such as Chomper, Mushroom Spider, Spiked Horror, Tempest of Flame, Lightning Ghost, and the terrifying Frozen Wither boss.
- 🧪 **Potions & Magic**: Brew Cold Resistance and Depth Resistance potions to survive the harshest environments.
- 🔮 **Enhancing Table**: Upgrade and enhance your equipment with custom slot interaction and enchantment mechanics.

---

## 📝 1.8.5 Changelog & Porting Highlights

- **Minecraft 1.21.1 & NeoForge 21.1.65 Support**: Full port to Modern Java 21 & NeoForge 1.21.1 API.
- **Server Performance Optimization**: Removed old legacy global tick updates for depth sickness.
- **Vanilla Freezing Mechanics**: Updated custom freeze effect to utilize native Minecraft 1.21.1 freezing mechanics (`TicksFrozen`).
- **Complete Deobfuscation**: Cleaned up legacy Searge mappings (`f_...`, `m_...`) to official Mojang Mappings.

---

## 📥 Installation

1. Install **Minecraft 1.21.1**.
2. Install **NeoForge 21.1.65** or higher.
3. Download the latest `infinite_abyss-1.8.5.jar` from the releases / Modrinth page.
4. Place the `.jar` file into your `.minecraft/mods` folder.
5. Launch Minecraft and start your abyss exploration!

---

## ⚙️ Building from Source

To compile the mod yourself:

```powershell
git clone https://github.com/your-repo/Unofficial-Infinite-Abyss-1.21.1.git
cd Unofficial-Infinite-Abyss-1.21.1
.\gradlew.bat build
```

The compiled mod JAR will be located at `build/libs/infinite_abyss-1.8.5.jar`.

---

## 📜 Credits & Disclaimer

- **Original Creator**: Dreamcritting
- **Modrinth Name**: `Unofficial Infinite Abyss`
- **Disclaimer**: This is an unofficial community port updated for Minecraft 1.21.1 NeoForge. All original assets and designs belong to the original author.
