package QuartaIC.Informatica.RipassoFinale;

public class Computer extends Dispositivo {
    public Computer(int consumo) {
        super(consumo);
    }
    
    @Override 
    public void accendi(){
        System.out.println("Computer Avviato");
    }
}
