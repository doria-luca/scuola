package Zukkaoh;

import java.util.Random;

public class Carta {
    private Random random = new Random();

    private static String[] prefissi = {
        "Drago", "Lupo", "Tigre", 
        "Serpente", "Aquila", "Golem",
        "Spirito", "Ombra", "Fuoco", 
        "Ghiaccio", "Tuono", "Terra", 
        "Vento", "Luce", "Oscuro"};
    private static String[] suffissi = {
        "Antico", "Furioso", "Mistico",
        "Selvaggio", "Celeste", "Infernale",
        "Glaciale", "Tonante", "Sacro",
        "Maledetto", "Supremo", "Eterno",
        "Fatale", "Divino", "Spettrale"};

    protected String nome;
    protected int hp;
    protected int atk;
    protected int def;
    protected Target target;
    public Carta() {
        this.nome = scegliNome();
        this.hp = random.nextInt(51); 
        this.atk = random.nextInt(51); 
        this.def = scegliDifesa();
        this.target = scegliTarget();
    }

    public String scegliNome() {
        String prefisso = prefissi[random.nextInt(prefissi.length)];
        String suffisso = suffissi[random.nextInt(suffissi.length)];
        return prefisso + " " + suffisso;
    }

    public int scegliDifesa() {
        int n = random.nextInt(51);
        if (n > 100 - this.hp - this.atk) {
            return 100 - this.hp - this.atk;
        }
        return n;
    }

    public Target scegliTarget() {
        int scelta = random.nextInt(6); 
        switch (scelta) {
            case 0:
                return Target.ATK_FORTE;
            case 1:
                return Target.ATK_DEBOLE;
            case 2:
                return Target.DEF_FORTE;
            case 3:
                return Target.DEF_DEBOLE;
            case 4:
                return Target.HP_ALTO;
            case 5:
                return Target.HP_BASSO;
        }
        return null;
    }

    public int getPuntiTotali() {
        return hp + atk + def;
    }

    @Override
    public String toString() {
        return "Carta: [" + nome + ", HP: " + hp + ", ATK: " + atk + ", DEF: " + def + ", Target: " + target + "]";
    }

    public boolean equals(Carta altraCarta) {
        return this.nome.equals(altraCarta.nome) &&
               this.hp == altraCarta.hp &&
               this.atk == altraCarta.atk &&
               this.def == altraCarta.def &&
               this.target == altraCarta.target;
    }
}
