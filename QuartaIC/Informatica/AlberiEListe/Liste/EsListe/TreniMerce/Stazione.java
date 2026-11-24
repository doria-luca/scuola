package QuartaIC.Informatica.AlberiEListe.Liste.EsListe.TreniMerce;

public class Stazione {
    private Parcheggio parcheggio;
    private Convoglio[] convogli;
    public Stazione(Parcheggio parcheggio, Convoglio[] convogli) {
        this.parcheggio = parcheggio;
        this.convogli = new Convoglio[4];
    }

    public Parcheggio getParcheggio() {
        return parcheggio;
    }

    public Convoglio[] getConvogli() {
        return convogli;
    }

    public void setParcheggio(Parcheggio parcheggio) {
        this.parcheggio = parcheggio;
    }

    public void setConvogli(Convoglio[] convogli) {
        this.convogli = convogli;
    }

    public void spostaTraConvogli(Vagone v, int primoConv, int secondoConv){
        if (primoConv < 0 || primoConv > 4 || secondoConv < 0 || secondoConv > 4) throw new IndexOutOfBoundsException();
        if (primoConv == secondoConv) return;
        if (!convogli[primoConv].getLista().contains(v)) return;
        convogli[primoConv].getLista().remove(v);
        convogli[secondoConv].aggiugiVagone(v);
    }

    public void spostaDaParcheggioAConvoglio(Vagone v, int conv){
        if (conv < 0 || conv > 4) throw new IndexOutOfBoundsException();
        if (!parcheggio.getLista().contains(v)) return;
        parcheggio.getLista().remove(v);
        convogli[conv].aggiugiVagone(v);
    }

    public void spostaDaConvoglioAParcheggio(Vagone v, int conv){
        if (conv < 0 || conv > 4) throw new IndexOutOfBoundsException();
        if (!convogli[conv].getLista().contains(v)) return;
        convogli[conv].getLista().remove(v);
        parcheggio.aggiugiVagone(v);
    }
}