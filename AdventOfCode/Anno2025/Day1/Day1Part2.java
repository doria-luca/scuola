package AdventOfCode.Anno2025.Day1;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Day1Part2 {
    public static int risultato = 0;

    public static int calcoloMossa(int attuale, String mossa){
        char direzione = mossa.charAt(0);
        int movimento = Integer.valueOf(mossa.substring(1));
        while (movimento >= 100) {
            movimento -= 100;
            risultato++;
        }
        if (direzione == 'L') {
            if (attuale - movimento < 0) {
                if (attuale != 0) risultato++;
                attuale = attuale - movimento + 100;
            }
            else attuale -= movimento;
        }
        else {
            if (attuale + movimento > 100) {
                attuale = attuale + movimento - 100;
                risultato++;
            }
            else attuale += movimento;
            if (attuale == 100) attuale = 0;
        }
        if (attuale == 0) risultato++;
        return attuale;
    }

    public static void faiMosse(ArrayList<String> list){
        int attuale = 50;
        for (int i = 0; i < list.size(); i++) {
            attuale = calcoloMossa(attuale, list.get(i));
        }
        System.out.println(risultato);
    }

    public static ArrayList<String> leggiFile(String path) throws FileNotFoundException {
        Scanner s = new Scanner(new File(path));
        ArrayList<String> lista = new ArrayList<>();
        while (s.hasNextLine()) {
            String riga = s.nextLine().trim();
            if (!riga.isEmpty()) {
                lista.add(riga);
            }
        }
        s.close();
        return lista;
    }

    public static void main(String[] args) throws FileNotFoundException {
        faiMosse(leggiFile("AdventOfCode/Anno2025/Day1/Day1input.txt"));
    }
}
