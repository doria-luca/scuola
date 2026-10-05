package QuartaIC.TPSIT.ThreadSemaforo;

public class Auto extends Thread {
    private int nAuto = 1;

    private boolean passa;
    private GestioneSemaforo semaforo;
    public Auto(GestioneSemaforo semaforo) {
        this.semaforo = semaforo;

    }

    public boolean getPassa() {
        return passa;
    }

    public void passa(){
        passa = true;
        System.out.println("L'auto " + nAuto++ + " passata");
    }

    public GestioneSemaforo getSemaforo() {
        return semaforo;
    }
    
    @Override
    public void run(){
        while (semaforo.getSemaforo().isRosso()) { 
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        passa();
    }
}