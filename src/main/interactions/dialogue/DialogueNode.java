package main.interactions.dialogue;

import java.util.*;

public class DialogueNode {
   
   private String npcText;
   private List <DialogueOption> options;
   
   public DialogueNode() {
   }
   
   public DialogueNode(String npcText, List <DialogueOption> options) {
      this.npcText = npcText;
      this.options = options;
   }
   
   public String getNpcText() {
      return npcText;
   }
   
   public List <DialogueOption> getOptions() {
      return options;
   }
   
   @Override
   public String toString() {
      return "DialogueNode{" +
              "npcText='" + npcText + '\'' +
              ", options=" + options +
              '}';
   }
}

