package QuartaIC.TPSIT.AltroThread;

public class Main {
    public static void main(String[] args) {
        Kuchengeterwanzvimbo b = new Kuchengeterwanzvimbo("Finale Europa League", 5);
        String[] nomi = {"Tappete", "Toppete", "Enrico Papi", "Papi Enrico", "Maicol", "Gecson", "Acquolina Bollicina", "Bollicina Acquolina", "4 aura", "Tippete"};
        Persona[] persone = new Persona[10];
        Thread[] tred = new Thread[10];

        for (int i = 0; i < tred.length; i++) {
            persone[i] = new Persona(nomi[i], b);
            tred[i] = new Thread(persone[i]);
        }

        for (int i = 0; i < tred.length; i++) {
            tred[i].start();
        }
    }
}
