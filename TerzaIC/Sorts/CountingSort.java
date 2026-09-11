package Sorts;

// Conta qanto volte ogni numero appare, poi ricostruisce l'array ordinato.

public class CountingSort {
    public static void countingSort(int[] array) {
        int max = array[0];
        for (int i = 0; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        int[] count = new int[max + 1];
        for (int i = 0; i < array.length; i++) {
            count[array[i]]++;
        }
        int index = 0;
        for (int i = 0; i <= max; i++) {
            while (count[i] > 0) {
                array[index++] = i;
                count[i]--;
            }
        }
    }

    public static void main(String[] args) {
        int[] a = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        countingSort(a);
        for (int num : a) {
            System.out.print(num + " ");
        }
    }
}
