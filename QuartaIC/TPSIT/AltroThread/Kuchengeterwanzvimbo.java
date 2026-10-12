package QuartaIC.TPSIT.AltroThread;

import java.util.concurrent.atomic.AtomicInteger;

public class Kuchengeterwanzvimbo {
    private final String xCosa;
    private final int posti;
    AtomicInteger postiLiberi;
    AtomicInteger bigliettiVenduti;
    public Kuchengeterwanzvimbo(String xCosa, int posti) {
        this.xCosa = xCosa;
        this.posti = posti;
        this.postiLiberi = new AtomicInteger(posti);
        this.bigliettiVenduti = new AtomicInteger(0);
    }

    public String getxCosa() {
        return xCosa;
    }

    public int getPosti() {
        return posti;
    }

    public int getPostiLiberi() {
        return postiLiberi.get();
    }

    public int getBigliettiVenduti() {
        return bigliettiVenduti.get();
    }

    public synchronized boolean compraKuchengeterwanzvimbo(){
        if (postiLiberi.get() > 0) {
            postiLiberi.decrementAndGet();
            bigliettiVenduti.incrementAndGet();
            return true;
        }
        return false;
    }
}
