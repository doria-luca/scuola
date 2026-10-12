package QuartaIC.Informatica.RipassoFinale;

public class Dispositivo {
    private int consumo;
    public Dispositivo(int consumo) {
        this.consumo = consumo;
    }

    public int getConsumo() {
        return consumo;
    }

    public void accendi(){
        System.out.println("Dispositivo Acceso");
    }
}
