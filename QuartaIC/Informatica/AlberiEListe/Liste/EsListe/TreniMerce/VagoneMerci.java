package QuartaIC.Informatica.AlberiEListe.Liste.EsListe.TreniMerce;

public class VagoneMerci extends Vagone{
    private int nMerciPresenti;
    public VagoneMerci(String nVagone, int nMerciPresenti) {
        this.nMerciPresenti = nMerciPresenti;
        super(nVagone);
    }

    public int getnMerciPresenti() {
        return nMerciPresenti;
    }

    public void setnMerciPresenti(int nMerciPresenti) {
        this.nMerciPresenti = nMerciPresenti;
    }

    @Override
    public String toString() {
        return "VagoneMerci [Numero Vagone: " + getnVagone() + ", Numero Merci: " + nMerciPresenti + "]";
    }
}
