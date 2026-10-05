package QuartaIC.Informatica.EsercitazioneRipassoComplessivo;

public class ElementoLetterario extends ElementoGenerico implements Classificabile{
    private final String nomeAutore;
    private final int numeroPagine;
    private final int codiceISBN;
    public ElementoLetterario(String titolo, String nomeAutore, int numeroPagine, int codiceISBN) {
        super(titolo);
        this.nomeAutore = nomeAutore;
        this.numeroPagine = numeroPagine;
        this.codiceISBN = codiceISBN;
    }
    
    @Override 
    public String toString(){
        return "[LIBRO] " + super.toString();
    }

    public String getNomeAutore() {
        return nomeAutore;
    }

    public int getNumeroPagine() {
        return numeroPagine;
    }

    public int getCodiceISBN() {
        return codiceISBN;
    }
}
