package main.models;

import java.util.*;

public class Room {
    private String name;
    private String description;
    private String hint;
    private List<String> exits;
    private NPC npc;
    
    public Room() {
    }
    
    public Room(String name, String description, String hint, List <String> exits, NPC npc) {
        this.name = name;
        this.description = description;
        this.hint = hint;
        this.exits = exits;
        this.npc = npc;
    }
    
    @Override
    public String toString() {
        String s = "Jsi v " + name + "\n" + description + "\nVýchody: " + exits;
        if (npc != null) {
            s += "\nNPC: " + npc.getName();
        }
        return s;
    }
    
    public String getDescription() {
        return description;
    }
    
    public List <String> getExits() {
        return exits;
    }
    
    
    public String getName() {
        return name;
    }    
    public NPC getNpc() {
        return npc;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getHint() {
        return hint;
    }
    
    public void setHint(String hint) {
        this.hint = hint;
    }
    
    public void setExits(List <String> exits) {
        this.exits = exits;
    }
    
    public void setNpc(NPC npc) {
        this.npc = npc;
    }
}
