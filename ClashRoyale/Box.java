package ClashRoyale;

public abstract class Box {
    private String name;
    private int commonCard;
    private int rareCard;
    private int epicCard;
    private int legendaryCard;
    private int championCard;
    public Box(String name, int commonCard, int rareCard, int epicCard, int legendaryCard, int championCard) {
        this.name = name;
        this.commonCard = commonCard;
        this.rareCard = rareCard;
        this.epicCard = epicCard;
        this.legendaryCard = legendaryCard;
        this.championCard = championCard;
    }
    
}
