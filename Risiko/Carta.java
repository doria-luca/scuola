package Risiko;

public class Carta {
    private SimboloCarta simbolo;
    private Stato stato;
    public Carta(SimboloCarta simbolo, Stato stato) {
        this.simbolo = simbolo;
        this.stato = stato;
    }

    public SimboloCarta getSimbolo() {
        return simbolo;
    }

    public Stato getStato() {
        return stato;
    }
}