package QuartaIC.Informatica.AlberiEListe.Liste.EsListe.TreniMerce;

import QuartaIC.Informatica.AlberiEListe.Liste.DoubleLinkedList;

public class Convoglio {
    private DoubleLinkedList<Vagone> convoglio;
    public Convoglio(Locomotiva testa, Locomotiva coda) {
        this.convoglio = new DoubleLinkedList<>();
        this.convoglio.add(testa);
        this.convoglio.add(coda);
    }
    
    public void aggiugiVagone(Vagone v){
        convoglio.insert(v, 1);
    }

    public void rimuoviVagone(int index){
        convoglio.remove(index);
    }

    public void stampaConvoglio(){
        convoglio.print();
    }

    public void contaMerciEPasseggeri(){
        int countMerci = 0;
        int countPasseggeri = 0;
        for (Vagone vagone : convoglio) {
            if (vagone instanceof VagoneMerci) {
                VagoneMerci v = (VagoneMerci) vagone;
                countMerci += v.getnMerciPresenti();
            }
            else if (vagone instanceof VagonePasseggeri) {
                VagonePasseggeri v = (VagonePasseggeri) vagone;
                countMerci += v.getnPasseggeri();
            }
        }
        System.out.println("Numero merci presenti: " + countMerci + ", Numero passeggeri presenti: " + countPasseggeri);
    }

    public DoubleLinkedList<Vagone> getLista() {
        return convoglio;
    }
}
