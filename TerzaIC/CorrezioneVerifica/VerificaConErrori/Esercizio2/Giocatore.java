package CorrezioneVerifica.VerificaConErrori.Esercizio2;

import java.util.Arrays;

public class Giocatore {
    private final String nome;
    private int golSegnati;
    private int assistForniti;
    private int falliCommessi;
    private int minutiPossessoPalla;
    private int occasioniGolFallite;
    private double fitness;
    public Giocatore(String nome) {
        this.nome = nome;
        this.golSegnati = 0;
        this.assistForniti = 0;
        this.falliCommessi = 0;
        this.minutiPossessoPalla = 0;
        this.occasioniGolFallite = 0;
        this.fitness = calcolaFitness();
    }
    
    public void addGolSegnati(int qta){
        this.golSegnati += qta;
        this.fitness = calcolaFitness();
    }

    public void addAssistForniti(int qta){
        this.assistForniti += qta;
        this.fitness = calcolaFitness();
    }

    public void addFalliCommessi(int qta){
        this.falliCommessi += qta;
        this.fitness = calcolaFitness();
    }

    public void addMinutiPossessoPalla(int qta){
        this.minutiPossessoPalla += qta;
        this.fitness = calcolaFitness();
    }

    public void addOccasioniGolFallite(int qta){
        this.occasioniGolFallite += qta;
        this.fitness = calcolaFitness();
    }

    public double calcolaFitness(){
        return this.golSegnati * 10 + this.assistForniti * 6 + this.minutiPossessoPalla * 0.1 - this.falliCommessi * 2 - this.occasioniGolFallite * 3;
    }

    public static Giocatore[] ordinaGiocatori(Giocatore[] giocatori, int inizio, int fine){
        for (int i = inizio + 1; i < fine + 1; i++) {
            for (int j = i; j > inizio; j--) {
                if (giocatori[j].fitness > giocatori[j - 1].fitness){
                    Giocatore temp = giocatori[j - 1];
                    giocatori[j - 1] = giocatori[j];
                    giocatori[j] = temp;
                }
            }
        }
        return giocatori;
    }

    @Override
    public String toString(){
        return ("Fitness: " + this.fitness);
    }

    public static void main(String[] args) {
        Giocatore a = new Giocatore("Gianpiero");
        a.addGolSegnati(3);
        Giocatore b = new Giocatore("Giancarlo");
        b.addFalliCommessi(5);
        Giocatore c = new Giocatore("Gianluca");
        c.addAssistForniti(4);
        Giocatore d = new Giocatore("Gianmarco");
        d.addMinutiPossessoPalla(149);
        Giocatore e = new Giocatore("Gianluigi");
        e.addOccasioniGolFallite(2);
        Giocatore[] giocatori = {a, b, c, d, e};

        System.out.println(Arrays.toString(ordinaGiocatori(giocatori, 0, 4)));
    }
}
