package main.commands;

import main.*;

public class MoveCommand implements Command {
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      
      World world = commandProcessor.getWorld();
      String where = args[1]; //argument passed in command
      
      if (GameEngine.getInstance().getWorld().getEndRoom().equals(where)) { //if player moves to end room game will end
         GameEngine.getInstance().setRunning(false);
         return;
      }
      
      if (! world.getCurrentRoom().getExits().contains(where)) { //can he move from current room to where
         System.out.println("Tam odsud nemůžeš");
         return;
      }
      world.setCurrentRoom(world.getRooms().get(where)); // sets current room to where
      System.out.println(world.getCurrentRoom());
   }
   
   @Override
   public String getDescription() {
      return "Pohyb po místnostech";
   }
}
