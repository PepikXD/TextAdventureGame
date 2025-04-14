package main.inventory;

import main.models.*;

public class InventoryEntry {
   
   private Item item;
   private int quantity;
   
   /**
    * Hold the Item object and stored quantity
    */
   public InventoryEntry() {
   }
   
   public InventoryEntry(Item item, int quantity) {
      this.item = item;
      this.quantity = quantity;
   }
   
   public InventoryEntry(Item item) {
      this.item = item;
   }
   
   public Item getItem() {
      return item;
   }
   
   public int getQuantity() {
      return quantity;
   }
   
   public void addQuantity(int amount) {
      this.quantity += amount;
   }
   
   public void removeQuantity(int amount) {
      this.quantity -= amount;
   }
}

