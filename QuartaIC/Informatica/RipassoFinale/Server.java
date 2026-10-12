package QuartaIC.Informatica.RipassoFinale;

public class Server extends Computer {
    public Server(int consumo) {
        super(consumo);
    }
    
    @Override 
    public void accendi(){
        super.accendi();
        System.out.println("Server Avviato");
    }
}
