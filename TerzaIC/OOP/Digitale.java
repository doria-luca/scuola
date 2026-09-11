package OOP;

import java.util.Locale;

public class Digitale extends Prodotto implements Scontabile, Spedibile{
    public Digitale(String nome, double prezzo) {
        super(nome, prezzo);
    }

    @Override
    public String toString() {
        return "Prodotto: " + this.nome + " - Prezzo: " + String.format(Locale.US, "%.2f", this.prezzo) + " - Tipo: Digitale";
    }

    @Override
    public void applicaSconto(int percentuale) {
        this.prezzo -= (prezzo * percentuale) / 100;
    }

    @Override
    public double getPrezzoAttuale() {
        return this.prezzo;
    }

    @Override
    public double calcolaSpese() {
        return 0.0;
    }

    @Override
    public String corriere() {
        return "Download Diretto";
    }
}