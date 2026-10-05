package QuartaIC.Informatica.EsercitazioneRipassoComplessivo;

public class ElementoCinematogrfico extends ElementoGenerico implements Classificabile{
    private final int annoUscita;
    private final String nomeRegista;
    private final String nomeAttore;
    private final String nomeAttrice;
    
    public ElementoCinematogrfico(String titolo, int annoUscita, String nomeRegista, String nomeAttore,
            String nomeAttrice) {
        super(titolo);
        this.annoUscita = annoUscita;
        this.nomeRegista = nomeRegista;
        this.nomeAttore = nomeAttore;
        this.nomeAttrice = nomeAttrice;
    }

    @Override 
    public String toString()  {
        return "[FILM] " + super.toString();
    }

    public int getAnnoUscita() {
        return annoUscita;
    }


    public String getNomeRegista() {
        return nomeRegista;
    }


    public String getNomeAttore() {
        return nomeAttore;
    }


    public String getNomeAttrice() {
        return nomeAttrice;
    }
}
