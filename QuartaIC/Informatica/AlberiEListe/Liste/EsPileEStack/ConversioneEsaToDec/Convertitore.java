package QuartaIC.Informatica.AlberiEListe.Liste.EsPileEStack.ConversioneEsaToDec;

import QuartaIC.Informatica.AlberiEListe.Liste.Stack;

public class Convertitore {
    private static final String[] VALORI = {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9", "A", "B", "C", "D", "E", "F"};
    private Stack<Integer> pila;
    public Convertitore() {
        this.pila = new Stack<>();
    }

    public Stack<Integer> getPila() {
        return pila;
    }

    public void setPila(Stack<Integer> pila) {
        this.pila = pila;
    }
    
    public int getValore(String s){
        for (int i = 0; i < VALORI.length; i++) {
            if (s.equals(VALORI[i])) return i;
        }
        return 0;
    }

    public void calcolaEFaiStack(String hex){
        for (int i = 0; i < hex.length(); i++) {
            String s = hex.substring(i, i + 1);
            this.getPila().push(getValore(s));
        }
    }

    public int converti(String hex){
        calcolaEFaiStack(hex);
        int tot = 0;
        for (int i = 0; i < hex.length(); i++) {
            tot += this.getPila().pop() * Math.pow(16, i);
        }
        return tot;
    }

    public static void main(String[] args) {
        Convertitore c = new Convertitore();
        System.out.println(c.converti("A21C"));
    }
}
