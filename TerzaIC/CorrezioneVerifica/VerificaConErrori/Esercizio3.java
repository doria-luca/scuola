package CorrezioneVerifica.VerificaConErrori;
import java.util.Random;

public class Esercizio3 {
    public static Random rdm = new Random();

    public static void randomQuickSort(int[] array, int low, int high){
        if (low < high){
            int pivotIndex = partition(array, low, high);
            randomQuickSort(array, low, high - pivotIndex);
            randomQuickSort(array, pivotIndex + 1, high);
        }
    }
    
    private static int partition(int[] array, int low, int high){
        int pivot = rdm.nextInt(high);
        movePivotToLeft(array, pivot, high);
        int i = low - 1;
        for (int j = 0; j < array.length; j++) {
            if (array[j] <= array[high]){
                i++;
                int temp = array[high];
                array[high] = array[i];
                array[i] = temp;
            }
        }
        int temp = array[high];
        array[high] = array[i + 1];
        array[i + 1] = temp;
        return i + 1;
    }

    private static void movePivotToLeft (int[] array, int pos, int high){
        // Sposto il pivot alla fine
        int temp = array[high];
        array[high] = array[pos];
        array[pos] = temp;
    }

    public static void main(String[] args) {
        int[] a = {74, 91, 13, 34, 75, 13};
        randomQuickSort(a, 0, a.length - 1);
        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}
