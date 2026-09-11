package PokemonItemProject.Items;

import PokemonItemProject.Exceptions.InventoryFullException;

public class Inventory {
    public Item[] items;
    public Inventory() {
        this.items = new Item[20];
    }

    public void addItem(Item i) throws InventoryFullException {
        int freeSlot = -1;
        for (int j = 0; j < items.length; j++) {
            if (items[j] == null) {
                freeSlot = j;
                break;
            }
        }
        for (int j = 0; j < items.length; j++) {
            if (items[j] != null) {
                if (items[j].equals(i)){
                    try {
                        items[j].pickUpItems(i);
                    } catch (Exception e) {
                        System.out.println(e.getMessage());
                    }
                    return;
                }
            }
        }
        if (freeSlot != -1) {
            items[freeSlot] = i;
        } else {
            throw new InventoryFullException("Inventory is full. Cannot add more items.");
        }
    }
}
