package QuartaIC.TPSIT.Thread;

public class Main {
    public static void main(String[] args) {
        Contatore contatore = new Contatore(0);
        PrimoThread thread1 = new PrimoThread("T1", contatore);
        PrimoThread thread2 = new PrimoThread("T2", contatore);
        thread1.start();
        thread2.start();
    }
}