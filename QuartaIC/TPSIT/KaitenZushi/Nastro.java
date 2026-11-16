package QuartaIC.TPSIT.KaitenZushi;

import java.util.concurrent.atomic.AtomicBoolean;

public class Nastro {
    private static final String[] NOMI_PIATTI = {"Nigiri Salmone", "Hosomaki Tonno", "Uramaki Ebiten", "Gunkan Tobiko", "Sashimi Misto"};
    private static final int[] PREZZI_PIATTI = {5, 8, 3, 10, 4};

    private Piatto[] piatti;
    private static Nastro instance = null;
    private AtomicBoolean isEmpty;
    private AtomicBoolean isFull;
    private Nastro() {
        this.piatti = new Piatto[20];
        this.isEmpty = new AtomicBoolean(true);
        this.isFull = new AtomicBoolean(false);
    }

    public static Nastro getInstance(){
        if (instance == null) {
            instance = new Nastro();
        }
        return instance;
    }
    
    public synchronized void creaPiatto(){
        if (isEmpty.get()){
            for (int i = 0; i < piatti.length; i++) {
                if (piatti[i] == null){
                    int index = (int) (Math.random() * NOMI_PIATTI.length);
                    piatti[i] = new Piatto(NOMI_PIATTI[index], PREZZI_PIATTI[index]);
                    isEmpty.set(isEmpty());
                    isFull.set(isFull());
                    break;
                }
            }
        }
    }
    
    public synchronized Piatto prendiPiatto(Cliente c){
        if (isFull.get()){
            for (int i = 0; i < this.piatti.length; i++) {
                if (this.piatti[i] != null) {
                    Piatto pMangiato = piatti[i];
                    c.setPiatto(pMangiato);
                    if (!c.isHaGiaMangiato()) {
                        c.setHaGiaMangiato(true);
                    }
                    piatti[i] = null;
                    isEmpty.set(isEmpty());
                    isFull.set(isFull());
                    return pMangiato;
                }
            }
        }
        return null;
    }

    public boolean isEmpty(){
        for (Piatto p : piatti) {
            if (p == null) return true;
        }
        return false;
    }

    public boolean isFull(){
        for (Piatto p : piatti) {
            if (p != null) return true;
        }
        return false;
    }
}
