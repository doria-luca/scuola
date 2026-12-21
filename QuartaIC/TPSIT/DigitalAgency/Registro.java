package QuartaIC.TPSIT.DigitalAgency;

import java.util.ArrayList;
import java.util.List;

public class Registro {
    private List<String> operazioni;
    private int contatore;

    public Registro() {
        operazioni = new ArrayList<>();
        contatore = 0;
    }

    public synchronized void registra(String msg) {
        contatore++;
        operazioni.add(contatore + " - " + msg);
    }

    public synchronized void stampaRiepilogo() {
        System.out.println("\n========== REGISTRO ==========");
        for (String operazione : operazioni) {
            System.out.println(operazione);
        }
    }
}
