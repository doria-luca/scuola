package Sorts;

// Seleziona il numero più piccolo e lo mette in prima posizione, poi seleziona il secondo più piccolo e lo mette in seconda posizione, e così via.

public class SelectionSort {
    public static void selectionSort(int[] array){
        for (int i = 0; i < array.length - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = array[minIndex];
            array[minIndex] = array[i];
            array[i] = temp;
        }
    }

    public static void main(String[] args) {
        int[] a = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        selectionSort(a);
        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}
