package QuartaIC.TPSIT.PrimoThread;

public class Main {
    public static void main(String[] args) {
        PrimoThread t1 = new PrimoThread();
        SecondoThread t2 = new SecondoThread();
        t1.start();
        t2.start();

        for (char c = 'a'; c < 'z'; c++) {
            System.out.println(c);
        }
    }
}