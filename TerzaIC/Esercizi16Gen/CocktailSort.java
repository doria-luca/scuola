package Esercizi16Gen;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class CocktailSort {
    public static int[] cocktailSort(int[] array){
        boolean dxSx = false;
        for (int i = 0; i < array.length; i++) {
            boolean nonScambio = true;
            if (!dxSx){
                for (int j = 0; j < array.length - i - 1; j++) {
                    if(array[j] > array[j + 1]){
                        int cambia = array[j];
                        array[j] = array[j + 1];
                        array[j + 1] = cambia;
                        nonScambio = false;
                    }
                dxSx = true;
                }
            }
            else{
                for (int j = array.length - i - 1; j > -1; j--) {
                    if(array[j + 1] < array[j]){
                        int cambia = array[j + 1];
                        array[j + 1] = array[j];
                        array[j] = cambia;
                        nonScambio = false;
                    }
                dxSx = false; 
                }
                i--;
            }
            if (nonScambio){
                break;
            }
        }
        return array;
    }

    public static void calcolaTempo(int[] array){
        long startTime = System.nanoTime();
        cocktailSort(array);
        long endTime = System.nanoTime();
        long duration = endTime - startTime;
        System.out.println("Elementi: " + array.length + " - Tempo: " + duration + " ns");
    }

    public static int[] creaArray(int n, int max, int min){
        Random genRandom = new Random();
        int[] array = new int[n];
        for (int i = 0; i < array.length; i++) {
            array[i] = genRandom.nextInt(min, max);
        }
        return array;
    }
    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);

        System.out.println("Dimmi quanti numeri deve contenere l'array");
        int n = kbd.nextInt();
        System.out.println("Dimmi il numero massimo");
        int max = kbd.nextInt();
        System.out.println("Dimmi il numero minimo");
        int min = kbd.nextInt();

        kbd.close();

        int[] array = creaArray(n, max, min);
        System.out.println(Arrays.toString(array));
        calcolaTempo(array);
        System.out.println(Arrays.toString(array));
    }
}