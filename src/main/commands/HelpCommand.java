package main.commands;

import main.*;

public class HelpCommand implements Command {
   
   @Override
   public void execute(String[] args, CommandProcessor commandProcessor) {
      commandProcessor.getCommands().forEach((key, value) -> System.out.println(key + " - " + value.getDescription()));
   }
   
   @Override
   public String getDescription() {
      return "Vypíše všechny použitelné commandy";
   }
}
