package main;

import main.commands.*;

import java.util.*;

public class CommandProcessor {
    private Map<String, Command> commands = new HashMap<>();
    
    private World world;

    public CommandProcessor(World world) {
        
        this.world = world;
        
        commands.put("end", new EndCommand());
        commands.put("help", new HelpCommand());
        commands.put("hint", new HintCommand());
        commands.put("interact", new InteractCommand());
        commands.put("move", new MoveCommand());
        commands.put("use", new UseCommand());
    }
    
    /**
     * Processes the use command input and calls corespnding command
     * @param input command input from user
     */
    public void process(String input) {
        String[] parts = input.trim().split(" ");
        if (parts.length == 0) return;
        Command command = commands.get(parts[0].toLowerCase());
        if (command != null) {
            command.execute(parts, this);
        } else {
            System.out.println("Unknown command.");
        }
    }
    
    public Map <String, Command> getCommands() {
        return commands;
    }
    
    public void setCommands(Map <String, Command> commands) {
        this.commands = commands;
    }
    
    public World getWorld() {
        return world;
    }
    
    public void setWorld(World world) {
        this.world = world;
    }
}
