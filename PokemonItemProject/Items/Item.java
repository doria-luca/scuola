package PokemonItemProject.Items;

import PokemonItemProject.Exceptions.StackFullException;

public abstract class Item {
    protected final String name;
    protected final String description;
    protected int quantity;
    protected int stackSize;
    public Item(String name, String description, int quantity, int stackSize) {
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.stackSize = stackSize;
    }

    public void pickUpItems(Item i) throws StackFullException {
        this.quantity += i.quantity;
        if (this.quantity > this.stackSize) {
            int excessItems = this.quantity - this.stackSize;
            this.quantity = this.stackSize;
            throw new StackFullException("Stack is full. Cannot pick up more items. " + excessItems + " Excess items have been dropped.");
        }
    }
}
