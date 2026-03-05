package Sorts;

// Controlla ogni elemento e lo inserisce nella posizione corretta rispetto a quelli già ordinati.

public class InsertionSort {
    public static void insertionSort(int[] array){
        for (int i = 1; i < array.length; i++) {
            int element = array[i];
            int j = i - 1;
            while (j >= 0 && element < array[j]){
                array[j + 1] = array[j];
                j--;
            }
            array[j + 1] = element;
        }
    }

    public static void main(String[] args) {
        int[] a = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        insertionSort(a);
        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}
