package TerzaIC.Automa;

public class Automa1D {
    private int[] striscia;
    private int regola;
    public Automa1D(int larghezza, int regola) {
        this.striscia = new int[larghezza];
        this.regola = regola;
        striscia[larghezza / 2] = 1;
    }
    
    public int[] calcolaValori() {
        int[] valori = new int[8];
        String bin = "";
        while (regola != 0){
            if (regola % 2 == 0){
                bin += "0";
            }
            else{
                bin += "1";
            }
            regola /= 2;
        }
        bin += "0";
        while (bin.length() < 8){
            bin += "0";
        }
        for (int i = valori.length - 1; i >= 0; i--) {
            valori[i] = bin.charAt(i) - 48;
        }
        return valori;
    }

    public int calcolaNewStato(int[] valori, double sx, double cc, double dx){
        int somma = (int) ((sx * (2 * 2)) + cc * 2 + dx);
        return valori[somma];
    }
    
    public void nextStato(int[] valori) {
        int[] nextStato = new int[striscia.length];
        for (int i = 0; i < striscia.length; i++) {
            if (i == 0){
                double sx = 0;
                double cc = striscia[i]; 
                double dx = striscia[i + 1]; 
                nextStato[i] = calcolaNewStato(valori, sx, cc, dx);
            }
            else if (i == striscia.length - 1){
                double sx = striscia[i - 1];
                double cc = striscia[i]; 
                double dx = 0; 
                nextStato[i] = calcolaNewStato(valori, sx, cc, dx);
            }
            else{
                double sx = striscia[i - 1];
                double cc = striscia[i]; 
                double dx = striscia[i + 1]; 
                nextStato[i] = calcolaNewStato(valori, sx, cc, dx);
            }
        }
        striscia = nextStato;
    }

    public void stampa() {
        for (int c : striscia) {
            System.out.print(c == 1 ? "█" : " ");
        }
        System.out.println();
    }
    
        public static void main(String[] args) {
            Automa1D ac = new Automa1D(100, 30);
            int[] valori = ac.calcolaValori();
            for (int i = 0; i < 30; i++) {
                ac.stampa();
                ac.nextStato(valori);
            }
        }
}