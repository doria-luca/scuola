package QuartaIC.Informatica.ElencoMultiservizio;

public class Coda <T extends MeccanismoDiElaborazionePrioritaria> {
    private MeccanismoDiElaborazionePrioritaria[] coda = new MeccanismoDiElaborazionePrioritaria[5];
    private int ID;
    private Class<T> tipo;

    public Coda(int iD, Class<T> tipo) {
        ID = iD;
        this.tipo = tipo;
    }

    public int getID() {
        return ID;
    }

    public Class<T> getTipo() {
        return tipo;
    }
    
     public boolean aggiungiElemento(T elemento, int posizione) {
        if (posizione < 1 || posizione > coda.length) return false;

        boolean codaGenerica = tipo.equals(MeccanismoDiElaborazionePrioritaria.class);
        boolean richiestaGenerica = elemento.getClass().equals(MeccanismoDiElaborazionePrioritaria.class);

        if (!codaGenerica && !richiestaGenerica && !tipo.isInstance(elemento)) return false;
        
        int numeroElementi = 0;
        for (MeccanismoDiElaborazionePrioritaria elementoCoda : coda) {
            if (elementoCoda != null) numeroElementi++;
        }

        int indiceEffettivo = Math.min(posizione - 1, numeroElementi);
        boolean rimosso = coda[coda.length - 1] != null;

        for (int i = coda.length - 1; i > indiceEffettivo; i--) {
            coda[i] = coda[i - 1];
        }

        coda[indiceEffettivo] = elemento;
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
