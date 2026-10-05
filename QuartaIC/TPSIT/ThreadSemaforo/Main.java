package QuartaIC.TPSIT.ThreadSemaforo;

public class Main {
    public static void main(String[] args) {
        int nAuto = 1;
        GestioneSemaforo gs = new GestioneSemaforo(new Semaforo());
        gs.start();
        while (true) { 
            try {
                Thread.sleep((int)(Math.random() * 10000));
            } catch (InterruptedException e) {    
                e.printStackTrace();
            }
            System.out.println("Auto " + nAuto++ + " al semaforo");
            Auto a = new Auto(gs);
            a.start();
        }
    }
}
