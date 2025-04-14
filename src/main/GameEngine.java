package main;

import main.utils.*;

import java.util.*;

/**
 * Singleton class used for getting global access
 */
public final class GameEngine {
    
    private static GameEngine INSTANCE;
    private static World world;
    private static CommandProcessor commandProcessor;
    
    private static boolean running = true;
    
    /**
     * Main game loop
     */
    public void start() {
        try {
            
            world = GameLoader.loadWorld("resources/world.json");
            commandProcessor = new CommandProcessor(world);
            System.out.println(world.getIntroText());
            Scanner scanner = new Scanner(System.in);
            System.out.println(world.getCurrentRoom());
            while (running) {
                System.out.print(">>> ");
                String input = scanner.nextLine();
                commandProcessor.process(input);
            }
            System.out.println(world.getWinMessage());
        } catch (Exception e) {
            System.err.println("Failed to start game: " + e.getMessage());
        }
    }
    
    private GameEngine(){}
    
    /**
     * Ensures the is one and only one instace of GameEngine created
     * @return GameEngine object
     */
    public static GameEngine getInstance(){
        if(INSTANCE == null) {
            INSTANCE = new GameEngine();
        }
        return INSTANCE;
    }
    
    public boolean isRunning() {
        return running;
    }
    
    public void setRunning(boolean running) {
        GameEngine.running = running;
    }
    
    public World getWorld() {
        return world;
    }
    
    public void setWorld(World world) {
        GameEngine.world = world;
    }
    
    public CommandProcessor getCommandProcessor() {
        return commandProcessor;
    }
    
    public void setCommandProcessor(CommandProcessor commandProcessor) {
        GameEngine.commandProcessor = commandProcessor;
    }
}
