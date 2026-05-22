package UMLACodice;

public class Ordine {
    private int numero;
    private DateTime dataOra;
    public Ordine(int numero, DateTime dataOra) {
        this.numero = numero;
        this.dataOra = dataOra;
    }
    public int getNumero() {
        return numero;
    }
    
    public DateTime getDataOra() {
        return dataOra;
    }   
}
