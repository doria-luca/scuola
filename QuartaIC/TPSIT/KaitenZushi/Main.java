package QuartaIC.TPSIT.KaitenZushi;

public class Main {
    public static void main(String[] args) {
        Ristorante ristorante = new Ristorante();
        
        int numCuochi = 5;
        int numClienti = 20;

        Cuoco[] cuochi = new Cuoco[numCuochi];
        Thread[] threadCuochi = new Thread[numCuochi];
        for (int i = 0; i < numCuochi; i++) {
            cuochi[i] = new Cuoco("Cuoco " + (i + 1), ristorante);
            threadCuochi[i] = new Thread(cuochi[i]);
            threadCuochi[i].start();
        }
        
        ristorante.setCuochi(cuochi);

        Cliente[] clienti = new Cliente[numClienti];
        Thread[] threadClienti = new Thread[numClienti];
        for (int i = 0; i < numClienti; i++) {
            clienti[i] = new Cliente("Cliente " + (i + 1), ristorante);
            threadClienti[i] = new Thread(clienti[i]);
            threadClienti[i].start();
        }

        try {
            Thread.sleep(10000);
        } catch (InterruptedException e) {}

        System.out.println("Piatti venduti: " + ristorante.getPiattiVenduti().get());
        System.out.println("Clienti serviti: " + ristorante.getClientiDelGiorno().get());
        System.out.println("Ricavi del giorno: " + ristorante.getRicaviDelGiorno().get());
    }
}
