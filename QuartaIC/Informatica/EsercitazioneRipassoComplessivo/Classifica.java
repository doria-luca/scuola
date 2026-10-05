package QuartaIC.Informatica.EsercitazioneRipassoComplessivo;

public class Classifica<T extends Classificabile> {

    public Classificabile[] top = new Classificabile[5];

    public boolean inserisciNuovoElemento(Classifica<T> c, T elemento, int posizione){
        if (posizione < 0 || posizione > 4) return false;
        if (c.top[posizione] == null){
            c.top[posizione] = elemento;
            return false;
        }
        if (posizione != 4){
            for (int i = c.top.length - 1; posizione < i; i--) {
                c.top[i] = c.top[i - 1];
            }
        }  
        c.top[posizione] = elemento;
        return true;
    }

    public void rimuoviElemento(Classifica<T> c, T elemento, int posizione){
        if (posizione < 0 || posizione > 4)return;
        for (int i = posizione; i < top.length - 2; i++) {
            c.top[i + 1] = c.top[i];
        }
        c.top[posizione] = null;
    }

    public void primoElemento(Classifica<T> c){
        if (c.top[0] != null) System.out.println(c.top[0]);
    }

    public int cercaElemento(Classifica<T> c, T elemento, int posizione){
        
        return -1;
    }

}
