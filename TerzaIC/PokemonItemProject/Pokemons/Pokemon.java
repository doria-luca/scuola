package PokemonItemProject.Pokemons;

import PokemonItemProject.Items.Types.HeldItem;

public class Pokemon {
    protected int hp;
    protected int maxHp;
    protected int attack;
    protected int difence;
    protected Status status;
    protected HeldItem heldItem;
    public Pokemon(int hp, int maxHp, int attacco, int difesa, Status status, HeldItem heldItem) {
        this.hp = hp;
        this.maxHp = maxHp;
        this.attack = attacco;
        this.difence = difesa;
        this.status = status;
        this.heldItem = heldItem;
    }

    public int getHp() {
        return hp;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getAttack() {
        return attack;
    }
    
    public int getDifence() {
        return difence;
    }

    public Status getStatus() {
        return status;
    }

    public HeldItem getHeldItem() {
        return heldItem;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }
    
    public void setMaxHp(int maxHp) {
        this.maxHp = maxHp;
    }

    public void setAttack(int attack) {
        this.attack = attack;
    }

    public void setDifence(int difence) {
        this.difence = difence;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public void setHeldItem(HeldItem heldItem) {
        this.heldItem = heldItem;
    }
}
