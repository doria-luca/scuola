package QuartaIC.TPSIT.Thread;

public class Contatore {
    private int contatore;
    public Contatore(int contatore) {
        this.contatore = contatore;
    }

    public int getContatore() {
        return contatore;
    }
    
    public void incrementa(){
        contatore++;
    }
}