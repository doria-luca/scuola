package QuartaIC.Informatica.Triage;

public enum Codice {
    ROSSO (5),
    GIALLO (4),
    AZZURRO (3),
    VERDE (2),
    BIANCO (1);

    private int gravita;
    private Codice(int gravita) {
        this.gravita = gravita;
    }

    public int getGravita(){
        return this.gravita;
    }
}
