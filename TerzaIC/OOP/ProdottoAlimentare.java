package OOP;

import java.util.Locale;

public class ProdottoAlimentare extends Prodotto{
    private final int calorie;
    private boolean richiedeRefrigerazione;
    public ProdottoAlimentare(String nome, double prezzo, int calorie, boolean richiedeRefrigerazione) {
        super(nome, prezzo);
        this.calorie = calorie;
        this.richiedeRefrigerazione = richiedeRefrigerazione;
    }

    public int getCalorie() {
        return calorie;
    }

    public boolean isRichiedeRefrigerazione() {
        return richiedeRefrigerazione;
    }

    @Override
    public String toString(){
        return "Prodotto: " + this.nome + " - Prezzo: " + String.format(Locale.US, "%.2f", this.prezzo) + " - Calorie: " + this.calorie + " - Richiede refrigerazione: " + this.richiedeRefrigerazione + " - Tipo: Alimentare";
    }
}
