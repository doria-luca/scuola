package QuartaIC.TPSIT.DigitalAgency;

public class Campagna {
    private final int id;
    private final String cliente;
    private double budget;
    private int visualizzazioni;
    private int click;
    private int conversioni;
    private int lettoriAttivi = 0;
    private boolean scrittoreAttivo = false;
    private int scrittoriInAttesa = 0;

    public Campagna(int id, String cliente, double budget) {
        this.id = id;
        this.cliente = cliente;
        this.budget = budget;
    }

    public synchronized void iniziaLettura() throws InterruptedException {
        while (scrittoreAttivo || scrittoriInAttesa > 0) {
            wait();
        }
        lettoriAttivi++;
    }

    public synchronized void fineLettura() {
        lettoriAttivi--;
        if (lettoriAttivi == 0) {
            notifyAll();
        }
    }

    public synchronized void iniziaScrittura() throws InterruptedException {
        scrittoriInAttesa++;
        try {
            while (scrittoreAttivo || lettoriAttivi > 0) {
                wait();
            }
            scrittoriInAttesa--;
            scrittoreAttivo = true;
        } catch (InterruptedException e) {
            scrittoriInAttesa--;
            notifyAll();
            throw e;
        }
    }

    public synchronized void fineScrittura() {
        scrittoreAttivo = false;
        notifyAll();
    }

    public void aggiornaStatistiche(int v, int c, int conv) {
        visualizzazioni += v;
        click += c;
        conversioni += conv;
    }

    public boolean modificaBudget(double delta) {
        if (budget + delta < 0) return false;
        budget += delta;
        return true;
    }

    public String leggiStatistiche() {
        return "Campagna " + id + " | Cliente: " + cliente + " | Budget: " + (Math.floor(budget * 100) / 100) + " | Visualizzazioni: " + visualizzazioni + " | Click: " + click + " | Conversioni: " + conversioni;
    }

    public double getBudget() {
        return budget;
    }
}