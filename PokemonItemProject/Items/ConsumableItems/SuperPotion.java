package PokemonItemProject.Items.ConsumableItems;

public class SuperPotion extends Potion{
    public SuperPotion(String name, String description, int quantity, int stack) {
        super(name, description, quantity, stack);
        this.heal = 50;
    }
}
