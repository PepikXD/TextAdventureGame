package main.commands;

import main.*;

public class InteractCommand implements Command {
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      
      if (commandProcessor.getWorld().getCurrentRoom().getNpc() == null) { //is npc in current room
         System.out.println("V této místnosti není NPC");
         return;
      }
      
      if (commandProcessor.getWorld().getCurrentRoom().getNpc().getInteraction() == null) { //does the npc have iteraction
         System.out.println("S NPC v téhle místnosti nelze interagovat");
         return;
      }
      commandProcessor.getWorld().getCurrentRoom().getNpc().getInteraction().interact(); //interaction
   }
   
   @Override
   public String getDescription() {
      return "Umožní interagovat s různými věcmi/npc";
   }
}
