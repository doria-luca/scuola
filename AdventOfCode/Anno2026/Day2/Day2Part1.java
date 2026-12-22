package AdventOfCode.Anno2026.Day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2Part1 {
    private static final String CICLO = "roygbv";
    public static void calcolaPassi(String input){
        int posizione = 0;
        long distanzaTotale = 0;
        for (int i = 0; i < input.length(); i++) {
            int destinazione = CICLO.indexOf(input.charAt(i));
            int passo = (destinazione - posizione + 6) % 6;
            if (passo == 0) distanzaTotale += 6;
            else distanzaTotale += passo;
            posizione = destinazione;
        }
        System.out.println(distanzaTotale);
    }

    public static void main(String[] args) throws IOException {
        calcolaPassi(Files.readString(Path.of("AdventOfCode2026/Day2/Day2input.txt")));
    }
}
