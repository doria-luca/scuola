package QuartaIC.TPSIT.KaitenZushi;

public class Cliente implements Runnable{
    private String nome;
    private Piatto piatto;
    private Ristorante ristorante;
    public Cliente(String nome, Ristorante ristorante) {
        this.nome = nome;
        this.piatto = null;
        this.ristorante = ristorante;
    }

    public String getNome() {
        return nome;
    }

    public Piatto getPiatto() {
        return piatto;
    }

    public Ristorante getRistorante() {
        return ristorante;
    }

    public void setPiatto(Piatto piatto) {
        this.piatto = piatto;
    }

    @Override
    public void run() {
        double scelta = 1;
        while (scelta > 0.5){
            ristorante.prendiPiatto(this);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {}
            scelta = Math.random();
        }
    }
}
