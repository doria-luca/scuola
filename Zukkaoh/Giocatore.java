package Zukkaoh;

public class Giocatore {
    protected String nome;
    protected Carta[] mazzo = new Carta[50];
    protected Carta[] mano = new Carta[10];
    protected Carta[] campo = new Carta[5];
    protected int vita;
    public Giocatore(String nome) {
        this.nome = nome;
        this.mazzo = generaMazzo();
        this.mano = generaMano();
        this.campo = new Carta[5];
        this.vita = 3;
    }
    
    public Carta[] generaMazzo() {
        Carta[] mazzo = new Carta[50];
        for (int i = 0; i < mazzo.length; i++) {
            mazzo[i] = new Carta();
        }
        return mazzo;
    }

    public Carta[] generaMano() {
        Carta[] mano = new Carta[10];
        for (int i = 0; i < 5; i++) {
            mano[i] = mazzo[i];
        }
        return mano;
    }

    public void evocaCarta(){
        Carta cartaDaEvocare = mano[0];
        for (int i = 1; i < mano.length; i++) {
            if (mano[i] != null) {
                if (cartaDaEvocare.hp < mano[i].hp) {
                    cartaDaEvocare = mano[i];
                }
            }
        }
        boolean evocata = false;
        for (int i = 0; i < campo.length; i++) {
            if (campo[i] == null) {
                campo[i] = cartaDaEvocare;
                System.out.println("Carta evocata: " + campo[i].nome);
                evocata = true;
                break;
            }
        }
        if (!evocata) {
            System.out.println("Campo pieno, impossibile evocare una nuova carta.");
        }
    }

