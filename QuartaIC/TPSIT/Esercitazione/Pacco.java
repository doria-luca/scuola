package QuartaIC.TPSIT.Esercitazione;

public class Pacco {
    private String contenuto;
    private String mittente;
    private String destinatario;
    public Pacco(String contenuto, String mittente, String destinatario) {
        this.contenuto = contenuto;
        this.mittente = mittente;
        this.destinatario = destinatario;
    }

    public String getContenuto() {
        return contenuto;
    }
    public String getMittente() {
        return mittente;
    }
    public String getDestinatario() {
        return destinatario;
    }
}