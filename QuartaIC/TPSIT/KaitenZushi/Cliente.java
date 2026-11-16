package QuartaIC.TPSIT.KaitenZushi;

public class Cliente implements Runnable{
    private String nome;
    private Piatto piatto;
    private Ristorante ristorante;
    private boolean haGiaMangiato = false;
    public Cliente(String nome, Ristorante ristorante) {
        this.nome = nome;
        this.piatto = null;
        this.ristorante = ristorante;
        this.haGiaMangiato = false;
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

    public boolean isHaGiaMangiato() {
        return haGiaMangiato;
    }

    public void setPiatto(Piatto piatto) {
        this.piatto = piatto;
    }

    public void setHaGiaMangiato(boolean haGiaMangiato) {
        this.haGiaMangiato = haGiaMangiato;
    }

    @Override
    public void run() {
        double scelta = 1;
        while (scelta > 0.3){
            synchronized (ristorante.getNastro()) {
                while (ristorante.getNastro().isEmpty()){
                    try {
                        wait();
                    } catch (InterruptedException e) {}
                }
                ristorante.prendiPiatto(this);
                scelta = Math.random();
            } 
        }
    }
}
