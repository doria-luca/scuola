package Sorts;

// Controlla a coppie (da destra a sinistra e poi da sinistra a destra), se il numero è più grande del successivo li scambia. 
// Finito il primo giro si sa che il primo e l'ultimo numero sono in posizione corretta, e così via.

public class CocktailSort {
    public static int[] cocktailSort(int[] array){
        boolean swapped = true;
        int start = 0;
        int end = array.length - 1;
        while (swapped) {
            swapped = false;
            // Sinistra -> destra
            for (int i = start; i < end; i++) {
                if (array[i] > array[i + 1]) {
                    int temp = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) break;
            swapped = false;
            end--;
            // Destra -> sinistra
            for (int i = end; i > start; i--) {
                if (array[i] < array[i - 1]) {
                    int temp = array[i];
                    array[i] = array[i - 1];
                    array[i - 1] = temp;
                    swapped = true;
                }
            }
            start++;
        }
    return array;
}

    public static void main(String[] args) {
        int[] a = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        cocktailSort(a);
        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}