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
    protected Abilita abilita;
    public Carta() {
        this.nome = scegliNome();
        this.hp = random.nextInt(51);
        this.atk = random.nextInt(51);
        this.def = scegliDifesa();
        this.target = scegliTarget();
        this.abilita = scegliAbilita();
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
        switch (random.nextInt(6)) {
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

    public Abilita scegliAbilita(){
        if (random.nextInt(101) <= 20){
            switch (random.nextInt(6)) {
                case 1:
                    return Abilita.VELENO;
                case 2:
                    return Abilita.SCUDO;
                case 3:
                    return Abilita.VAMPIRO;
                case 4:
                    return Abilita.CRITICO;
                case 5:
                    return Abilita.EVASIONE;
                case 6:
                    return Abilita.SPINE;
            }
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

    public void usoAbilita(Carta avversario){
        if (this.abilita == Abilita.VELENO){
            avversario.hp -= 5;
            System.out.println("La carta " + this.nome + " ha usato l'abilita VELENO e ha inflitto 5 danni extra alla carta " + avversario.nome + ".");
        }
        else if (this.abilita == Abilita.VELENO && avversario.abilita == Abilita.EVASIONE){
            if (random.nextInt(101) <= 30){
                if (this.atk - avversario.def > 1){
                    avversario.hp += this.atk - avversario.def;
                }
                else {
                    avversario.hp ++;
                }
                System.out.println("La carta " + this.nome + " ha usato l'abilita VELENO e la carta avversaria, " + avversario.nome + ", ha usato l'abilita EVASIONE, schivando ogni attacco da " + this.nome + ".");
            }
        }
        else if (this.abilita == Abilita.VAMPIRO && avversario.abilita == null){
            if (this.atk - avversario.def > 1){
                this.hp += (int) (this.atk - avversario.def) / 2;
            }
            else {
                this.hp ++;
            }
            System.out.println("La carta " + this.nome + " ha usato l'abilita VAMPIRO, curandosi dei danni inflitti alla carta " + avversario.nome + ".");
        }
        else if (this.abilita == Abilita.VAMPIRO && avversario.abilita == Abilita.SCUDO){
            if (this.atk - avversario.def > 1){
                this.hp += (int) (this.atk - avversario.def) / 2;
                avversario.hp += (int) (this.atk - avversario.def) / 2;
            }
            else {
                this.hp ++;
            }
            System.out.println("La carta " + this.nome + " ha usato l'abilita VAMPIRO, curandosi dei danni inflitti alla carta " + avversario.nome + " e la carta avversaria avvversaria ha usato l'abilita SCUDO, parandosi del 50% dei danni.");
        }
        else if (this.abilita == Abilita.VAMPIRO && avversario.abilita == Abilita.EVASIONE){
            if (random.nextInt(101) <= 30){
                if (this.atk - avversario.def > 1){
                    avversario.hp += this.atk - avversario.def;
                }
                else {
                    avversario.hp ++;
                }
                System.out.println("La carta " + this.nome + " ha usato l'abilita VAMPIRO e la carta avversaria, " + avversario.nome + ", ha usato l'abilita EVASIONE, cosi facendo, la carta  " + this.nome + " non si è curata.");
            }
            else {
                if (this.atk - avversario.def > 1){
                    this.hp += (int) (this.atk - avversario.def) / 2;
                }
                else {
                    this.hp ++;
                }
                System.out.println("La carta " + this.nome + " ha usato l'abilita VAMPIRO, curandosi dei danni inflitti alla carta " + avversario.nome + ".");
            }
        }
        else if (this.abilita == Abilita.CRITICO && avversario.abilita == null){
            if (random.nextInt(101) <= 25){
                if (this.atk - avversario.def > 1){
                    avversario.hp -= this.atk - avversario.def;
                }
                else {
                    avversario.hp --;
                }
                System.out.println("La carta " + this.nome + " ha usato l'abilita CRITICO, infliggendo il doppio dei danni alla carta " + avversario.nome + ".");
            }
        }
        else if (this.abilita == Abilita.CRITICO && avversario.abilita == Abilita.SCUDO){
            if (random.nextInt(101) <= 25){
                System.out.println("La carta " + this.nome + " ha usato l'abilita CRITICO, ma siccome la carta avversaria " + avversario.nome + " ha usato l'abilita SCUDO non ha subito il doppio dei danni.");
            }
        }
    }
}