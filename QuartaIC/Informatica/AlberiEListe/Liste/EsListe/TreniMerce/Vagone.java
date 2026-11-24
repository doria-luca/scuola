package QuartaIC.Informatica.AlberiEListe.Liste.EsListe.TreniMerce;

public abstract class Vagone {
    private String nVagone;
    public Vagone(String nVagone) {
        this.nVagone = nVagone;
    }
    
    public String getnVagone() {
        return nVagone;
    }

    public void setnVagone(String nVagone) {
        this.nVagone = nVagone;
    }

    @Override
    public String toString() {
        return "Vagone [Numero Vagone: " + nVagone + "]";
    }
}
