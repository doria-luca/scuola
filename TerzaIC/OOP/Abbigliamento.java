package OOP;

import java.util.Locale;

public class Abbigliamento extends Prodotto implements Scontabile{
    private final String taglia;
    public Abbigliamento(String nome, double prezzo, String taglia) {
        super(nome, prezzo);
        this.taglia = taglia;
    }

    public String getTaglia() {
        return taglia;
    }
    
    @Override
    public String toString(){
        return "Prodotto: " + this.nome + " - Prezzo: " + String.format(Locale.US, "%.2f", this.prezzo) + " - Taglia: " + this.taglia + " - Tipo: Abbigliamento";
    }

    @Override
    public void applicaSconto(int percentuale){
        this.prezzo -= (prezzo * percentuale) / 100;
    }

    @Override
    public double getPrezzoAttuale(){
        return this.prezzo;
    }
}
