# Goofy Adventure

A 2D adventure game written in Java. Explore the game world, interact with NPCs, fight enemies, manage items, and save progress.

## Features

- Keyboard-controlled player movement and combat
- NPC dialogue and trading
- Enemy and projectile systems
- Inventory and equipment
- Map and minimap
- Pathfinding
- Save and load support

## Technology

- Java 17 or newer
- Java Swing and AWT
- No external Java libraries are required

## Run locally

Install a JDK, then compile the Java sources from the repository root:

```bash
mkdir -p out
javac -d out $(find src -name "*.java")
java -cp "out:res" main.Main
```

On Windows, use `;` instead of `:` in the Java classpath:

```powershell
New-Item -ItemType Directory -Force out | Out-Null
$files = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object FullName
javac -d out $files
java -cp "out;res" main.Main
```

## Controls

| Key | Action |
|---|---|
| `W`, `A`, `S`, `D` | Move |
| `Enter` | Interact, attack, or confirm |
| `F` | Use projectile |
| `Space` | Guard |
| `C` | Open or close character screen |
| `M` | Open or close map |
| `X` | Toggle minimap |
| `P` | Pause |
| `Esc` | Open options |

## Project structure

```text
src/       Game code, organized by systems and entity types
res/       Maps, sprites, sounds, and other game resources
config.txt Application configuration
save.dat   Saved game data
```

## Notes

The game window title is “Goofy Adventure.” The repository includes a save-data file; document whether it is an example save or remove it from version control if it is local player state.
