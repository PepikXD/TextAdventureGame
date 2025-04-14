# TextAdventureGame

## Description
A terminal-based text adventure game written in Java. The game world, rooms, and plot are fully configurable via external JSON files.

## How to Run
1. Open cmd and navigate to folder with .jar file
1. Run the game:
   ```
   java -jar TextAdventureGame.jar
   ```

## Requirements
- Java 21+

## Used Libreries
- `jaskson-core-2.18.0` https://github.com/FasterXML/jackson-core
- `jaskson-databind-2.18.0` https://github.com/FasterXML/jackson-databind
- `jaskson-annotations-2.18.0` https://github.com/FasterXML/jackson-annotations

## Controls
- `end` - Quit the game
- `help` - Show all commands
- `hint` - Gives hint for current room
- `interact` - Interacts if possible
- `move [direction]` - Moves to different room
- `use [what to use]` - Use item if possible
