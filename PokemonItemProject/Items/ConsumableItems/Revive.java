package PokemonItemProject.Items.ConsumableItems;

import PokemonItemProject.Items.Item;
import PokemonItemProject.Items.Types.ConsumableItem;
import PokemonItemProject.Pokemons.Pokemon;
import PokemonItemProject.Pokemons.Status;

public class Revive extends Item implements ConsumableItem{
    public Revive(String name, String description, int quantity, int stack) {
        super(name, description, quantity, stack);
    }

    @Override
    public void useItem(Pokemon p) {
        this.quantity--;
        p.setStatus(Status.NORMAL);
        p.setHp(p.getMaxHp() / 2);
    }
}
