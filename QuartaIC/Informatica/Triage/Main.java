package QuartaIC.Informatica.Triage;

import QuartaIC.Informatica.AlberiEListe.Liste.SortedList;

public class Main {
    public static void main(String[] args) {
        
    SortedList<Paziente> pazienti = new SortedList<>();
    
    Paziente p1 = new Paziente("Tappetone", "Bollicione", 16, true, true);
    Paziente p2 = new Paziente("Tippetino", "Bollicino", 17, false, true);
    Paziente p3 = new Paziente("Toppetone", "Bortolone", 17, false, true);
    Paziente p4 = new Paziente("Marco", "Nigri", 17, false, false);
    Paziente p5 = new Paziente("Morena", "Bortoletti", 53, true, false);
    Paziente p6 = new Paziente("Liberale", "Bortoletti", 54, false, false);
    Paziente p7 = new Paziente("Thomas", "Guzzo", 13, false, true);
    Paziente p8 = new Paziente("Acquolina", "Bollicina", 16, false, false);
    Paziente p9 = new Paziente("Budyi", "Danylo", 18, true, true);
    Paziente p10 = new Paziente("Susan", "Boato", 17, false, false);

    pazienti.insertSorted(p1);
    pazienti.insertSorted(p2);
    pazienti.insertSorted(p3);
    pazienti.insertSorted(p4);
    pazienti.insertSorted(p5);
    pazienti.insertSorted(p6);
    pazienti.insertSorted(p7);
    pazienti.insertSorted(p8);
    pazienti.insertSorted(p9);
    pazienti.insertSorted(p10);
    
    pazienti.stampaLista();
    }
}
