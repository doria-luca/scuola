package QuartaIC.TPSIT.KaitenZushi;

import java.util.concurrent.atomic.AtomicInteger;

public class Ristorante {
    private Cuoco[] cuochi;
    private Nastro nastro;
    private AtomicInteger piattiVenduti;
    private AtomicInteger clientiDelGiorno;
    private AtomicInteger ricaviDelGiorno;
    public Ristorante() {
        this.cuochi = new Cuoco[10];
        this.nastro = Nastro.getInstance();
        this.piattiVenduti = new AtomicInteger(0);
        this.clientiDelGiorno = new AtomicInteger(0);
        this.ricaviDelGiorno = new AtomicInteger(0);
    }

    public Cuoco[] getCuochi() {
        return cuochi;
    }

    public Nastro getNastro() {
        return nastro;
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

    public void setCuochi(Cuoco[] c){
        this.cuochi = c;
    }

    public synchronized void creaPiatto() {
        nastro.creaPiatto();
        notifyAll();
    }

    public synchronized void prendiPiatto(Cliente c) {
        Piatto p = nastro.prendiPiatto(c);
        clientiDelGiorno.incrementAndGet();
        piattiVenduti.incrementAndGet();
        ricaviDelGiorno.addAndGet(p.getPrezzo());
        notifyAll();
    }
}