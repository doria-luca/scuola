package QuartaIC.Informatica.RipassoFinale;

public class FiltroConsumoEccessivo implements Filtro<Dispositivo>{
    private int soglia;
    public FiltroConsumoEccessivo(int soglia) {
        this.soglia = soglia;
    }
    
    public int getSoglia() {
        return soglia;
    }
    
    @Override
    public boolean accetta(Dispositivo elemento) {
        return elemento.getConsumo() > soglia;
    }
}
