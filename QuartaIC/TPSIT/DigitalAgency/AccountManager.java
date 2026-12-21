package QuartaIC.TPSIT.DigitalAgency;

public class AccountManager extends Dipendente {
    public AccountManager(String nome, Agenzia agenzia, Registro registro, int numOperazioni) {
        super(nome, agenzia, registro, numOperazioni);
    }

    @Override
    public void run() {
        for (int i = 0; i < numOperazioni; i++) {
            Campagna c = agenzia.getCampagnaCasuale();
            try {
                c.iniziaLettura();
                try {
                    String dati = c.leggiStatistiche();
                    registro.registra(getName() + " consulta: " + dati);
                } finally {
                    c.fineLettura();
                }
                pausa(100, 500);
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
