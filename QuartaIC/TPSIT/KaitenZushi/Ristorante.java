package QuartaIC.TPSIT.KaitenZushi;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

public class Ristorante {
    private static final String[] NOMI_PIATTI = {"Nigiri Salmone", "Hosomaki Tonno", "Uramaki Ebiten", "Gunkan Tobiko", "Sashimi Misto"};
    private static final int[] PREZZI_PIATTI = {5, 8, 3, 10, 4};
    
    private Piatto[] piatti;
    private Cuoco[] cuochi;
    private AtomicInteger piattiDisponibili;
    private AtomicInteger piattiVenduti;
    private AtomicInteger clientiDelGiorno;
    private AtomicInteger ricaviDelGiorno;
    private ReentrantLock lockCuochi = new ReentrantLock();
    private ReentrantLock lockClienti = new ReentrantLock();
    public Ristorante() {
        this.piatti = new Piatto[30];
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

    public AtomicInteger getPiattiDisponibili() {
        return piattiDisponibili;
    }

    public AtomicInteger getPiattiVenduti() {
        return piattiVenduti;
    }

    public AtomicInteger getClientiDelGiorno() {
        return clientiDelGiorno;
    }

    public AtomicInteger getRicaviDelGiorno() {
        return ricaviDelGiorno;
    }

    public void setCuochi(Cuoco[] cuochi) {
        this.cuochi = cuochi;
    }
    
    public void creaPiatto(Cuoco cuoco){
        lockCuochi.lock();
        try {
            if (piattiDisponibili.get() < piatti.length){
                for (int i = 0; i < piatti.length; i++) {
                    if (piatti[i] == null){
                        int index = (int) (Math.random() * NOMI_PIATTI.length);
                        piatti[i] = new Piatto(NOMI_PIATTI[index], PREZZI_PIATTI[index]);
                        piattiDisponibili.incrementAndGet();
                        break;
                    }
                }
            }
        } finally {
            lockCuochi.unlock();
        }
    }

    public void prendiPiatto(Cliente c){
        lockClienti.lock();
        try {
        if (piattiDisponibili.get() > 0){
            for (int i = 0; i < this.piatti.length; i++) {
                if (this.piatti[i] != null) {
                    c.setPiatto(piatti[i]);
                    if (!c.isHaGiaMangiato()) {
                        clientiDelGiorno.incrementAndGet();
                        c.setHaGiaMangiato(true);
                    }
                    piattiVenduti.incrementAndGet();
                    ricaviDelGiorno.addAndGet(piatti[i].getPrezzo());
                    
                    piatti[i] = null;
                    piattiDisponibili.decrementAndGet();
                    break;
                }
            }
        }
    } finally {
            lockClienti.unlock();
        }
    }
}