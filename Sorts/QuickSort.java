package Sorts;

// Sceglie un elemento come pivot e partiziona l'array in due sotto-array, uno con elementi più piccoli del pivot e uno con elementi più grandi, 
// continua così fino a quando l'array non è più divisibile.

public class QuickSort {
    public static void quickSort(int[] array, int low, int high){
        if (low < high) {
            int pivotIndex = partition(array, low, high);
            quickSort(array, low, pivotIndex - 1);
            quickSort(array, pivotIndex + 1, high); 
        }
    }

    public static int partition(int[] array, int low, int high){
        int pivot = array[high];
        int i = low - 1; // Posizione ultimo elemento più piccolo del pivot
        for (int j = low; j < high; j++) {
            if (array[j] < pivot) {
                i++;
                int temp = array[i];
                array[i] = array[j];
                array[j] = temp;
            }
        }
        int temp = array[i + 1];
        array[i + 1] = array[high];
        array[high] = temp;
        return i + 1;
    }

    public static void randomQuickSort(int[] array, int low, int high){
        if (low < high) {
            int pivotIndex = randomPartition(array, low, high);
            randomQuickSort(array, low, pivotIndex - 1);
            randomQuickSort(array, pivotIndex + 1, high);
        }
    }

    public static int randomPartition(int[] array, int low, int high){
        int randomIndex = low + (int)(Math.random() * (high - low + 1));
        int temp = array[randomIndex];
        array[randomIndex] = array[high];
        array[high] = temp;
        return partition(array, low, high);
    }

    public static void main(String[] args) {
        int[] a = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        quickSort(a, 0, a.length - 1);
        for (int i : a) {
            System.out.print(i + " ");
        }
        System.out.println();
        int[] b = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        randomQuickSort(b, 0, b.length - 1);
        for (int i : b) {
            System.out.print(i + " ");
        }
    }
}
