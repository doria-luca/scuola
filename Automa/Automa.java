package Automa;

public class Automa {
    private int[] striscia;
    private int regola;
    public Automa(int larghezza, int regola) {
        this.striscia = new int[larghezza];
        this.regola = regola;
        striscia[larghezza / 2] = 1;
    }
    
    public int[] calcolaStato(int sinistra, int centro, int destra) {
        int[] stati = new int[8];
        String regolaBin = Integer.toBinaryString(regola);
        


    }
    
    public void nextStato() {
        int[] nuovoStato = new int[striscia.length];
    // TODO Completa qui:
    // per ogni cella, prendi i vicini e calcola il nuovo stato usando "calcolaStato"
        striscia = nuovoStato;
    }
}