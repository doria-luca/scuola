package QuartaIC.Informatica.AlberiEListe.Liste.EsListe.TreniMerce;

public class Locomotiva extends Vagone{
    public Locomotiva(String nVagone) {
        super(nVagone);
    }

    @Override
    public String toString() {
        return "Locomotiva [Numero Vagone: " + getnVagone() + "]";
    }
}