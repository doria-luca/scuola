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

    public int trovaTarget(Target target, Carta[] campo){
        switch (target) {
            case ATK_FORTE:
                Carta attaccare = campo[0];
                int pos = 0;
                for (int i = 1; i < campo.length; i++) {
                    if (campo[i] != null){
                        if (attaccare == null){
                            attaccare = campo[i];
                            pos = i;
                        }
                        else if (campo[i].atk > attaccare.atk) {
                            attaccare = campo[i];
                            pos = i;
                        }
                    }
                }
                return pos;
            case ATK_DEBOLE:
                attaccare = campo[0];
                pos = 0;
                for (int i = 1; i < campo.length; i++) {
                    if (campo[i] != null){
                        if (attaccare == null){
                            attaccare = campo[i];
                            pos = i;
                        }
                        else if (campo[i].atk < attaccare.atk) {
                            attaccare = campo[i];
                            pos = i;
                        }
                    }
                }
                return pos;
            case DEF_FORTE:
                attaccare = campo[0];
                pos = 0;
                for (int i = 1; i < campo.length; i++) {
                    if (campo[i] != null){
                        if (attaccare == null){
                            attaccare = campo[i];
                            pos = i;
                        }
                        else if (campo[i].def > attaccare.def) {
                            attaccare = campo[i];
                            pos = i;
                        }
                    }
                }
                return pos;
            case DEF_DEBOLE:
                attaccare = campo[0];
                pos = 0;
                for (int i = 1; i < campo.length; i++) {
                    if (campo[i] != null){
                        if (attaccare == null){
                            attaccare = campo[i];
                            pos = i;
                        }
                        else if (campo[i].def < attaccare.def) {
                            attaccare = campo[i];
                            pos = i;
                        }
                    }
                }
                return pos;
            case HP_ALTO:
                attaccare = campo[0];
                pos = 0;
                for (int i = 1; i < campo.length; i++) {
                    if (campo[i] != null){
                        if (attaccare == null){
                            attaccare = campo[i];
                            pos = i;
                        }
                        else if (campo[i].hp > attaccare.hp) {
                            attaccare = campo[i];
                            pos = i;
                        }
                    }
                }
                return pos;
            case HP_BASSO:
                attaccare = campo[0];
                pos = 0;
                for (int i = 1; i < campo.length; i++) {
                    if (campo[i] != null){
                        if (attaccare == null){
                            attaccare = campo[i];
                            pos = i;
                        }
                        else if (campo[i].hp < attaccare.hp) {
                            attaccare = campo[i];
                            pos = i;
                        }
                    }
                }
                return pos;
        }
        return 0;
    }

    public Abilita scegliAbilita(){
        if (random.nextInt(101) < 20){
            switch (random.nextInt(7)) {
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
        //Combinazioni VELENO
        if (this.abilita == Abilita.VELENO && avversario.abilita != Abilita.EVASIONE) {
            if (this.atk - avversario.def > 1) {
                avversario.hp -= this.atk - avversario.def;
                System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
            }
            else {
                avversario.hp -= 1;
                System.out.println(avversario.nome + " subisce 1 danno.");
            }
            avversario.hp -= 5;
            System.out.println(avversario.nome + " subisce 5 danni extra da VELENO.");
        }
        else if (this.abilita == Abilita.VELENO && avversario.abilita == Abilita.EVASIONE) {
            if (random.nextInt(101) > 30){
                if (this.atk - avversario.def > 1) {
                    avversario.hp -= this.atk - avversario.def;
                    System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
                }
                else {
                    avversario.hp -= 1;
                    System.out.println(avversario.nome + " subisce 1 danno.");
                }
                avversario.hp -= 5;
                System.out.println(avversario.nome + " subisce 5 danni extra da VELENO.");
            }
            else {
                System.out.println(avversario.nome + " ha evitato ogni attacco grazie a EVASIONE.");
            }
        }
        //Combinazioni VAMPIRO
        else if (this.abilita == Abilita.VAMPIRO && avversario.abilita != Abilita.EVASIONE && avversario.abilita != Abilita.SCUDO && avversario.abilita != Abilita.SPINE) {
            if (this.atk - avversario.def > 1) {
                avversario.hp -= this.atk - avversario.def;
                this.hp += this.atk - avversario.def;
                System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
                System.out.println(this.nome + " recupera " + (this.atk - avversario.def) + " HP grazie a VAMPIRO.");
            }
            else {
                avversario.hp -= 1;
                this.hp += 1;
                System.out.println(avversario.nome + " subisce 1 danno.");
                System.out.println(this.nome + " recupera 1 HP grazie a VAMPIRO.");
            }
        }
        else if (this.abilita == Abilita.VAMPIRO && avversario.abilita == Abilita.SCUDO) {
            if (this.atk - avversario.def > 1) {
                int dannoRidotto = (int) (this.atk - avversario.def) / 2;
                avversario.hp -= dannoRidotto;
                this.hp += dannoRidotto;
                System.out.println(avversario.nome + " subisce " + dannoRidotto + " danni dopo la riduzione dello SCUDO.");
                System.out.println(this.nome + " recupera " + dannoRidotto + " HP grazie a VAMPIRO.");
            }
            else {
                avversario.hp -= 1;
                this.hp += 1;
                System.out.println(avversario.nome + " subisce 1 danno.");
                System.out.println(this.nome + " recupera 1 HP grazie a VAMPIRO.");
            }
        }
        else if (this.abilita == Abilita.VAMPIRO && avversario.abilita == Abilita.EVASIONE) {
            if (random.nextInt(101) > 30){
                if (this.atk - avversario.def > 1) {
                    avversario.hp -= this.atk - avversario.def;
                    this.hp += this.atk - avversario.def;
                    System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
                    System.out.println(this.nome + " recupera " + (this.atk - avversario.def) + " HP grazie a VAMPIRO.");
                }
                else {
                    avversario.hp -= 1;
                    this.hp += 1;
                    System.out.println(avversario.nome + " subisce 1 danno.");
                    System.out.println(this.nome + " recupera 1 HP grazie a VAMPIRO.");
                }
            }
            else {
                System.out.println(avversario.nome + " ha evitato ogni attacco grazie a EVASIONE.");
            }
        }
        else if (this.abilita == Abilita.VAMPIRO && avversario.abilita == Abilita.SPINE) {
            if (this.atk - avversario.def > 1) {
                avversario.hp -= this.atk - avversario.def;
                this.hp += this.atk - avversario.def;
                int dannoRiflesso = (int) ((this.atk - avversario.def) * 0.3);
                this.hp -= dannoRiflesso;
                System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
                System.out.println(this.nome + " recupera " + (this.atk - avversario.def) + " HP grazie a VAMPIRO.");
                System.out.println(this.nome + " subisce " + dannoRiflesso + " danni riflessi da SPINE.");
            }
            else {
                avversario.hp -= 1;
                this.hp += 1;
                System.out.println(avversario.nome + " subisce 1 danno.");
                System.out.println(this.nome + " recupera 1 HP grazie a VAMPIRO.");
                System.out.println(this.nome + " subisce 0 danni riflessi da SPINE.");
            }
        }
        //Combinazioni CRITICO
        else if (this.abilita == Abilita.CRITICO && avversario.abilita != Abilita.EVASIONE && avversario.abilita != Abilita.SCUDO && avversario.abilita != Abilita.SPINE) {
            if (random.nextInt(101) > 25){
                if (this.atk - avversario.def > 1) {
                    avversario.hp -= this.atk - avversario.def;
                    System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
                }
                else {
                    avversario.hp -= 1;
                    System.out.println(avversario.nome + " subisce 1 danno.");
                }
            }
            else {
                if (this.atk - avversario.def >= 1) {
                    int dannoCritico = (this.atk - avversario.def) * 2;
                    avversario.hp -= dannoCritico;
                    System.out.println(avversario.nome + " subisce " + dannoCritico + " danni critici.");
                }
                else {
                    avversario.hp -= 1;
                    System.out.println(avversario.nome + " subisce 1 danno.");
                }
            }
        }
        else if (this.abilita == Abilita.CRITICO && avversario.abilita == Abilita.SCUDO) {
            if (random.nextInt(101) > 25){
                if (this.atk - avversario.def > 1) {
                    int dannoRidotto = (int) (this.atk - avversario.def) / 2;
                    avversario.hp -= dannoRidotto;
                    System.out.println(avversario.nome + " subisce " + dannoRidotto + " danni dopo la riduzione dello SCUDO.");
                }
                else {
                    avversario.hp -= 1;
                    System.out.println(avversario.nome + " subisce 1 danno.");
                }
            }
            else {
                if (this.atk - avversario.def >= 1) {
                    int dannoCritico = (this.atk - avversario.def) * 2;
                    int dannoRidotto = dannoCritico / 2;
                    avversario.hp -= dannoRidotto;
                    System.out.println(avversario.nome + " subisce " + dannoRidotto + " danni critici dopo la riduzione dello SCUDO.");
                }
                else {
                    avversario.hp -= 1;
                    System.out.println(avversario.nome + " subisce 1 danno.");
                }
            }
        }
        else if (this.abilita == Abilita.CRITICO && avversario.abilita == Abilita.EVASIONE) {
            if (random.nextInt(101) > 30){
                if (random.nextInt(101) > 25){
                    if (this.atk - avversario.def > 1) {
                        avversario.hp -= this.atk - avversario.def;
                        System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
                    }
                    else {
                        avversario.hp -= 1;
                        System.out.println(avversario.nome + " subisce 1 danno.");
                    }
                }
                else {
                    if (this.atk - avversario.def >= 1) {
                        int dannoCritico = (this.atk - avversario.def) * 2;
                        avversario.hp -= dannoCritico;
                        System.out.println(avversario.nome + " subisce " + dannoCritico + " danni critici.");
                    }
                    else {
                        avversario.hp -= 1;
                        System.out.println(avversario.nome + " subisce 1 danno.");
                    }
                }
            }
            else {
                System.out.println(avversario.nome + " ha evitato ogni attacco grazie a EVASIONE.");
            }
        }
        //Combinazioni nessuna abilità
        else if (this.abilita == null && avversario.abilita == Abilita.SCUDO) {
            if (this.atk - avversario.def > 1) {
                int dannoRidotto = (int) (this.atk - avversario.def) / 2;
                avversario.hp -= dannoRidotto;
                System.out.println(avversario.nome + " subisce " + dannoRidotto + " danni dopo la riduzione dello SCUDO.");
            }
            else {
                avversario.hp -= 1;
                System.out.println(avversario.nome + " subisce 1 danno.");
            }
        }
        else if (this.abilita == null && avversario.abilita == Abilita.EVASIONE) {
            if (random.nextInt(101) > 30){
                if (this.atk - avversario.def > 1) {
                    avversario.hp -= this.atk - avversario.def;
                    System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
                }
                else {
                    avversario.hp -= 1;
                    System.out.println(avversario.nome + " subisce 1 danno.");
                }
            }
            else {
                System.out.println(avversario.nome + " ha evitato ogni attacco grazie a EVASIONE.");
            }
        }
        else if (this.abilita == null && avversario.abilita == Abilita.SPINE) {
            if (this.atk - avversario.def > 1) {
                avversario.hp -= this.atk - avversario.def;
                int dannoRiflesso = (int) ((this.atk - avversario.def) * 0.3);
                this.hp -= dannoRiflesso;
                System.out.println(avversario.nome + " subisce " + (this.atk - avversario.def) + " danni.");
                System.out.println(this.nome + " subisce " + dannoRiflesso + " danni riflessi da SPINE.");
            }
            else {
                avversario.hp -= 1;
                System.out.println(avversario.nome + " subisce 1 danno.");
                System.out.println(this.nome + " subisce 0 danni riflessi da SPINE.");
            }
        }
    }
}