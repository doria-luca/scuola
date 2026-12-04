package TerzaIC.Automa;

import java.util.Scanner;

public class Automa2D {
    Scanner kbd = new Scanner(System.in);
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_RED = "\u001B[31m";


    public int[][] mappa;
    public Automa2D(int altezza, int larghezza) {
        this.mappa = new int[larghezza][altezza];
    }

    public void faiVive(){
        System.out.println("Quante celle vuoi far vivere?");
        // int quante = kbd.nextInt();
        // for (int i = 0; i < quante; i++) {
        //     System.out.println("Dimmi la cordinata x (0 - " + (mappa[0].length - 1) + ")");
        //     int x = kbd.nextInt();
        //     System.out.println("Dimmi la cordinata y (0 - " + (mappa.length - 1) + ")");
        //     int y = kbd.nextInt();
        //     System.out.println("La cella in posizione (" + x + ", " + y + ") è viva");
        //     mappa[y][x] = 1;
        // }
        mappa[3][3] = 1;
        mappa[3][4] = 1;
        mappa[3][5] = 1;
    }

    public int contaVicini(int x, int y) {
        int viciniVivi = 0;
        for (int i = x - 1; i < x + 2; i++) {
            for (int j = y - 1; j < y + 2; j++) {
                if (i == x && j == y) {
                    continue;
                }
                if (i == -1 || j == -1 || i == mappa[0].length || j == mappa.length) {
                    continue;
                }
                if (mappa[i][j] == 1){
                    viciniVivi++;
                }
            }
        }
        return viciniVivi;
    }

    public void nextStato() {
        int[][] nextStato = new int[mappa.length][mappa[0].length];
        for (int i = 0; i < mappa.length; i++) {
            for (int j = 0; j < mappa[i].length; j++) {
                int viciniVivi = 0;

                // Angolo in alto a sinistra
                if (i == 0 && j == 0){
                    if (mappa[i][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                        if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                }

                // Perimetro sinistro
                else if (i > 0 && i < mappa.length - 1 && j == 0){
                    if (mappa[i - 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                        if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                        if (viciniVivi > 3){
                            nextStato[i][j] = 0;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                }

                // Angolo in basso a sinistra
                else if (i == mappa.length - 1 && j == 0){
                    if (mappa[i - 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                        if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                } 

                // Angolo in alto a destra
                else if (i == 0 && j == mappa[0].length - 1){
                    if (mappa[i][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                        if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                } 

                // Perimetro destro
                else if (i > 0 && i < mappa.length - 1 && j == mappa[0].length - 1){
                    if (mappa[i - 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                        if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                        if (viciniVivi > 3){
                            nextStato[i][j] = 0;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                }

                // Angolo in basso a destra
                else if (i == mappa.length - 1 && j == mappa[0].length - 1){
                    if (mappa[i - 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                        if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                }

                // Permimetro alto
                else if (i == 0 && j > 0 && j < mappa[0].length - 1){
                    if (mappa[i][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                        if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                        if (viciniVivi > 3){
                            nextStato[i][j] = 0;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                }

                // Permimetro basso
                else if (i == mappa.length - 1 && j > 0 && j < mappa[0].length - 1){
                    if (mappa[i][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                         if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                        if (viciniVivi > 3){
                            nextStato[i][j] = 0;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                }

                // Centro
                else {
                    if (mappa[i - 1][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i - 1][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j - 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i + 1][j + 1] == 1){
                        viciniVivi++;
                    }
                    if (mappa[i][j] == 1){
                        if (viciniVivi < 2){
                            nextStato[i][j] = 0;
                        }
                        if (viciniVivi == 2 || viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                        if (viciniVivi > 3){
                            nextStato[i][j] = 0;
                        }
                    }
                    else {
                        if (viciniVivi == 3){
                            nextStato[i][j] = 1;
                        }
                    }
                }
            }
        }
        mappa = nextStato;
    }

    public void stampaMappa() {
        for (int i = 0; i < mappa.length; i++) {
            for (int c : mappa[i]) {
            System.out.print(c == 1 ? ANSI_GREEN + "█" + ANSI_RESET : ANSI_RED + "█" + ANSI_RESET);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Automa2D automa = new Automa2D(20, 20);
        automa.faiVive();
        automa.stampaMappa();
        System.out.println("--------------------");
        for (int i = 0; i < 30; i++) {
            automa.nextStato();
            automa.stampaMappa();
            System.out.println("--------------------");
        }
    }
}
