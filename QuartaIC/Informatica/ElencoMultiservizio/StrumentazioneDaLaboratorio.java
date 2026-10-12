package QuartaIC.Informatica.ElencoMultiservizio;

public class StrumentazioneDaLaboratorio extends RichiestaGenerica{
    private String categoria;
    private int livelloPrecisione;
    private int numeroDiSerie;
    public StrumentazioneDaLaboratorio(String codiceIdentificativo, String categoria, int livelloPrecisione,
            int numeroDiSerie) {
        super(codiceIdentificativo);
        this.categoria = categoria;
        this.livelloPrecisione = livelloPrecisione;
        this.numeroDiSerie = numeroDiSerie;
    }

    public String getCategoria() {
        return categoria;
    }

    public int getLivelloPrecisione() {
        return livelloPrecisione;
    }

    public int getNumeroDiSerie() {
        return numeroDiSerie;
    }

    @Override 
    public String toString(){
        return "[STRUMENTAZIONE] " + super.toString();
    }

    @Override 
    public String prospetto(){
        return this.categoria + " [" + this.numeroDiSerie +"] - Precisione: " + this.livelloPrecisione +  "(Codice: " + super.toString() + ")";
    }
}