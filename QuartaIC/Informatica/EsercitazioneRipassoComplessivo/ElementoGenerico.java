package QuartaIC.Informatica.EsercitazioneRipassoComplessivo;

public class ElementoGenerico{
    private String titolo;

    public ElementoGenerico(String titolo) {
        this.titolo = titolo;
    }

    public String getTitolo() {
        return titolo;
    }

    @Override 
    public String toString()  {
        return "\"" + titolo + "\"";
    }
}
