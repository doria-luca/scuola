package QuartaIC.TPSIT.DigitalAgency;

public class Main {
    public static void main(String[] args) {
        Agenzia agenzia = new Agenzia(50);
        Registro registro = new Registro();
        Dipendente[] dipendenti = new Dipendente[85];
        int posizione = 0;

        for (int i = 0; i < 30; i++) {
            dipendenti[posizione] = new Analista("Analista " + (i + 1), agenzia, registro, 20);
            posizione++;
        }

        for (int i = 0; i < 15; i++) {
            dipendenti[posizione] = new ResponsabileMarketing("Responsabile " + (i + 1), agenzia, registro, 20);
            posizione++;
        }

        for (int i = 0; i < 40; i++) {
            dipendenti[posizione] = new AccountManager("Account Manager " + (i + 1), agenzia, registro, 20);
            posizione++;
        }

        for (Dipendente dipendente : dipendenti) {
            dipendente.start();
        }

        for (Dipendente dipendente : dipendenti) {
            try {
                dipendente.join();
            }catch (InterruptedException e) {
                return;
            }
        }

        registro.stampaRiepilogo();

        System.out.println("\n========== STATO FINALE ==========");
        for (Campagna c : agenzia.getCampagne()) {
            try {
                c.iniziaLettura();
                try {
                    System.out.println(c.leggiStatistiche());
                } finally {
                    c.fineLettura();
                }
            } catch (InterruptedException e) {
                return;
            }
        }
    }
}
