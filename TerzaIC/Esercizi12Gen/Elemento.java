package Esercizi12Gen;

public enum Elemento {
    NORMAL,
    FIRE,
    WATER,
    ELECTRIC,
    GRASS,
    ICE,
    FIGHTING,
    POISON,
    GROUND,
    FLYING,
    PSYCHIC,
    BUG,
    ROCK,
    GHOST,
    DRAGON,
    DARK,
    STEEL,
    FAIRY;

    public double calcolaEfficacia(Elemento difensore){
        switch (this) {
            case NORMAL:
                if (difensore == ROCK || difensore == STEEL) return 0.5;
                if (difensore == GHOST) return 0.0;
                return 1.0;
            case FIRE:
                if (difensore == GRASS || difensore == ICE || difensore == BUG || difensore == STEEL) return 2.0;
                if (difensore == FIRE || difensore == WATER || difensore == ROCK || difensore == DRAGON) return 0.5;
                return 1.0;
            case WATER:
                if (difensore == FIRE || difensore == GROUND || difensore == ROCK) return 2.0;
                if (difensore == WATER || difensore == GRASS || difensore == DRAGON) return 0.5;
                return 1.0;
            case ELECTRIC:
                if (difensore == WATER || difensore == FLYING) return 2.0;
                if (difensore == ELECTRIC || difensore == GRASS || difensore == DRAGON) return 0.5;
                if (difensore == GROUND) return 0.0;
                return 1.0;
            case GRASS:
                if (difensore == WATER || difensore == GROUND || difensore == ROCK) return 2.0;
                if (difensore == FIRE || difensore == GRASS || difensore == POISON || difensore == FLYING || difensore == BUG || difensore == DRAGON || difensore == STEEL) return 0.5;
                return 1.0;
            case ICE:
                if (difensore == GRASS || difensore == GROUND || difensore == FLYING || difensore == DRAGON) return 2.0;
                if (difensore == FIRE || difensore == WATER || difensore == ICE || difensore == STEEL) return 0.5;
                return 1.0;
            case FIGHTING:
                if (difensore == NORMAL || difensore == ICE || difensore == ROCK || difensore == DARK || difensore == STEEL) return 2.0;
                if (difensore == POISON || difensore == FLYING || difensore == PSYCHIC || difensore == BUG || difensore == FAIRY) return 0.5;
                if (difensore == GHOST) return 0.0;
                return 1.0;
            case POISON:
                if (difensore == GRASS || difensore == FAIRY) return 2.0;
                if (difensore == POISON || difensore == GROUND || difensore == ROCK || difensore == GHOST) return 0.5;
                if (difensore == STEEL) return 0.0;
                return 1.0;
            case GROUND:
                if (difensore == FIRE || difensore == ELECTRIC || difensore == POISON || difensore == ROCK || difensore == STEEL) return 2.0;
                if (difensore == GRASS || difensore == BUG) return 0.5;
                if (difensore == FLYING) return 0.0;
                return 1.0;
            case FLYING:
                if (difensore == GRASS || difensore == FIGHTING || difensore == BUG) return 2.0;
                if (difensore == ELECTRIC || difensore == ROCK || difensore == STEEL) return 0.5;
                return 1.0;
            case PSYCHIC:
                if (difensore == FIGHTING || difensore == POISON) return 2.0;
                if (difensore == PSYCHIC || difensore == STEEL) return 0.5;
                if (difensore == DARK) return 0.0;
                return 1.0;
            case BUG:
                if (difensore == GRASS || difensore == PSYCHIC || difensore == DARK) return 2.0;
                if (difensore == FIRE || difensore == FIGHTING || difensore == POISON || difensore == FLYING || difensore == GHOST || difensore == STEEL || difensore == FAIRY) return 0.5;
                return 1.0;
            case ROCK:
                if (difensore == FIRE || difensore == ICE || difensore == FLYING || difensore == BUG) return 2.0;
                if (difensore == FIGHTING || difensore == GROUND || difensore == STEEL) return 0.5;
                return 1.0;
            case GHOST:
                if (difensore == PSYCHIC || difensore == GHOST) return 2.0;
                if (difensore == DARK) return 0.5;
                if (difensore == NORMAL) return 0.0;
                return 1.0;
            case DRAGON:
                if (difensore == DRAGON) return 2.0;
                if (difensore == STEEL) return 0.5;
                if (difensore == FAIRY) return 0.0;
                return 1.0;
            case DARK:
                if (difensore == PSYCHIC || difensore == GHOST) return 2.0;
                if (difensore == FIGHTING || difensore == DARK || difensore == FAIRY) return 0.5;
                return 1.0;
            case STEEL:
                if (difensore == ICE || difensore == ROCK || difensore == FAIRY) return 2.0;
                if (difensore == FIRE || difensore == WATER || difensore == ELECTRIC || difensore == STEEL) return 0.5;
                return 1.0;
            case FAIRY:
                if (difensore == FIGHTING || difensore == DRAGON || difensore == DARK) return 2.0;
                if (difensore == FIRE || difensore == POISON || difensore == STEEL) return 0.5;
                return 1.0;
            default:
                return 1.0; 
        }
    }
}