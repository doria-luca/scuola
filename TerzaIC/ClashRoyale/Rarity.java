package ClashRoyale;

public enum Rarity {
    Common (27.85),
    Rare (26.14),
    Epic (25.94),
    Legendary (15.46),
    Champion (4.61);

    private final double percentage;

    Rarity (double percentage){
        this.percentage = percentage;
    }

    public double getPercentage(){
        return this.percentage;
    }
}
