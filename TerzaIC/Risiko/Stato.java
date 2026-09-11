package Risiko;

import java.util.ArrayList;
import java.util.List;

public abstract class Stato {
    private final String nome;
    private List<Stato> statiConfinanti;
    private Colore whoHasIt;
    private int armateSuEsso;
    public Stato(String nome, Colore whoHasIt, int armateSuEsso) {
        this.nome = nome;
        this.statiConfinanti = new ArrayList<>();
        this.whoHasIt = whoHasIt;
        this.armateSuEsso = armateSuEsso;
    }

    public String getNome() {
        return nome;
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
