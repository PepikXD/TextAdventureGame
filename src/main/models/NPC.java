package main.models;

import com.fasterxml.jackson.annotation.*;
import main.interactions.*;
import main.utils.*;

public class NPC {
    private String name;
    private String interactionFilePath;
    @JsonIgnore
    private Interaction interaction;
    
    @JsonCreator
    public NPC(@JsonProperty("interactionFilePath")String interactionFilePlace,@JsonProperty("name") String name) throws Exception {
        this.interactionFilePath = interactionFilePlace;
        this.name = name;
        this.interaction = InteractionLoader.loadInteraction(interactionFilePath);
    }
    
    public NPC(String name, Interaction interaction) {
        this.name = name;
        this.interaction = interaction;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getInteractionFilePath() {
        return interactionFilePath;
    }
    
    public void setInteractionFilePath(String interactionFilePath) {
        this.interactionFilePath = interactionFilePath;
    }
    
    public Interaction getInteraction() {
        return interaction;
    }
    
    public void setInteraction(Interaction interaction) {
        this.interaction = interaction;
    }
    
    public String getName() {
        if (name == null) {
            return "";
        }
        return name;
    }
    
    @Override
    public String toString() {
        return "NPC{" +
                "name='" + name + '\'' +
                ", interactionFilePath='" + interactionFilePath + '\'' +
                ", interaction=" + interaction +
                '}';
    }
}
