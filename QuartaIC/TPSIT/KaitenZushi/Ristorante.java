package QuartaIC.TPSIT.KaitenZushi;

import java.util.concurrent.atomic.AtomicInteger;

public class Ristorante {
    private Piatto[] piatti;
    private Cuoco[] cuochi;
    private AtomicInteger piattiDisponibili;
    private AtomicInteger piattiVenduti;
    private AtomicInteger clientiDelGiorno;
    private AtomicInteger ricaviDelGiorno;
    public Ristorante(Cuoco[] cuochi) {
        this.piatti = new Piatto[25];
        this.cuochi = new Cuoco[10];
        this.piattiDisponibili = new AtomicInteger(0);
        this.piattiVenduti = new AtomicInteger(0);
        this.clientiDelGiorno = new AtomicInteger(0);
        this.ricaviDelGiorno = new AtomicInteger(0);
    }

    public Piatto[] getPiatti() {
        return piatti;
    }

    public Cuoco[] getCuochi() {
        return cuochi;
    }

    public int getPiattiDisponibili() {
        return piattiDisponibili.get();
    }

    public int getClientiDelGiorno() {
        return clientiDelGiorno.get();
    }

    public int getRicaviDelGiorno() {
        return ricaviDelGiorno.get();
    }

    public synchronized void prendiPiatto(Cliente c){
        if (this.getPiattiDisponibili() > 0){
            for (int i = 0; i < this.piatti.length; i++) {
                if (this.piatti[i] != null) {
                    c.setPiatto(piatti[i]);
                    clientiDelGiorno.incrementAndGet();
                    ricaviDelGiorno.addAndGet(piatti[i].getPrezzo());
                    piatti[i] = null;
                    return;
                }
            }
        }
    }
}