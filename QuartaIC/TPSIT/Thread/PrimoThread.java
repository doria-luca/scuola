package QuartaIC.TPSIT.Thread;

public class PrimoThread extends Thread {
    public Contatore contatore;
    public PrimoThread(Contatore contatore) {
        this.contatore = contatore;
    }

    @Override 
    public void run() {
        for (int i = 0; i < 1000; i++) {
            contatore.incrementa();
            System.out.println("T: " + contatore.getContatore());
        }
    }

}