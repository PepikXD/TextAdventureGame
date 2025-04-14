package main.models;

import com.fasterxml.jackson.annotation.*;
import main.interactions.*;
import main.utils.*;

public class Item {
    private String name;
    private String description;
    private String interactionFilePath;
    @JsonIgnore
    private Interaction interaction;
    
    public Item() {
    }
    @JsonCreator
    public Item(@JsonProperty("name") String name,@JsonProperty("description") String description,@JsonProperty("interactionFilePath") String interactionFilePath) throws Exception {
        this.name = name;
        this.description = description;
        this.interaction = InteractionLoader.loadInteraction(interactionFilePath);
    }
    
    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", interactionFilePath='" + interactionFilePath + '\'' +
                ", interaction=" + interaction +
                '}';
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
    
    public void setName(String name) {
        this.name = name;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }

    
    public String getName() {
        return name;
    }
    
    public String getDescription() {
        return description;
    }
    
}

