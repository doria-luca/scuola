package PokemonItemProject.Items.ConsumableItems;

public class SuperPotion extends Potion{
    public SuperPotion(String name, String description, int quantity, int stackSize) {
        super(name, description, quantity, stackSize);
        this.heal = 50;
    }
}