    public void battaglia(Giocatore avversario, boolean insertionSort) {
        if (insertionSort) {
            this.campo = Utility.insertionSortTotale(this.campo);
        }
        else {
            this.campo = Utility.selectionSortTotale(this.campo);
        }
        for (int i = 0; i < campo.length; i++) {
            if (campo[i] != null){
                if (avversario.campoVuoto() && avversario.vita > 0){
                    avversario.vita -= 1;
                    System.out.println("Il giocatore " + avversario.nome + " ha subito un attacco diretto! Vita rimanente: " + avversario.vita + " HP");
                    continue;
                }
                else if (avversario.vita <= 0){
                    System.out.println("Il giocatore " + avversario.nome + " è stato sconfitto!");
                    break;
                }
                switch (campo[i].target) {
                    case ATK_FORTE:
                        System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", attaccherà la carta con l'ATK più alto di " + avversario.nome + ".");
                        Carta sottoAttacco = avversario.campo[0];
                        for (int j = 0; j < avversario.campo.length; j++) {
                            if (sottoAttacco == null) {
                                sottoAttacco = avversario.campo[j];
                                continue;
                            }
                            if (avversario.campo[j] != null) {
                                if (sottoAttacco.atk < avversario.campo[j].atk) {
                                    sottoAttacco = avversario.campo[j];
                                }
                            }
                        }
                        int danno = campo[i].atk - sottoAttacco.def;
                        if (danno > 0) {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto " + danno + " danni alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= danno;
                        }
                        else {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto 1 danno alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= 1;
                        }
                        campo[i].usoAbilita(sottoAttacco);
                        if (sottoAttacco.hp <= 0) {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", è stata distrutta!");
                            for (int k = 0; k < avversario.campo.length; k++) {
                                if (avversario.campo[k] != null && avversario.campo[k].equals(sottoAttacco)) {
                                    avversario.campo[k] = null;
                                    break;
                                }
                            }
                        }
                        else {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", ha ora " + sottoAttacco.hp + " HP rimanenti.");
                        }
                        break;
                    
                    case ATK_DEBOLE:
                        System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", attaccherà la carta con l'ATK più basso di " + avversario.nome + ".");
                        sottoAttacco = avversario.campo[0];
                        for (int j = 0; j < avversario.campo.length; j++) {
                            if (sottoAttacco == null) {
                                sottoAttacco = avversario.campo[j];
                                continue;
                            }
                            if (avversario.campo[j] != null) {
                                if (sottoAttacco.atk > avversario.campo[j].atk) {
                                    sottoAttacco = avversario.campo[j];
                                }
                            }
                        }
                        danno = campo[i].atk - sottoAttacco.def;
                        if (danno > 0) {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto " + danno + " danni alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= danno;
                        }
                        else {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto 1 danno alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= 1;
                        }
                        campo[i].usoAbilita(sottoAttacco);
                        if (sottoAttacco.hp <= 0) {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", è stata distrutta!");
                            for (int k = 0; k < avversario.campo.length; k++) {
                                if (avversario.campo[k] != null && avversario.campo[k].equals(sottoAttacco)) {
                                    avversario.campo[k] = null;
                                    break;
                                }
                            }
                        }
                        else {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", ha ora " + sottoAttacco.hp + " HP rimanenti.");
                        }
                        break;
                    
                    case DEF_FORTE:
                        System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", attaccherà la carta con la DEF più alta di " + avversario.nome + ".");
                        sottoAttacco = avversario.campo[0];
                        for (int j = 0; j < avversario.campo.length; j++) {
                            if (sottoAttacco == null) {
                                sottoAttacco = avversario.campo[j];
                                continue;
                            }
                            if (avversario.campo[j] != null) {
                                if (sottoAttacco.def < avversario.campo[j].def) {
                                    sottoAttacco = avversario.campo[j];
                                }
                            }
                        }
                        danno = campo[i].atk - sottoAttacco.def;
                        if (danno > 0) {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto " + danno + " danni alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= danno;
                        }
                        else {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto 1 danno alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= 1;
                        }
                        campo[i].usoAbilita(sottoAttacco);
                        if (sottoAttacco.hp <= 0) {
                            System.out.println("La carta " + sottoAttacco.nome + "di " + avversario.nome + ", è stata distrutta!");
                            for (int k = 0; k < avversario.campo.length; k++) {
                                if (avversario.campo[k] != null && avversario.campo[k].equals(sottoAttacco)) {
                                    avversario.campo[k] = null;
                                    break;
                                }
                            }
                        }
                        else {
                            System.out.println("La carta " + sottoAttacco.nome + "di " + avversario.nome + ", ha ora " + sottoAttacco.hp + " HP rimanenti.");
                        }
                        break;

                    case DEF_DEBOLE:
                        System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", attaccherà la carta con la DEF più bassa di " + avversario.nome + ".");
                        sottoAttacco = avversario.campo[0];
                        for (int j = 0; j < avversario.campo.length; j++) {
                            if (sottoAttacco == null) {
                                sottoAttacco = avversario.campo[j];
                                continue;
                            }
                            if (avversario.campo[j] != null) {
                                if (sottoAttacco.def > avversario.campo[j].def) {
                                    sottoAttacco = avversario.campo[j];
                                }
                            }
                        }
                        danno = campo[i].atk - sottoAttacco.def;
                        if (danno > 0) {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto " + danno + " danni alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= danno;
                        }
                        else {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto 1 danno alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= 1;
                        }
                        campo[i].usoAbilita(sottoAttacco);
                        if (sottoAttacco.hp <= 0) {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", è stata distrutta!");
                            for (int k = 0; k < avversario.campo.length; k++) {
                                if (avversario.campo[k] != null && avversario.campo[k].equals(sottoAttacco)) {
                                    avversario.campo[k] = null;
                                    break;
                                }
                            }
                        }
                        else {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + " ha ora " + sottoAttacco.hp + " HP rimanenti.");
                        }
                        break;

                    case HP_ALTO:
                        System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", attaccherà la carta con gli HP più alti di " + avversario.nome + ".");
                        sottoAttacco = avversario.campo[0];
                        for (int j = 0; j < avversario.campo.length; j++) {
                            if (sottoAttacco == null) {
                                sottoAttacco = avversario.campo[j];
                                continue;
                            }
                            if (avversario.campo[j] != null) {
                                if (sottoAttacco.hp < avversario.campo[j].hp) {
                                    sottoAttacco = avversario.campo[j];
                                }
                            }
                        }
                        danno = campo[i].atk - sottoAttacco.def;
                        if (danno > 0) {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto " + danno + " danni alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= danno;
                        }
                        else {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto 1 danno alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= 1;
                        }
                        campo[i].usoAbilita(sottoAttacco);
                        if (sottoAttacco.hp <= 0) {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", è stata distrutta!");
                            for (int k = 0; k < avversario.campo.length; k++) {
                                if (avversario.campo[k] != null && avversario.campo[k].equals(sottoAttacco)) {
                                    avversario.campo[k] = null;
                                    break;
                                }
                            }
                        }
                        else {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", ha ora " + sottoAttacco.hp + " HP rimanenti.");
                        }
                        break;

                    case HP_BASSO:
                        System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", attaccherà la carta con gli HP più bassi di " + avversario.nome + ".");
                        sottoAttacco = avversario.campo[0];
                        for (int j = 0; j < avversario.campo.length; j++) {
                            if (sottoAttacco == null) {
                                sottoAttacco = avversario.campo[j];
                                continue;
                            }
                            if (avversario.campo[j] != null) {
                                if (sottoAttacco.hp > avversario.campo[j].hp) {
                                    sottoAttacco = avversario.campo[j];
                                }
                            }
                        }
                        danno = campo[i].atk - sottoAttacco.def;
                        if (danno > 0) {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto " + danno + " danni alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= danno;
                        }
                        else {
                            System.out.println("La carta " + campo[i].nome + ", di " + this.nome + ", ha inflitto 1 danno alla carta " + sottoAttacco.nome + ", di " + avversario.nome + ".");
                            sottoAttacco.hp -= 1;
                        }
                        campo[i].usoAbilita(sottoAttacco);
                        if (sottoAttacco.hp <= 0) {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", è stata distrutta!");
                            for (int k = 0; k < avversario.campo.length; k++) {
                                if (avversario.campo[k] != null && avversario.campo[k].equals(sottoAttacco)) {
                                    avversario.campo[k] = null;
                                    break;
                                }
                            }
                        }
                        else {
                            System.out.println("La carta " + sottoAttacco.nome + ", di " + avversario.nome + ", ha ora " + sottoAttacco.hp + " HP rimanenti.");
                        }
                        break;
                    default:
                        break;
                }
            }
        }
    }

    public void pescaCarta(){
        boolean mazzoVuoto = this.mazzoVuoto();
        boolean manoVuota = this.manoVuota();
        boolean pescato = false;
        for (int i = 0; i < mano.length && !manoVuota && !mazzoVuoto && !pescato; i++) {
            if (mano[i] == null){
                for (int j = 0; j < mazzo.length; j++) {
                    if (mazzo[j] != null){
                        mano[i] = mazzo[j];
                        mazzo[j] = null;
                        System.out.println("Carta pescata: " + mano[i].nome);
                        pescato = true;
                        break;
                    }
                }
            }
        }
        if (mazzoVuoto){
            System.out.println("Il mazzo è vuoto, impossibile pescare una nuova carta.");
        }
        else if (!manoVuota && !pescato){
            System.out.println("La mano è piena, impossibile pescare una nuova carta.");
        }
    }

    public boolean mazzoVuoto(){
        for (int i = 0; i < mazzo.length; i++) {
            if (mazzo[i] != null){
                return false;
            }
        }
        return true;
    }

    public boolean manoVuota(){
        for (int i = 0; i < mano.length; i++) {
            if (mano[i] != null){
                return false;
            }
        }
        return true;
    }

    public boolean campoVuoto(){
        for (int i = 0; i < campo.length; i++) {
            if (campo[i] != null){
                return false;
            }
        }
        return true;
    }

    public boolean isSconfitto(){
        return vita <= 0;
    }
}