package QuartaIC.Informatica.ElencoMultiservizio;

public class GestoreDellElencoMultiservizio {
    private Coda<? extends MeccanismoDiElaborazionePrioritaria>[] code;
    public GestoreDellElencoMultiservizio(int capacita) {
        this.code = (Coda<? extends MeccanismoDiElaborazionePrioritaria>[]) new Coda<?>[capacita];
    }

    public void aggiungiCoda(Coda<? extends MeccanismoDiElaborazionePrioritaria> coda){
        int spazio = 0;
        for (; spazio < code.length; spazio++) {
            if (code[spazio] == null) break;
        }
        if (spazio == code.length) return;
        code[spazio] = coda;
    }

    public Coda<? extends MeccanismoDiElaborazionePrioritaria> trovaCodaDaID(int ID) {
        for (Coda<? extends MeccanismoDiElaborazionePrioritaria> coda : code) {
            if (coda == null) break;
            if (coda.getID() == ID) return coda;
        }
        throw new IllegalArgumentException("Coda con ID: " + ID + " non trovata.");
    }

    public <T extends MeccanismoDiElaborazionePrioritaria> boolean inserisciRichiesta(int ID, T richiesta, int posizione) {
        Coda<? super T> destinazione = (Coda<? super T>) trovaCodaDaID(ID);
        return destinazione.aggiungiElemento(richiesta, posizione);
    }

    public void evadiRichiesta(int ID, int posizione) {
        Coda<? extends MeccanismoDiElaborazionePrioritaria> elenco = trovaCodaDaID(ID);
        elenco.rimuoviElemento(posizione);
    }

    public void prossimaInLavorazione(int ID) {
        Coda<? extends MeccanismoDiElaborazionePrioritaria> elenco = trovaCodaDaID(ID);
        elenco.primoElemento();
    }

    public int cercaRichiesta(int ID, MeccanismoDiElaborazionePrioritaria richiesta) {
        return trovaCodaDaID(ID).cercaElemento(richiesta);
    }
    
}
