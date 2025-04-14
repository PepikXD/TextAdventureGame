package main.interactions;

import com.fasterxml.jackson.annotation.*;

import java.util.*;

public class Challange implements Interaction {
   
   private int maxNumber;
   private int requiredCorrect;
   private int numberCount;
   private int maxGuesses;
   @JsonIgnore
   private Set <Integer> numbers;
   
   public Challange() {
   }
   
   public Challange(int maxNumber, int requiredCorrect, int numberCount, int maxGuesses) {
      this.maxNumber = maxNumber;
      this.requiredCorrect = requiredCorrect;
      this.numberCount = numberCount;
      this.maxGuesses = maxGuesses;
      this.numbers = generateNumbers();
   }
   
   /**
    * Generates 'numberCount' random numbers between 1 and 'maxNumber', user needs to guess atleast 'requiredCorrect' correctly in 'maxGuesses' tries
    * If successful recieves item
    */
   @Override
   public void interact() {
      numbers = generateNumbers();
      
      Scanner scanner = new Scanner(System.in);
      Set <Integer> correctGuesses = new HashSet <>();
      
      System.out.println("Uhodni čísla");
      System.out.println("Je tady " + numberCount + " čísel mezi 1 a " + maxNumber + ".");
      System.out.println("Čísla se nemohou opakovat");
      System.out.println("Musíš uhodnout alespoń " + requiredCorrect + " správně.");
      System.out.println("Máš " + maxGuesses + " pokusů");
      
      for (int i = 1; i <= maxGuesses; i++) {
         System.out.print("Pokus č." + i + ": ");
         int guess;
         
         try {
            guess = Integer.parseInt(scanner.nextLine());
         } catch (NumberFormatException e) {
            System.out.println("Neplatný vstup. Musíš zadat číslo");
            i--;
            continue;
         }
         
         if (numbers.contains(guess)) {
            if (correctGuesses.contains(guess)) {
               System.out.println("Toto číslo jsi už uhodl");
            } else {
               correctGuesses.add(guess);
               System.out.println("Správně");
            }
         } else {
            System.out.println("Špatně");
         }
         
         if (correctGuesses.size() >= requiredCorrect) {
            System.out.println("Uhodl jsi " + correctGuesses.size() + " správně. Vyhráváš");
            return;
         }
      }
      
      System.out.println("Uhodl jsi " + correctGuesses.size() + " správně.");
      
   }
   
   /**
    * Generates random numbers
    *
    * @return Sent of random numbers
    */
   private Set <Integer> generateNumbers() {
      Random rand = new Random();
      Set <Integer> numbers = new HashSet <>();
      while (numbers.size() < numberCount) {
         numbers.add(rand.nextInt(maxNumber) + 1);
      }
      return numbers;
   }
   
   
   public void setMaxNumber(int maxNumber) {
      this.maxNumber = maxNumber;
   }
   
   public void setRequiredCorrect(int requiredCorrect) {
      this.requiredCorrect = requiredCorrect;
   }
   
   public void setNumberCount(int numberCount) {
      this.numberCount = numberCount;
   }
   
   public void setMaxGuesses(int maxGuesses) {
      this.maxGuesses = maxGuesses;
   }
   
   public void setNumbers(Set <Integer> numbers) {
      this.numbers = this.numbers;
   }
   
   public int getMaxNumber() {
      return maxNumber;
   }
   
   public int getRequiredCorrect() {
      return requiredCorrect;
   }
   
   public int getNumberCount() {
      return numberCount;
   }
   
   public int getMaxGuesses() {
      return maxGuesses;
   }
   
   public Set <Integer> getNumbers() {
      return numbers;
   }
   
   
}
