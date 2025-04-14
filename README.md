# TextAdventureGame

## Description
A terminal-based text adventure game written in Java. The game world, rooms, and plot are fully configurable via external JSON files.

## How to Run
1. Compile the Java files:
   ```
   javac -cp .:json.jar src/main/*.java src/main/models/*.java src/utils/*.java
   ```

2. Run the game:
   ```
   java -cp .:json.jar src/main/Game
   ```

## Requirements
- Java 8+
- `org.json` library (https://github.com/stleary/JSON-java)

## Features
- Configurable game world (rooms, items, NPCs)
- Commands.Command pattern for input handling
- Clean OOP design
- Error handling and user feedback

## Controls
- `look` - Describe current room
- `go [direction]` - Move to another room
- `exit` - Quit the game
