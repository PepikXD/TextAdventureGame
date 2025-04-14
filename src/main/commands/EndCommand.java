package main.commands;

import main.*;

public class EndCommand implements Command {
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      System.out.println("Hra ukončena");
      System.exit(0);
   }
   
   @Override
   public String getDescription() {
      return "Ukonci hru";
   }
   
   
}
