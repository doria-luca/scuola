package PokemonItemProject.Items.ConsumableItems;

import PokemonItemProject.Items.Item;
import PokemonItemProject.Items.Types.ConsumableItem;
import PokemonItemProject.Pokemons.Pokemon;
import PokemonItemProject.Pokemons.Status;

public class Antidote extends Item implements ConsumableItem{
    public Antidote(String name, String description, int quantity, int stack) {
        super(name, description, quantity, stack);
    }

    @Override
    public void useItem(Pokemon p) {
        this.quantity--;
        p.setStatus(Status.NORMAL);
    }
    
}
