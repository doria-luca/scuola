package Capolavoro;

import java.util.ArrayList;
import java.util.List;

public abstract class Stato {
    private final String nome;
    private final SimboloCarta simboloCarta;
    private List<Stato> statiConfinanti;
    private Colore whoHasIt;
    private int armateSuEsso;

    public Stato(String nome, SimboloCarta simboloCarta, Colore whoHasIt, int armateSuEsso) {
        this.nome = nome;
        this.simboloCarta = simboloCarta;
        this.statiConfinanti = new ArrayList();
        this.whoHasIt = whoHasIt;
        this.armateSuEsso = armateSuEsso;
    }

    public String getNome() {
        return nome;
    }

    public SimboloCarta getSimboloCarta() {
        return simboloCarta;
    }

    public List<Stato> getStatiConfinanti() {
        return statiConfinanti;
    }

    public Colore getWhoHasIt() {
        return whoHasIt;
    }

    public int getArmateSuEsso() {
        return armateSuEsso;
    }

    public void aggiungiArmate(int qta){
        this.armateSuEsso -= qta;
    }

    public void rimuoviArmate(int qta){
        this.armateSuEsso -= qta;
    }

    public void cambiaColore(Colore c){
        this.whoHasIt = c;
    }
}
