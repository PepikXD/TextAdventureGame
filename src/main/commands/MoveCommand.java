package main.commands;

import main.*;

public class MoveCommand implements Command{
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      
      World world = commandProcessor.getWorld();
      String where = args[1];
      
      if (GameEngine.getInstance().getWorld().getEndRoom().equals(where)) {
         GameEngine.getInstance().setRunning(false);
         return;
      }
      
      if (!world.getCurrentRoom().getExits().contains(where)){
         System.out.println("Tam odsud nemůžeš");
         return;
      }
      world.setCurrentRoom(world.getRooms().get(where));
      System.out.println(world.getCurrentRoom());
   }
   
   @Override
   public String getDescription() {
      return "Pohyb po místnostech";
   }
}
