package OOP;

import java.util.Locale;

public class Elettronico extends Prodotto implements Scontabile{
    private final int garanziaMesi;
    public Elettronico(String nome, double prezzo, int garanziaMesi) {
        super(nome, prezzo);
        this.garanziaMesi = garanziaMesi;
    }

    public int getGaranziaMesi() {
        return garanziaMesi;
    }
    
    @Override
    public String toString(){
        return "Prodotto: " + this.nome + " - Prezzo: " + String.format(Locale.US, "%.2f", this.prezzo) + " - Garanzia: " + this.garanziaMesi + " mesi" + " - Tipo: Elettronico";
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
