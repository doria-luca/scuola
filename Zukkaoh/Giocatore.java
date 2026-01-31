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
        Carta cartaDaEvocare = this.mano[0];
        int pos = -1;
        for (int i = 0; i < this.mano.length; i++) {
            if (mano[i] != null && cartaDaEvocare == null){
                cartaDaEvocare = this.mano[i];
                pos = i;
            }
            else if (mano[i] != null && cartaDaEvocare != null){
                if (mano[i].hp > cartaDaEvocare.hp){
                    cartaDaEvocare = this.mano[i];
                    pos = i;
                }
            }
        }
        if (pos != -1 && this.spazioCampo() > 0){
            for (int i = 0; i < this.campo.length; i++) {
                if (this.campo[i] == null){
                    this.campo[i] = cartaDaEvocare;
                    this.mano[pos] = null;
                    System.out.println("Carta evocata: " + cartaDaEvocare.nome);
                    return;
                }
            }
        }
        if (this.spazioMano() == 5){
            System.out.println("La mano è vuota, impossibile evocare una nuova carta.");
            return;
        }
        else if (this.spazioCampo() == 0){
            System.out.println("Il campo è pieno, impossibile evocare una nuova carta.");
            return;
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
                if (avversario.spazioCampo() == 5){
                    if (avversario.vita > 0){
                        avversario.vita--;
                        System.out.println(avversario.nome + " non ha carte in campo. " + this.nome + " infligge 1 danno diretto.");
                    }
                    else {
                        System.out.println(avversario.nome + " è morto.");
                        return;
                    }
                }
                else {
                    Carta cartaSottoAttacco = avversario.campo[campo[i].trovaTarget(campo[i].target, avversario.campo)];
                    if (campo[i].abilita == null && cartaSottoAttacco.abilita == null){
                        if (campo[i].atk - cartaSottoAttacco.def > 1) {
                            int dannoInflitto = campo[i].atk - cartaSottoAttacco.def;
                            cartaSottoAttacco.hp -= dannoInflitto;
                            System.out.println(campo[i].nome + " attacca " + cartaSottoAttacco.nome + " infliggendo " + dannoInflitto + " danni.");
                        }
                        else {
                            cartaSottoAttacco.hp -= 1;
                            System.out.println(campo[i].nome + " attacca " + cartaSottoAttacco.nome + " infliggendo 1 danno.");
                        }
                    }
                    else {
                        campo[i].usoAbilita(cartaSottoAttacco);
                    }
                    if (cartaSottoAttacco.hp <= 0){
                        System.out.println(cartaSottoAttacco.nome + " è stato distrutto!");
                        for (int j = 0; j < avversario.campo.length; j++) {
                            if (avversario.campo[j] == cartaSottoAttacco){
                                avversario.campo[j] = null;
                                break;
                            }
                        }
                    }
                    else {
                        System.out.println(cartaSottoAttacco.nome + " ha " + cartaSottoAttacco.hp + " HP rimanenti.");
                    }
                }
            }
        }
    }

    public void pescaCarta(){
        int spazioMazzo = this.spazioMazzo();
        int spazioMano = this.spazioMano();
        boolean pescato = false;
        for (int i = 0; i < mano.length && spazioMano > 0 && spazioMazzo > 0 && !pescato; i++) {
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
        if (spazioMazzo == 0){
            System.out.println("Il mazzo è vuoto, impossibile pescare una nuova carta.");
        }
        else if (spazioMano == 0 && !pescato){
            System.out.println("La mano è piena, impossibile pescare una nuova carta.");
        }
    }

    public int spazioMazzo(){
        int counter = 0;
        for (int i = 0; i < mazzo.length; i++) {
            if (mazzo[i] == null){
                counter ++;
            }
        };
        return counter;
    }

    public int spazioMano(){
        int counter = 0;
        for (int i = 0; i < mano.length; i++) {
            if (mano[i] == null){
                counter ++;
            }
        }
        return counter;
    }

    public int spazioCampo(){
        int counter = 0;
        for (int i = 0; i < campo.length; i++) {
            if (campo[i] == null){
                counter ++;
            }
        }
        return counter;
    }

    public boolean isSconfitto(){
        return vita <= 0;
    }
}