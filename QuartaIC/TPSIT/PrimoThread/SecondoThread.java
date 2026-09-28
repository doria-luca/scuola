package QuartaIC.TPSIT.PrimoThread;

public class SecondoThread extends Thread{
    @Override 
    public void run() {
        for (char c = 'A'; c < 'Z'; c++) {
            System.out.println(getName() + " " + c);
        }
    }
}