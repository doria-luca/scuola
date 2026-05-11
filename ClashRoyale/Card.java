package ClashRoyale;

public abstract class Card {
    private String name;
    private int level;
    private Rarity rarity;
    public Card(String name, int level, Rarity rarity) {
        this.name = name;
        this.level = level;
        this.rarity = rarity;
    }
}
