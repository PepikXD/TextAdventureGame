package main.interactions;

import main.*;
import main.models.*;

import java.util.*;

public class Use implements Interaction {
   
   private List <String> itemsRequired;
   private boolean keepReqItems;
   private Item returnItem;
   
   public Use() {
   }
   
   public Use(Item returnItem, List <String> itemsRequired, boolean keepReqItems) {
      this.returnItem = returnItem;
      this.itemsRequired = itemsRequired;
      this.keepReqItems = keepReqItems;
   }
   
   /**
    * Checks if user has required items, if yes then adds the return item to inventory.
    * If required items should be deleted, they will be romoved from inventory
    */
   @Override
   public void interact() {
      if (GameEngine.getInstance().getWorld().getInventory().hasItems(itemsRequired)) {
         GameEngine.getInstance().getWorld().getInventory().addItem(returnItem);
      }
      if (! keepReqItems) {
         itemsRequired.forEach(item -> GameEngine.getInstance().getWorld().getInventory().removeItem(item));
      }
   }
   
   public boolean isKeepReqItems() {
      return keepReqItems;
   }
   
   public void setKeepReqItems(boolean keepReqItems) {
      this.keepReqItems = keepReqItems;
   }
   
   public List <String> getItemsRequired() {
      return itemsRequired;
   }
   
   public void setItemsRequired(List <String> itemsRequired) {
      this.itemsRequired = itemsRequired;
   }
   
   public Item getReturnItem() {
      return returnItem;
   }
   
   public void setReturnItem(Item returnItem) {
      this.returnItem = returnItem;
   }
   
   
}
