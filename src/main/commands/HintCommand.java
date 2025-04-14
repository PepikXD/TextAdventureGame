package main.commands;

import main.*;

public class HintCommand implements Command {
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      System.out.println(commandProcessor.getWorld().getCurrentRoom().getHint());
   }
   
   @Override
   public String getDescription() {
      return "Vypíše lehkou nápovědu k aktuální místnosti";
   }
}
