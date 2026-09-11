package PokemonItemProject.Items.ConsumableItems;

import PokemonItemProject.Items.Item;
import PokemonItemProject.Items.Types.ConsumableItem;
import PokemonItemProject.Pokemons.Pokemon;

public class Potion extends Item implements ConsumableItem {
    protected int heal = 20;
    public Potion(String name, String description, int quantity, int stackSize) {
        super(name, description, quantity, stackSize);
    }
    
    @Override
    public void useItem(Pokemon p){
        quantity--;
        if (p.getHp() + this.heal > p.getMaxHp()) p.setHp(p.getMaxHp());
        else p.setHp(p.getHp() + this.heal);
    }
}
