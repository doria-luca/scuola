package QuartaIC.TPSIT.ThreadSemaforo;

public class Semaforo{
    private boolean rosso;
    public Semaforo(){
        rosso = true;
    }

    public boolean isRosso() {
        return rosso;
    }

    public void cambiaColore() {
        rosso = !rosso;
    }
}
