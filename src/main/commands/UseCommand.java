package main.commands;

import main.*;
import main.interactions.*;

public class UseCommand implements Command{
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      String whatToUse = args[1].toLowerCase();
      System.out.println(GameEngine.getInstance().getWorld().getInventory().getItem(whatToUse));
      if (!GameEngine.getInstance().getWorld().getInventory().hasItem(whatToUse)) {
         System.out.println("Tento item nemáš");
         return;
      }
      if (GameEngine.getInstance().getWorld().getInventory().getItem(whatToUse).getInteraction() == null){
         System.out.println("Tento item nelze použít");
         return;
      }
      if (!(GameEngine.getInstance().getWorld().getInventory().getItem(whatToUse).getInteraction().getClass() == Use.class)) {
         System.out.println("Tento item nelze použít");
         return;
      }
      GameEngine.getInstance().getWorld().getInventory().getItem(whatToUse).getInteraction().interact();
   }
   
   @Override
   public String getDescription() {
      return "Vužije předmět pokud lze";
   }
}
