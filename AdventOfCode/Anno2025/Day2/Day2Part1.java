package AdventOfCode.Anno2025.Day2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day2Part1 {
    public static void scorri(String s){
        int da = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == ','){
                String sub = s.substring(da, i);
            }
        }
    }


    public static void main(String[] args) throws IOException {
        scorri(Files.readString(Path.of("AdventOfCode2026/Day2/Day2input.txt")));
    }
}
