package QuartaIC.TPSIT.Thread;

public class Main {
    public static void main(String[] args) {
        Contatore contatore = new Contatore(0);
        PrimoThread thread1 = new PrimoThread(contatore);
        PrimoThread thread2 = new PrimoThread(contatore);
        thread1.start();
        thread2.start();
    }
}