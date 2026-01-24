package Zukkaoh;

public class Partita {
    private Giocatore giocatore1;
    private Giocatore giocatore2;
    private int turno;
    private boolean primoTurno;
    public Partita(String nome1, String nome2) {
        this.giocatore1 = new Giocatore(nome1);
        this.giocatore2 = new Giocatore(nome2);
        this.turno = 0;
        this.primoTurno = true;
    }
    
    public void turno(){
        if (turno % 2 == 0){
            giocatore1.mano = Utility.insertionSortVita(giocatore1.mano);
            System.out.println("Turno di " + giocatore1.nome);
            giocatore1.evocaCarta();
            if (primoTurno) {
                primoTurno = false;
            } 
            else {
                giocatore1.battaglia(giocatore2, true);
            }
            giocatore1.pescaCarta();
        } 
        else {
            giocatore2.mano = Utility.selectionSortVita(giocatore2.mano);
            System.out.println("Turno di " + giocatore2.nome);
            giocatore2.evocaCarta();
            giocatore2.battaglia(giocatore1, false);
            giocatore2.pescaCarta();
        }
    }

    public boolean isFinita(){
        return giocatore1.isSconfitto() || giocatore2.isSconfitto();
    }

    public Giocatore getVincitore(){
        if (giocatore1.isSconfitto()){
            return giocatore2;
        } 
        else if (giocatore2.isSconfitto()){
            return giocatore1;
        }
        return null;
    }

    public void gioca(){
        System.out.println("Inizio della partita tra " + giocatore1.nome + " e " + giocatore2.nome + "!");
        while (!isFinita()){
            turno();
            turno++;
            System.out.println("-----------------------------------");
        }
        System.out.println("Partita terminata! Il vincitore è " + getVincitore().nome + "!");
    }
}
