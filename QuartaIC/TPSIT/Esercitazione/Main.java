package QuartaIC.TPSIT.Esercitazione;

public class Main {
    public static void main(String[] args) {
        Pacco[] pacchi = new Pacco[120];
        for (int i = 0; i < pacchi.length; i++) {
            pacchi[i] = new Pacco("PIENO", "MITTENTE", "DESTINATARIO");
        }

        Azienda azienda = new Azienda(pacchi);

        Operatore[] operatori = new Operatore[50];
        Thread[] threads = new Thread[50];
        for (int i = 0; i < operatori.length; i++) {
            operatori[i] = new Operatore(azienda);
            threads[i] = new Thread(operatori[i]);
        }
        for (int i = 0; i < threads.length; i++) {
            threads[i].start();
        }

        System.out.println("Pacchi iniziali: " + pacchi.length);
        System.out.println("Pacchi assegnati: " + azienda.getPacchiAssegnati().get());
        System.out.println("Pacchi disponibili: " + azienda.getPacchiDisponibili().get());
        System.out.println("Richieste da operatori: " + azienda.getRichiesteDaOperatori().get());
        System.out.println("Richieste soddisfatte: " + azienda.getRichiesteSoddisfatte().get());
        System.out.println("Richieste non soddisfatte: " + azienda.getRichiesteNonSoddisfatte().get());
    }
}
