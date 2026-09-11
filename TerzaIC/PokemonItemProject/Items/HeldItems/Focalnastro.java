package PokemonItemProject.Items.HeldItems;

import PokemonItemProject.Items.Item;
import PokemonItemProject.Items.Types.HeldItem;
import PokemonItemProject.Pokemons.Pokemon;

public class Focalnastro extends Item implements HeldItem{
    public Focalnastro(String name, String description, int quantity, int stackSize) {
            super(name, description, quantity, stackSize);
        }
    
    @Override
    public boolean condition(Pokemon p) {
        return p.getHp() < 0;
    }

    @Override
    public void useItem(Pokemon p) {
        if (condition(p)) p.setHp(1);
    }
}
