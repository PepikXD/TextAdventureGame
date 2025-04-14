package main.utils;

import com.fasterxml.jackson.databind.*;
import main.interactions.*;

import java.io.*;

public class InteractionLoader {
   
   /**
    * Create interaction from JSON file. Interaction type is picked by the word before '_' in file name
    *
    * @param filePath path of JSON file
    * @return Interaction object
    */
   public static Interaction loadInteraction(String filePath) throws Exception {
      
      if (filePath == null) {
         return null;
      }
      
      String[] help = filePath.strip().split("/");
      String interType = help[help.length - 1].split("_")[0].toLowerCase();
      
      ObjectMapper mapper = new ObjectMapper();
      
      return switch (interType) {
         case "dialogue" -> mapper.readValue(new File(filePath), Dialogue.class);
         case "puzzle" -> mapper.readValue(new File(filePath), Puzzle.class);
         case "challange" -> mapper.readValue(new File(filePath), Challange.class);
         case "use" -> mapper.readValue(new File(filePath), Use.class);
         default -> throw new Exception("Neznámá interakce");
      };
   }
}
