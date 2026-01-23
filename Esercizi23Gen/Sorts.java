package Esercizi23Gen;

import java.util.Arrays;

public class Sorts {
    public static void insertionSort(int[] array){
        for (int i = 0; i < array.length; i++) {
            int elemento = array[i];
            int j = i - 1;
            while (j >= 0 && elemento < array[j]){
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = elemento;
        }
    }
    
    public static void selectionSort(int[] array){
        for (int i = 0; i < array.length; i++) {
            int minore = array[i];
            int pos = i;
            for (int j = i; j < array.length; j++) {
                if (minore > array[j]){
                    minore = array[j];
                    pos = j;
                }
            }
            array[pos] = array[i];
            array[i] = minore;
        }
    }

    public static void main(String[] args) {
        int[] a = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        int[] b = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        insertionSort(a);
        selectionSort(b);
        System.out.println(Arrays.toString(a));
        System.out.println(Arrays.toString(b));
    }
}
