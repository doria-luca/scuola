package QuartaIC.Informatica.Triage;

import java.util.Random;

public class Paziente implements Comparable<Paziente>{
    private String nome;
    private String cognome;
    private int eta;
    private boolean gravidanza;
    private boolean handicap;
    private Codice codice;
    public Paziente(String nome, String cognome, int eta, boolean gravidanza, boolean handicap) {
        this.nome = nome;
        this.cognome = cognome;
        this.eta = eta;
        this.gravidanza = gravidanza;
        this.handicap = handicap;
        setCodice();
    }

    public String getNome() {
        return nome;
    }

    public String getCognome() {
        return cognome;
    }

    public int getEta() {
        return eta;
    }

    public boolean isGravidanza() {
        return gravidanza;
    }

    public boolean isHandicap() {
        return handicap;
    }

    public Codice getCodice() {
        return codice;
    }

    public void setCodice(){
        if ((this.eta < 14 || this.eta > 80) || this.gravidanza || this.handicap) {
            this.codice = Codice.AZZURRO;
        }
        else {
            Random rdm = new Random();
            int n = rdm.nextInt(0,4);
            switch (n) {
                case 0 -> this.codice = Codice.BIANCO;
                case 1 -> this.codice = Codice.VERDE;
                case 2 -> this.codice = Codice.GIALLO;
                default -> this.codice = Codice.ROSSO;
            }
        }
    }

    @Override
    public int compareTo(Paziente p) {
        if (this.codice.getGravita() < p.codice.getGravita()) return 1;
        else if (this.codice.getGravita() == p.codice.getGravita()) return 0;
        return -1;
    }

    @Override
    public String toString() {
        return "Paziente [nome:" + nome + ", cognome:" + cognome + ", eta:" + eta + ", gravidanza:" + gravidanza
                + ", handicap:" + handicap + ", codice:" + codice + "]";
    }
}