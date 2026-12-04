package AdventOfCode2026;

import java.util.ArrayList;

public class Day1 {
    public static ArrayList<Integer> getNumeri(int[] input){
        ArrayList<Integer> numeri = new ArrayList<>();
        for (int i = 0; i < input.length; i++) {
            if (!numeri.contains(input[i])) {
                numeri.add(input[i]);
            }
        }
        return numeri;
    }

    public static void getRisultato(int[] input){
        ArrayList<Integer> n = getNumeri(input);
        int[] ripetizioni = new int[n.size()];
        int l = 0;
        for (Integer numero : n) {
            for (int i = 0; i < input.length; i++) {
                if (numero == input[i]) ripetizioni[l]++;
            }
            l++;
        }
        radixSort(ripetizioni);
        int q = ripetizioni[ripetizioni.length - 1];
        int w = ripetizioni[ripetizioni.length - 2];
        int e = ripetizioni[ripetizioni.length - 3];
        System.out.println(q * w * e);
    }
    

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
        getRisultato(null);
    }
}
