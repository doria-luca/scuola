package QuartaIC.TPSIT.DigitalAgency;

public abstract class Dipendente extends Thread {
    protected Agenzia agenzia;
    protected Registro registro;
    protected int numOperazioni;

    public Dipendente(String nome, Agenzia agenzia, Registro registro, int numOperazioni) {
        super(nome);
        this.agenzia = agenzia;
        this.registro = registro;
        this.numOperazioni = numOperazioni;
    }

    protected void pausa(int min, int max) throws InterruptedException {
        int tempo = min + (int) (Math.random() * (max - min + 1));
        Thread.sleep(tempo);
    }
}
