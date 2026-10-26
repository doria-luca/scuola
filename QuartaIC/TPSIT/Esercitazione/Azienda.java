package QuartaIC.TPSIT.Esercitazione;

import java.util.concurrent.atomic.AtomicInteger;

public class Azienda {
    private Pacco[] pacchi;
    private AtomicInteger pacchiAssegnati;
    private AtomicInteger pacchiDisponibili;
    private AtomicInteger richiesteDaOperatori;
    private AtomicInteger richiesteSoddisfatte;
    private AtomicInteger richiesteNonSoddisfatte;
    public Azienda(Pacco[] pacchi) {
        this.pacchi = pacchi;
        this.pacchiAssegnati = new AtomicInteger(0);
        this.pacchiDisponibili = new AtomicInteger(pacchi.length);
        this.richiesteDaOperatori = new AtomicInteger(0);
        this.richiesteSoddisfatte = new AtomicInteger(0);
        this.richiesteNonSoddisfatte = new AtomicInteger(0);
    }

    public Pacco[] getPacchi() {
        return pacchi;
    }

    public AtomicInteger getPacchiAssegnati() {
        return pacchiAssegnati;
    }

    public AtomicInteger getPacchiDisponibili() {
        return pacchiDisponibili;
    }

    public AtomicInteger getRichiesteDaOperatori() {
        return richiesteDaOperatori;
    }

    public AtomicInteger getRichiesteSoddisfatte() {
        return richiesteSoddisfatte;
    }

    public AtomicInteger getRichiesteNonSoddisfatte() {
        return richiesteNonSoddisfatte;
    }

    public boolean prendiPacco(){
        richiesteDaOperatori.incrementAndGet();
        if (this.pacchiDisponibili.get() > 0) {
            richiesteSoddisfatte.incrementAndGet();
            this.pacchiAssegnati.incrementAndGet();
            this.pacchiDisponibili.decrementAndGet();
            return true;
        } else {
            richiesteNonSoddisfatte.incrementAndGet();
            return false;
        }
    }
}