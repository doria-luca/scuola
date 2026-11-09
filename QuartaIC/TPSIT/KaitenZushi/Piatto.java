package QuartaIC.TPSIT.KaitenZushi;

public class Piatto {
    private String nomePiatto;
    private int prezzo;
    public Piatto(String nomePiatto, int prezzo) {
        this.nomePiatto = nomePiatto;
        this.prezzo = prezzo;
    }

    public String getNomePiatto() {
        return nomePiatto;
    }

    public int getPrezzo() {
        return prezzo;
    }
}
