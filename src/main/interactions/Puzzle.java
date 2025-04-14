package main.interactions;

import main.*;
import main.models.*;

import java.util.*;

public class Puzzle implements Interaction {
   
   private String introSpeach;
   private String questionText;
   private String correctAnswer;
   private Item rewardItem;
   private int itemCount;
   
   public Puzzle() {
   }
   
   public Puzzle(String introSpeach, String questionText, String correctAnswer, Item rewardItem, int itemCount) {
      this.introSpeach = introSpeach;
      this.questionText = questionText;
      this.correctAnswer = correctAnswer;
      this.rewardItem = rewardItem;
      this.itemCount = itemCount;
   }
   
   /**
    * Give user a question, they have 3 tries to guess correctly. If they answer corretly, they will recive reward item
    */
   @Override
   public void interact() {
      int tryCounter = 0;
      Scanner scanner = new Scanner(System.in);
      
      System.out.println(introSpeach);
      System.out.println("Otázka: " + questionText);
      while (tryCounter < 3) {
         System.out.println("Pokus " + (tryCounter + 1) + "/3");
         System.out.println("Tvoje odpověď?: ");
         System.out.print(">>> ");
         
         String userAnswer = scanner.nextLine().trim().toLowerCase();
         
         if (userAnswer.equals(correctAnswer)) {
            System.out.println("Správně!");
            if (rewardItem != null) {
               System.out.println("Dostal jsi: " + rewardItem.getName() + " x" + itemCount);
               GameEngine.getInstance().getWorld().getInventory().addItem(rewardItem, itemCount);
               return;
            } else {
               System.out.println("Bohužel pro tebe nic nemám");
               return;
            }
         } else {
            System.out.println("Špantně, zkus znova");
            tryCounter++;
         }
         System.out.println("Vyčerpal jsi pokusy");
      }
      
      
   }
   
   public int getItemCount() {
      return itemCount;
   }
   
   public void setItemCount(int itemCount) {
      this.itemCount = itemCount;
   }
   
   public String getIntroSpeach() {
      return introSpeach;
   }
   
   public void setIntroSpeach(String introSpeach) {
      this.introSpeach = introSpeach;
   }
   
   public String getQuestionText() {
      return questionText;
   }
   
   public String getCorrectAnswer() {
      return correctAnswer;
   }
   
   public Item getRewardItem() {
      return rewardItem;
   }
   
   public void setQuestionText(String questionText) {
      this.questionText = questionText;
   }
   
   public void setCorrectAnswer(String correctAnswer) {
      this.correctAnswer = correctAnswer;
   }
   
   public void setRewardItem(Item rewardItem) {
      this.rewardItem = rewardItem;
   }
   
   
}
