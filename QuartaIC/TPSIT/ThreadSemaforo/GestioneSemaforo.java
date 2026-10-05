package QuartaIC.TPSIT.ThreadSemaforo;

public class GestioneSemaforo extends Thread {
    private Semaforo semaforo;
    public GestioneSemaforo(Semaforo semaforo) {
        this.semaforo = semaforo;
    }

    public Semaforo getSemaforo() {
        return semaforo;
    }

    @Override
    public void run() {
        while(true){
            semaforo.cambiaColore();
            System.out.println((semaforo.isRosso()) ? "Semaforo Rosso" : "Semaforo Verde");
            try {
                Thread.sleep(2500);
            } catch (InterruptedException e) {    
                e.printStackTrace();
            }
        }
    }
}