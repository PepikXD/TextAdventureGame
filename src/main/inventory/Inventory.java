package main.inventory;

import main.models.*;

import java.util.*;


public class Inventory {
   
   private final Map <String, InventoryEntry> items;
   
   
   public Inventory() {
      items = new HashMap <>();
   }
   
   public Item getItem(String itemName) {
      if (items.containsKey(itemName)) {
         return items.get(itemName).getItem();
      }
      return null;
   }
   
   public void addItem(Item item, int quantity) {
      String key = item.getName().toLowerCase();
      if (items.containsKey(key)) {
         items.get(key).addQuantity(quantity);
      } else {
         items.put(key, new InventoryEntry(item, quantity));
      }
      System.out.println(quantity + "x " + item.getName() + " Přidáno do inventáře");
   }
   
   public void addItem(Item item) {
      addItem(item, 1);
   }
   
   public boolean removeItem(String itemName) {
      return removeItem(itemName, 1);
   }
   
   public boolean removeItem(String itemName, int quantity) {
      String key = itemName.toLowerCase();
      if (items.containsKey(key)) {
         InventoryEntry entry = items.get(key);
         if (entry.getQuantity() >= quantity) {
            entry.removeQuantity(quantity);
            System.out.println(quantity + "x " + itemName + " odebráno z inventáře.");
            if (entry.getQuantity() == 0) {
               items.remove(key);
            }
            return true;
         } else {
            System.out.println("Nedostatek k odstranění");
         }
      } else {
         System.out.println("Item nenalezen: " + itemName);
      }
      return false;
   }
   
   public void showInventory() {
      if (items.isEmpty()) {
         System.out.println("Inventář je prázdný.");
      } else {
         System.out.println("Inventář:");
         for (InventoryEntry entry : items.values()) {
            System.out.println("- " + entry.getItem().getName() + " x" + entry.getQuantity());
         }
      }
   }
   
   public boolean hasItems(Collection <String> items) {
      return this.items.keySet().containsAll(items);
   }
   
   public boolean hasItem(String itemName) {
      return items.containsKey(itemName.toLowerCase());
   }
}

