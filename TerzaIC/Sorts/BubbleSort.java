package Sorts;

// Controlla a coppie, se il numero è più grande del successivo li scambia. 
// Finito il primo giro si sa che l'ultimo numero è in posizione corretta, e così via.

public class BubbleSort {
    public static int[] bubbleSort(int[] array){
        int lastIndex = array.length - 1;
        boolean swapped;
        do {
            swapped = false;
            for (int j = 0; j < lastIndex; j++) {
                if(array[j] > array[j + 1]){
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    swapped = true;
                }
            }
            lastIndex--;
        } while(swapped);
        return array;
    }

    public static void main(String[] args) {
        int[] a = {6,3,36,74,2,63,76,2,7,3,67,0,3,4};
        bubbleSort(a);
        for (int i : a) {
            System.out.print(i + " ");
        }
    }
}
