package main.interactions.dialogue;

import java.util.*;

public class DialogueManager {
   
   /**
    * Runs the dialog
    *
    * @param startNode start node parsed from JSON file
    * @param npcName   npc name
    */
   public static void startDialogue(DialogueNode startNode, String npcName) {
      Scanner scanner = new Scanner(System.in);
      DialogueNode currentNode = startNode;
      
      while (currentNode != null) {
         System.out.println(npcName + ": " + currentNode.getNpcText());
         var options = currentNode.getOptions();
         
         if (options == null || options.isEmpty()) { // if no more option in node - dialog ends
            System.out.println("Rozhovor skončil.");
            break;
         }
         // prins options
         for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i).getOptionText());
         }
         //choose otion
         System.out.print("Vyber možnost: ");
         int choice;
         try {
            choice = Integer.parseInt(scanner.nextLine());
            if (choice < 1 || choice > options.size()) throw new Exception();
         } catch (Exception e) {
            System.out.println("Neplatný výběr, zkus znovu");
            continue;
         }
         // run selected options outcome
         DialogueOption selectedOption = options.get(choice - 1);
         selectedOption.triggerOutcome();
         currentNode = selectedOption.getNextNode(); //recursivly calls next node
      }
   }
}
