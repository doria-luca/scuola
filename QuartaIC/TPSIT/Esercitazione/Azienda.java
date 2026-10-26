package QuartaIC.TPSIT.Esercitazione;

import java.util.concurrent.atomic.AtomicInteger;

public class Azienda {
    private Pacco[] pacchi;
    private AtomicInteger pacchiAssegnati;
    private AtomicInteger pacchiNonAssegnati;
    public Azienda(Pacco[] pacchi) {
        this.pacchi = pacchi;
        this.pacchiAssegnati = new AtomicInteger(0);
        this.pacchiNonAssegnati = new AtomicInteger(pacchi.length);
    }

    
}
