package main;

import com.fasterxml.jackson.annotation.*;
import main.inventory.*;
import main.models.*;

import java.util.*;

public class World {
    private String introText;
    private String winMessage;
    private Map<String, Room> rooms;
    private String endRoom;
    @JsonIgnore
    private Room currentRoom;
    @JsonIgnore
    private Inventory inventory;
    
    public World() {
    }
    @JsonCreator
    public World(@JsonProperty("introText") String introText, @JsonProperty("winMessage")String winMessage,@JsonProperty("rooms") Map<String, Room> rooms,@JsonProperty("startRoom") String startRoomKey,@JsonProperty("endRoom") String endRoom) {
        this.introText = introText;
        this.winMessage = winMessage;
        this.rooms = rooms;
        this.currentRoom = rooms.get(startRoomKey);
        this.inventory = new Inventory();
        this.endRoom = endRoom;
    }
    
    public String getEndRoom() {
        return endRoom;
    }
    
    public void setEndRoom(String endRoom) {
        this.endRoom = endRoom;
    }
    
    public Inventory getInventory() {
        return inventory;
    }
    
    public void setInventory(Inventory inventory) {
        this.inventory = inventory;
    }
    
    public String getIntroText() {
        return introText;
    }

    public Room getCurrentRoom() {
        return currentRoom;
    }
    
    public void setIntroText(String introText) {
        this.introText = introText;
    }
    
    public String getWinMessage() {
        inventory.showInventory();
        return winMessage;
    }
    
    public void setWinMessage(String winMessage) {
        this.winMessage = winMessage;
    }
    
    public Map <String, Room> getRooms() {
        return rooms;
    }
    
    public void setRooms(Map <String, Room> rooms) {
        this.rooms = rooms;
    }
    
    public void setCurrentRoom(Room currentRoom) {
        this.currentRoom = currentRoom;
    }
}
