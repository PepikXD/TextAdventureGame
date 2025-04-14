package main.interactions.dialogue;

import main.*;
import main.inventory.*;

public class DialogueOption {
   
   private String optionText;
   private DialogueNode nextNode;
   private String outcomeText;
   private InventoryEntry reciveItem;
   
   public DialogueOption() {
   }
   
   public DialogueOption(String optionText, DialogueNode nextNode, String outcomeText, InventoryEntry reciveItem) {
      this.optionText = optionText;
      this.nextNode = nextNode;
      this.outcomeText = outcomeText;
      this.reciveItem = reciveItem;
   }
   
   public void setOptionText(String optionText) {
      this.optionText = optionText;
   }
   
   public void setNextNode(DialogueNode nextNode) {
      this.nextNode = nextNode;
   }
   
   public void setOutcomeText(String outcomeText) {
      this.outcomeText = outcomeText;
   }
   
   public InventoryEntry getReciveItem() {
      return reciveItem;
   }
   
   public void setReciveItem(InventoryEntry reciveItem) {
      this.reciveItem = reciveItem;
   }
   
   public String getOptionText() {
      return optionText;
   }
   
   public DialogueNode getNextNode() {
      return nextNode;
   }
   
   public String getOutcomeText() {
      return outcomeText;
   }
   
   /**
    * Runs the outcome of the selected option
    * Prints outcome text if exist
    * Gives item if exist
    */
   public void triggerOutcome() {
      if (getOutcomeText() != null) {
         System.out.println(getOutcomeText());
      }
      if (getReciveItem() != null) {
         System.out.println("Dostal jsi: " + getReciveItem().getItem().getName() + " x" + getReciveItem().getQuantity());
         GameEngine.getInstance().getWorld().getInventory().addItem(getReciveItem().getItem(), getReciveItem().getQuantity());
      }
   }
   
   @Override
   public String toString() {
      return "DialogueOption{" +
              "optionText='" + optionText + '\'' +
              ", nextNode=" + nextNode +
              ", outcomeText='" + outcomeText + '\'' +
              '}';
   }
}
