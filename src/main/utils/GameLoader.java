package main.utils;

import com.fasterxml.jackson.databind.*;
import main.*;

import java.io.*;

public class GameLoader {
    
    public static World loadWorld(String filePath) {
        
        ObjectMapper objectMapper = new ObjectMapper();
        System.out.println(new File(filePath).getAbsolutePath());
        try {
            return objectMapper.readValue(new File(filePath), World.class);
        } catch (IOException e) {
            System.err.println("Failed to load world file: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error parsing world file: " + e.getMessage());
        }
        return null;
    }
}

