package QuartaIC.Informatica.Liste.EsListe.TreniMerce;

import QuartaIC.Informatica.Liste.DoubleLinkedList;

public class Parcheggio {
    DoubleLinkedList<Vagone> parcheggio;
    public Parcheggio() {
        this.parcheggio = new DoubleLinkedList<>();
    }
    
    public void aggiugiVagone(Vagone v){
        parcheggio.add(v);
    }

    public void rimuoviVagone(int index){
        parcheggio.remove(index);
    }

    public DoubleLinkedList<Vagone> getLista(){
        return parcheggio;
    }
}