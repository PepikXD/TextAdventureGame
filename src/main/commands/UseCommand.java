package main.commands;

import main.*;
import main.interactions.*;

public class UseCommand implements Command {
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      String whatToUse = args[1].toLowerCase(); //argument passed in the command
      
      if (! GameEngine.getInstance().getWorld().getInventory().hasItem(whatToUse)) { //has item
         System.out.println("Tento item nemáš");
         return;
      }
      
      if (GameEngine.getInstance().getWorld().getInventory().getItem(whatToUse).getInteraction() == null) { //does item have interaction
         System.out.println("Tento item nelze použít");
         return;
      }
      
      if (! (GameEngine.getInstance().getWorld().getInventory().getItem(whatToUse).getInteraction().getClass() == Use.class)) { //is it use interaction
         System.out.println("Tento item nelze použít");
         return;
      }
      
      GameEngine.getInstance().getWorld().getInventory().getItem(whatToUse).getInteraction().interact(); //interaction
   }
   
   @Override
   public String getDescription() {
      return "Vužije předmět pokud lze";
   }
}
