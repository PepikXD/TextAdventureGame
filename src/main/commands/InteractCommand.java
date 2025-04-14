package main.commands;

import main.*;

public class InteractCommand implements Command{
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      if(commandProcessor.getWorld().getCurrentRoom().getNpc().getInteraction() == null){
         System.out.println("S NPC v téhle místnosti nelze interagovat");
         return;
      }
      commandProcessor.getWorld().getCurrentRoom().getNpc().getInteraction().interact();
    }
   
   @Override
   public String getDescription() {
      return "Umožní interagovat s různými věcmi/npc";
   }
}
