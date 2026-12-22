package AdventOfCode.Anno2026.Day1;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.stream.Stream;

public class Day1Part2 {
    public static ArrayList<Integer> getNumeri(int[] input){
        ArrayList<Integer> numeri = new ArrayList<>();
        for (int i = 0; i < input.length; i++) {
            if (!numeri.contains(input[i])) {
                numeri.add(input[i]);
            }
        }
        return numeri;
    }

    public static void getRisultato(int[] input){
        ArrayList<Integer> n = getNumeri(input);
        int[] ripetizioni = new int[n.size()];
        int l = 0;
        for (Integer numero : n) {
            for (int i = 0; i < input.length; i++) {
                if (numero == input[i]) ripetizioni[l]++;
            }
            l++;
        }
        int primo = 0, secondo = 0, terzo = 0;
        for (int i = 0; i < 3; i++) {
            int posizione = getMin(ripetizioni);
            switch (i) {
                case 0:
                    primo = n.get(posizione);
                    break;
                case 1:
                    secondo = n.get(posizione);
                    break;
                case 2:
                    terzo = n.get(posizione);
                    break;
            }
            n.remove(posizione);
            ripetizioni = rimuoviMin(ripetizioni, posizione);
        }
        System.out.println(primo * secondo * terzo);
        for (int i = 0; i < 3; i++) {
            int posizione = getMin(ripetizioni);
            switch (i) {
                case 0:
                    primo = n.get(posizione);
                    break;
                case 1:
                    secondo = n.get(posizione);
                    break;
                case 2:
                    terzo = n.get(posizione);
                    break;
            }
            n.remove(posizione);
            ripetizioni = rimuoviMin(ripetizioni, posizione);
        }
    }

    public static int getMin(int[] ripetizioni){
        int posizione = 0;
        int min = 60000000;
        for (int i = 0; i < ripetizioni.length; i++) {
            if (ripetizioni[i] < min){
                min = ripetizioni[i];
                posizione = i;
            }
        }
        return posizione;
    }

    public static int[] rimuoviMin(int[] ripetizioni, int posizione){
        int[] nuovo = new int[ripetizioni.length - 1];
        ripetizioni[posizione] = 0;
        int a = 0;
        for (int i = 0; i < ripetizioni.length; i++) {
            if (ripetizioni[i] != 0) {
                nuovo[a] = ripetizioni[i];
                a++;
            }
        }
        return nuovo;
    }

    public static void main(String[] args) {
        Path path = Path.of("AdventOfCode2026/Day1input.txt");
        try (Stream<String> lines = Files.lines(path, StandardCharsets.UTF_8)) {
            int[] numeri = lines
                    .map(String::trim)
                    .filter(s -> !s.isEmpty())
                    .mapToInt(Integer::parseInt)
                    .toArray();

            getRisultato(numeri);
        } catch (IOException e) {
            System.err.println("Errore nella lettura: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Riga non valida come intero: " + e.getMessage());
        }
    }
}
