package main.commands;

import main.*;

public interface Command {
    
    
    void execute(String[] args, CommandProcessor commandProcessor);
    String getDescription();
}
