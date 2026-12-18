package AdventOfCode2026.Day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2Part2 {
    private static final String CICLO = "roygbv";
    public static void calcolaMaxPassi(String input){
        int distanzaTotale = 0;
        for (int i = 0; i < CICLO.length(); i++) {
            int quante = 0;
            for (int j = 0; j < input.length(); j++) {
                if (CICLO.charAt(i) == input.charAt(j)){
                    quante++;
                }
            }
            if (i != 0) distanzaTotale += 5 + (quante - 1) * 6;
            else distanzaTotale += quante * 6;
        }
        System.out.println(distanzaTotale);
    }

    public static void main(String[] args) throws IOException {
       calcolaMaxPassi(Files.readString(Path.of("AdventOfCode2026/Day2/Day2input.txt")));
    }
}
