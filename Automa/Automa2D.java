package Automa;

import java.util.Scanner;

public class Automa2D {
    Scanner kbd = new Scanner(System.in);

    int[][] mappa;
    public Automa2D(int altezza, int larghezza) {
        this.mappa = new int[larghezza][altezza];
    }

    public void faiVive(){
        System.out.println("Quante celle vuoi far vivere?");
        int quante = kbd.nextInt();
        for (int i = 0; i < mappa.length; i++) {
            System.out.println("Dimmi la cordinata x (0 - " + mappa[0].length + ")");
            int x = kbd.nextInt();
            System.out.println("Dimmi la cordinata y (0 - " + mappa.length + ")");
            int y = kbd.nextInt();
            mappa[y][x] = 1;
        }
    }

    public static void main(String[] args) {
        
    }
}
