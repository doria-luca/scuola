package QuartaIC.Informatica.EsercitazioneRipassoComplessivo;

public class ElementoMusicale extends ElementoGenerico implements Classificabile{
    private final String nomeArtista;
    private int numeroTracce;
    public ElementoMusicale(String titolo, String nomeArtista, int numeroTracce) {
        super(titolo);
        this.nomeArtista = nomeArtista;
        this.numeroTracce = numeroTracce;
    }
    
    @Override 
    public String toString()  {
        return "[MUSICA] " + super.toString();
    }

    public String getNomeArtista() {
        return nomeArtista;
    }


    public int getNumeroTracce() {
        return numeroTracce;
    }
}
