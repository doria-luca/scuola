package PokemonItemProject.Items.HeldItems;

import PokemonItemProject.Items.Item;
import PokemonItemProject.Items.Types.HeldItem;
import PokemonItemProject.Pokemons.Pokemon;

public class Baccacitrus extends Item implements HeldItem{
    protected int heal = 30;
    public Baccacitrus(String name, String description, int quantity, int stackSize) {
        super(name, description, quantity, stackSize);
    }

    @Override
    public boolean condition(Pokemon p) {
        return p.getHp() < (p.getMaxHp() * 0.5);
    }

    @Override
    public void useItem(Pokemon p) {
        if (condition(p)){
            quantity--;
            if (p.getHp() + heal > p.getMaxHp()) p.setHp(p.getMaxHp());
            else p.setHp(p.getHp() + heal);
        }
    }
    
}
