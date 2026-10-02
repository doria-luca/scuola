package QuartaIC.RipassoFinale;

public class Main {
    public static void main(String[] args) {
        Cella<Dispositivo> c1 = new Cella<Dispositivo>(null);
        c1.inserisciElemento(new Computer(500));
        Dispositivo dispositivo = c1.estraiElemento();
        dispositivo.accendi();

        Computer computer1 = new Computer(250);
        Cella<Computer> c2 = new Cella<Computer>(computer1);
        Server server1 = new Server(1000);
        Cella<Server> c3 = new Cella<Server>(server1);
        Cella<Dispositivo> c4 = new Cella<Dispositivo>(null);
        CalcolatoreDispositivi.trasferisci(c3, c4);

        Server server2 = new Server(250);
        FiltroConsumoEccessivo filtro1 = new FiltroConsumoEccessivo(200) {
        StampaComputer stampa1 = new StampaComputer();
        
        
        
        };
    }
}
