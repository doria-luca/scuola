package Sorts;

// Ordina i numeri in base alle cifre, partendo dalla cifra meno significativa fino alla più significativa, 
// utilizzando un algoritmo di ordinamento stabile (come il counting sort) per ordinare le cifre.

public class RadixSort {
    public static void radixSort(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(array, exp);
        }
    }

    public static void countingSortByDigit(int[] array, int exp) {
        int[] output = new int[array.length];
        int[] count = new int[10];
        for (int i = 0; i < array.length; i++) {
            count[(array[i] / exp) % 10]++;
        }
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        for (int i = array.length - 1; i >= 0; i--) {
            output[count[(array[i] / exp) % 10] - 1] = array[i];
            count[(array[i] / exp) % 10]--;
        }
        System.arraycopy(output, 0, array, 0, array.length);
    }

    public static void main(String[] args) {
        int[] a = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        radixSort(a);
        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}
