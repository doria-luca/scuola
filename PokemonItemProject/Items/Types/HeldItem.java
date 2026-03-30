package PokemonItemProject.Items.Types;

import PokemonItemProject.Pokemons.Pokemon;

public interface HeldItem{
    public default void giveTo (Pokemon p){
        p.setHeldItem(this);
    }

    public default void takeFrom (Pokemon p){
        p.setHeldItem(null);
    }

    public boolean condition (Pokemon p);
    public void useItem(Pokemon p);
}
