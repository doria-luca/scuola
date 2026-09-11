package Risiko;

import java.util.ArrayList;
import java.util.List;

public class Giocatore {
    private final String nome;
    private final Colore colore;
    private List<Integer> statiConquistati;
    private List<Carta> carte;
    public Giocatore(String nome, Colore colore) {
        this.nome = nome;
        this.colore= colore;
        this.statiConquistati = new ArrayList<>();
        this.carte = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public Colore getColore() {
        return colore;
    }

    public List<Integer> getStatiConquistati() {
        return statiConquistati;
    }

    public List<Carta> getCarte() {
        return carte;
    }
}