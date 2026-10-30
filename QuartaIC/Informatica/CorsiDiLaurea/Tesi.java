package QuartaIC.Informatica.CorsiDiLaurea;

public class Tesi{
    private String titolo;
    public Tesi(String titolo) {
        this.titolo = titolo;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    @Override
    public String toString() {
        return "Tesi [Titolo: " + titolo + "]";
    }
}