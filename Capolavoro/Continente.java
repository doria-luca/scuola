package Capolavoro;

import java.util.ArrayList;
import java.util.List;

public class Continente {
    private final String nome;
    private List<Stato> statiInEsso;
    private final int armateCheDa;
    private Colore whoHasIt;
    
    public Continente(String nome, int armateCheDa) {
        this.nome = nome;
        this.statiInEsso = new ArrayList();
        this.armateCheDa = armateCheDa;
        this.whoHasIt = checkWhoHasIt();
    }

    public Colore checkWhoHasIt(){
        Colore[] colori = {Colore.Giallo, Colore.Blu, Colore.Verde, Colore.Rosso, Colore.Viola, Colore.Nero};
        int[] contatore = new int[6];
        for (Stato stato : statiInEsso) {
            switch (stato.getWhoHasIt()) {
                case Colore.Giallo:
                    contatore[0]++;
                    break;
                case Colore.Blu:
                    contatore[1]++;
                    break;
                case Colore.Verde:
                    contatore[2]++;
                    break;
                case Colore.Rosso:
                    contatore[3]++;
                    break;
                case Colore.Viola:
                    contatore[4]++;
                break;
                case Colore.Nero:
                    contatore[5]++;
                    break;
            }
        }
        for (int i = 0; i < contatore.length; i++) {
            if (contatore[i] == 12){
                return colori[i];
            }
        }
        return null;
    }
}
