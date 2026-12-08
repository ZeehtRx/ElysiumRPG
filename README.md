# Elysium RPG

A turn-based pixel-art RPG built with **JavaFX**, **FXML**, and **Maven**.

![Java](https://img.shields.io/badge/Java-25-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-25.0.5-blue)
![Maven](https://img.shields.io/badge/Maven-3.9%2B-C71A36)
![Platform](https://img.shields.io/badge/Platform-Windows-0078D4)

Elysium RPG is a desktop RPG where you create a hero, explore the town, fight enemies that change with the time of day, manage equipment and items, and build a character through turn-based battles.

The project was built as an Object-Oriented Programming course project and focuses on clean separation between game logic, UI controllers, and rendering.

---

## Preview

| Town | Battle |
| --- | --- |
| ![Town screen](docs/screenshots/town.png) | ![Battle screen](docs/screenshots/battle.png) |

| Character Creation | Pixel Art Sheets |
| --- | --- |
| ![Character creation](docs/screenshots/character-creation.png) | ![Heroes and enemies](docs/screenshots/heroes-enemies.png) |

---

## Features

- **4 playable jobs** with different stats, silhouettes, and battle sprites:
  - Warrior
  - Mage
  - Archer
  - Rogue
- **5 JavaFX FXML screens**:
  - Character creation
  - Town
  - Battle
  - Shop
  - Inventory
- **Turn-based combat** with attack, skill, item, and escape actions.
- **12 enemy types** with different stats and behaviours.
- **19 shop items**: potions, ethers, elixir, weapons, and armor.
- **Equipment system**: equip weapons and armor directly from the inventory.
- **Time-of-day system**: Pagi → Siang → Sore → Malam, with different enemy pools.
- **Rest system**: rest in town to advance time and recover 20% HP/MP.
- **Battle animations**: idle, attack, skill cast, hit flash, death fade, and damage numbers.
- **Pixel-art rendering** with external PNG assets and procedural fallback sprites.
- **Responsive JavaFX UI** using FXML layouts and CSS styling.

---

## Download

The portable Windows build is available here:

**[Download ElysiumRPG.zip](https://github.com/ZeehtRx/ElysiumRPG/raw/main/release/ElysiumRPG.zip)**

Requirements:

- Windows 10 or Windows 11 (64-bit)
- No Java installation required for the portable build

Extract the ZIP, then run:

```text
ElysiumRPG\ElysiumRPG.exe
```

> Keep the `app` and `runtime` folders next to `ElysiumRPG.exe`. Do not move the EXE by itself.

---

## Tech Stack

| Technology | Version |
| --- | --- |
| Java | 25+ |
| JavaFX | 25.0.5 |
| Maven | 3.9+ |
| UI | FXML + CSS |
| Packaging | `jpackage` |

---

## Run from Source

### Requirements

- JDK 25 or newer
- Maven 3.9 or newer

### Start the game

```bash
mvn clean javafx:run
```

### Run the FXML and sprite smoke test

```bash
mvn javafx:run -DmainClass=com.elysium.rpg.FxmlSmokeTest
```

The smoke test validates:

- all FXML screens load correctly
- all hero sprites can be generated
- all enemy sprites can be generated
- all item icons can be generated

---

## Build the Windows EXE

Run:

```text
build-exe.bat
```

The script will:

1. Close any running `ElysiumRPG.exe`
2. Compile the project with Maven
3. Create the Windows app image with `jpackage`
4. Create the portable ZIP

Output:

```text
dist\ElysiumRPG\ElysiumRPG.exe
dist\ElysiumRPG.zip
```

---

## Project Structure

```text
ElysiumRPG/
├─ src/
│  └─ main/
│     ├─ java/com/elysium/rpg/
│     │  ├─ RpgApplication.java          JavaFX entry point
│     │  ├─ FxmlSmokeTest.java           FXML + sprite smoke test
│     │  ├─ gfx/
│     │  │  ├─ PixelSpriteFactory.java   sprite loading and fallback rendering
│     │  │  ├─ SpriteAnimator.java       frame-based battle animation
│     │  │  └─ ItemIconCell.java         item icon list cell
│     │  ├─ model/
│     │  │  ├─ Character.java            shared stats and JavaFX properties
│     │  │  ├─ Player.java               player composition
│     │  │  ├─ Enemy.java                abstract enemy base class
│     │  │  ├─ Item.java                 abstract item base class
│     │  │  ├─ Itemable.java             item contract
│     │  │  ├─ Battle.java               battle logic
│     │  │  └─ ...
│     │  └─ ui/
│     │     ├─ GameState.java            shared session state
│     │     ├─ SceneNavigator.java       scene switching
│     │     └─ *Controller.java          screen controllers
│     └─ resources/com/elysium/rpg/
│        ├─ assets/                      PNG sprites, sheets, backgrounds, effects
│        ├─ css/rpg.css                  application styling
│        └─ views/*.fxml                 screen layouts
├─ docs/screenshots/                     README images
├─ release/ElysiumRPG.zip                portable build
├─ build-exe.bat                         Windows packaging script
├─ pom.xml
└─ README.md
```

---

## Architecture

### Composition

`Player` uses composition: it owns a `Character` and delegates stat handling to it. This keeps player-specific behaviour separate from the shared character model.

### Inheritance and polymorphism

The model layer uses targeted inheritance:

- `Enemy` is an abstract class.
- 12 enemy types extend `Enemy` and override sprite and behaviour methods.
- `Item` is an abstract class.
- `Potion`, `Ether`, `Elixir`, `Weapon`, and `Armor` extend `Item`.
- `Itemable` defines the common item contract used by battle and inventory code.

Because the UI works with the base type `Enemy` and the interface `Itemable`, behaviour is selected at runtime through method overriding instead of many `instanceof` checks.

### Rendering

`PixelSpriteFactory` first tries to load a PNG from the resource assets. If the asset is missing, it falls back to procedural pixel-art patterns generated in code. This makes the game easy to re-skin without breaking the build.

### State management

`GameState` stores the active player, battle, and time of day. Controllers read and update this shared state while `SceneNavigator` handles transitions between screens.

---

## Gameplay Notes

- Enemy pools change based on the current time of day.
- Resting advances time and restores HP/MP.
- Weapons and armor can be equipped from the inventory.
- Consumables can be used inside and outside battle.
- Equipment bonuses are applied during damage calculation.

---

## Verification

The project has been verified with:

- Maven compile
- FXML smoke test for every screen
- Sprite generation smoke test for heroes, enemies, and items
- Windows EXE launch test

---

## Academic Note

This repository was created for an Object-Oriented Programming course and is shared for learning and portfolio purposes.

---

## Author

**ZeehtRx**

- GitHub: [@ZeehtRx](https://github.com/ZeehtRx)
- Repository: [ElysiumRPG](https://github.com/ZeehtRx/ElysiumRPG)
