package QuartaIC.TPSIT.Esercitazione;

public class Operatore implements Runnable {
    private Azienda azienda;
    public Operatore(Azienda azienda) {
        this.azienda = azienda;
    }

    public Azienda getAzienda() {
        return azienda;
    }
    
    @Override
    public void run() {
        while (azienda.getPacchiDisponibili().get() > 0) { 
            synchronized(azienda) {
                azienda.prendiPacco();
            }
        }
    }
}