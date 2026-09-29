package QuartaIC.EsercitazioneRipassoComplessivo;

public class Classifica<T extends Classificabile> {

    public Classificabile[] top = new Classificabile[5];

    public boolean inserisciNuovoElemento(T elemento, int posizione){
        if (posizione < 0 || posizione > 4) return false;
        boolean rimosso = top[top.length - 1] != null;
        for (int i = top.length - 1; posizione < i; i--) {
            top[i] = top[i - 1];
        } 
        top[posizione] = elemento;
        return rimosso;
    }

    public void rimuoviElemento(T elemento, int posizione){
        if (posizione < 0 || posizione > 4)return;
        for (int i = posizione; i < top.length - 1; i++) {
            top[i] = top[i + 1];
        }
        top[top.length - 1] = null;
    }

    public void primoElemento(Classifica<T> c){
        if (c.top[0] != null) System.out.println(c.top[0]);
    }

    public int cercaElemento(Classifica<T> c, T elemento, int posizione){
        
        return -1;
    }
}
