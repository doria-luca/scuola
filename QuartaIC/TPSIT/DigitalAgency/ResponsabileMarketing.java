package QuartaIC.TPSIT.DigitalAgency;

public class ResponsabileMarketing extends Dipendente {
    public ResponsabileMarketing(String nome, Agenzia agenzia, Registro registro, int numOperazioni) {
        super(nome, agenzia, registro, numOperazioni);
    }

    @Override
    public void run() {
        for (int i = 0; i < numOperazioni; i++) {
            Campagna c = agenzia.getCampagnaCasuale();
            try {
                c.iniziaScrittura();
                try {
                    double delta = -1000 + Math.random() * 2000;
                    boolean risultato = c.modificaBudget(delta);
                    if (risultato) {
                        registro.registra(getName() + " modifica il budget");
                    } else {
                        registro.registra(getName() + " modifica rifiutata: budget insufficiente");
                    }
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
