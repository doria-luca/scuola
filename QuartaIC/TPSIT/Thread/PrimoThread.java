package QuartaIC.TPSIT.Thread;

public class PrimoThread extends Thread {
    private String nome;
    public Contatore contatore;
    public PrimoThread(String nome, Contatore contatore) {
        this.nome = nome;
        this.contatore = contatore;
    }

    @Override 
    public void run() {
        for (int i = 0; i < 1000; i++) {
            contatore.incrementa();
            System.out.println(this.nome + ": " + contatore.getContatore());
        }
    }

}