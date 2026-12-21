package QuartaIC.TPSIT.DigitalAgency;

public class Analista extends Dipendente {
    public Analista(String nome, Agenzia agenzia, Registro registro, int numOperazioni) {
        super(nome, agenzia, registro, numOperazioni);
    }

    @Override
    public void run() {
        for (int i = 0; i < numOperazioni; i++) {
            Campagna c = agenzia.getCampagnaCasuale();
            try {
                c.iniziaScrittura();
                try {
                    int v = 1 + (int) (Math.random() * 100);
                    int click = (int) (Math.random() * (v + 1));
                    int conversioni = (int) (Math.random() * (click + 1));
                    c.aggiornaStatistiche(v, click, conversioni);
                    registro.registra(getName() + " aggiorna la campagna");
                } finally {
                    c.fineScrittura();
                }
                pausa(100, 500);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
