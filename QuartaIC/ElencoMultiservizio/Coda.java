package QuartaIC.ElencoMultiservizio;

public class Coda <T extends MeccanismoDiElaborazionePrioritaria> {
    @SuppressWarnings("unchecked")
    T[] coda = (T[]) new Object [5];

    public boolean inserisciRichiesta(T richiesta, int posizione){
        if (posizione < 0 || posizione > 4) return false;
        boolean rimosso = coda[coda.length - 1] != null;
        for (int i = coda.length - 1; posizione < i; i--) {
            coda[i] = coda[i - 1];
        } 
        coda[posizione] = richiesta;
        return rimosso;
    }

    public void evadiRichiesta(int posizione){
        if (posizione < 0 || posizione > 4) return;
        for (int i = posizione; i < coda.length - 1; i++) {
            coda[i] = coda[i + 1];
        } 
        coda[coda.length - 1] = null;
    }

    public void prossimaInLavorazione(){
        if (coda[1] != null) System.out.println(coda[1].toString());
    }

    public int cercaRichiesta(T richiesta, int posizione){
        if (posizione >= coda.length) return -1;
        if (coda[posizione] != null && coda[posizione].equals(richiesta)) return posizione + 1;
        return cercaRichiesta(richiesta, posizione + 1);
    }
}
