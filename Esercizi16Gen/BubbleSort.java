package Esercizi16Gen;

import java.util.Random;
import java.util.Scanner;

public class BubbleSort {
    public static int[] bubbleSortOttimizzato1(int[] array){
        boolean ciclo;
        do {
            ciclo = false;
            for (int j = 0; j < array.length - 1; j++) {
                if(array[j] > array[j + 1]){
                    int cambia = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = cambia;
                    ciclo = true;
                }
            }
        } while(ciclo);
        return array;
    }

    public static int[] bubbleSortOttimizzato2(int[] array){
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array.length - i - 1; j++) {
                if(array[j] > array[j + 1]){
                    int cambia = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = cambia;
                }
           }
        }
        return array;
    }

    public static int[] bubbleSortOttimizzato3(int[] array){
        for (int i = 0; i < array.length; i++) {
            boolean nonScambio = true;
            for (int j = 0; j < array.length - i - 1; j++) {
                if(array[j] > array[j + 1]){
                    int cambia = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = cambia;
                    nonScambio = false;
                }
            }
            if (nonScambio){
                break;
            }
        }
        return array;
    }

    public static void calcolaTempo(int[] array, int quale){
        long startTime = System.nanoTime();
        if (quale == 1){
            bubbleSortOttimizzato1(array);
        }
        else if (quale == 2){
            bubbleSortOttimizzato2(array);
        }
        else if (quale == 3){
            bubbleSortOttimizzato3(array);
        }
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

        int[] array1 = creaArray(n, max, min);
        int[] array2 = creaArray(100, max, min);
        int[] array3 = creaArray(1000, max, min);
        int[] array4 = creaArray(10000, max, min);
        int[] array5 = creaArray(100000, max, min);

        System.out.println("Primo:");
        calcolaTempo(array1, 1);
        calcolaTempo(array2, 1);
        calcolaTempo(array3, 1);
        calcolaTempo(array4, 1);
        calcolaTempo(array5, 1);

        System.out.println("Secondo:");
        calcolaTempo(array1, 2);
        calcolaTempo(array2, 2);
        calcolaTempo(array3, 2);
        calcolaTempo(array4, 2);
        calcolaTempo(array5, 2);

        System.out.println("Terzo:");
        calcolaTempo(array1, 3);
        calcolaTempo(array2, 3);
        calcolaTempo(array3, 3);
        calcolaTempo(array4, 3);
        calcolaTempo(array5, 3);
    }
}
