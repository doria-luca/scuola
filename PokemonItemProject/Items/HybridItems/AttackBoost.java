package PokemonItemProject.Items.HybridItems;

import PokemonItemProject.Items.Item;
import PokemonItemProject.Items.Types.HybrydItem;
import PokemonItemProject.Pokemons.Pokemon;

public class AttackBoost extends Item implements HybrydItem{
    protected int playerBoost = 10;
    protected int pokemonBoost = 15;
    public AttackBoost(String name, String description, int quantity, int stackSize) {
        super(name, description, quantity, stackSize);
    }

    @Override
    public boolean condition(Pokemon p) {
        return p.getHp() < (p.getMaxHp() * 0.25);
    }

    @Override
    public void useItem(Pokemon p) {
        quantity--;
        if (this.equals(p.getHeldItem())){
            if (condition(p))p.setAttack(p.getAttack() + pokemonBoost);
        }
        else p.setAttack(p.getAttack() + playerBoost);
    }
}
