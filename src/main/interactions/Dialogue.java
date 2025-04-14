package main.interactions;

import com.fasterxml.jackson.annotation.*;
import main.*;
import main.interactions.dialogue.*;

public class Dialogue implements Interaction {
   
   DialogueNode rootNode;
   
   @JsonCreator
   public Dialogue(@JsonProperty("rootNode") DialogueNode rootNode) {
      this.rootNode = rootNode;
   }
   
   @Override
   public String toString() {
      return "Dialogue{" +
              ", rootNode=" + rootNode +
              '}';
   }
   
   /**
    * Starts the dialog
    */
   @Override
   public void interact() {
      DialogueManager.startDialogue(rootNode, GameEngine.getInstance().getWorld().getCurrentRoom().getNpc().getName());
   }
}
