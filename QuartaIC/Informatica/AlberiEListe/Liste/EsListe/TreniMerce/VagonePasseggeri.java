package QuartaIC.Informatica.AlberiEListe.Liste.EsListe.TreniMerce;

public class VagonePasseggeri extends Vagone{
    private int nPasseggeri;
    public VagonePasseggeri(String nVagone, int nPasseggeri) {
        super(nVagone);
        this.nPasseggeri = nPasseggeri;
    }

    public int getnPasseggeri() {
        return nPasseggeri;
    }

    public void setnPasseggeri(int nPasseggeri) {
        this.nPasseggeri = nPasseggeri;
    }

    @Override
    public String toString() {
        return "VagonePasseggeri [Numero Vagone: " + getnVagone() + ", Numero Passeggeri: " + nPasseggeri + "]";
    }
}