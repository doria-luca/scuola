package QuartaIC.Informatica.OrdinaNomi;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

import QuartaIC.Informatica.AlberiEListe.Liste.*;

public class Ordinatore {
    private File file;
    public Ordinatore(String file) {
        this.file = new File(file);
    }
    
    public List<String> leggiFile(){
        SortedList<String> nomi = new SortedList<>();
        Scanner s = null;;
        try {
            s = new Scanner(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        while (s.hasNext()){
            nomi.insertSorted(s.nextLine());
        }
        s.close();
        return nomi;
    }

    public void scriviFile(){
        try (PrintWriter w = new PrintWriter(new FileWriter("QuartaIC/Informatica/OrdinaNomi/NomiOrdinati.txt"))){
            List<String> nomiOrdinati = leggiFile();
            nomiOrdinati.forEach(nome -> w.write(nome + "\n"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String f = "QuartaIC/Informatica/OrdinaNomi/Nomi.txt";
        Ordinatore o = new Ordinatore(f);
        o.leggiFile().stampaLista();
        o.scriviFile();
    }
}
