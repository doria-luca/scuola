package Esercizi19Gen;

import java.util.Random;

public class Ricerca {
    public static int ricercaBinaria(int[] array, int target) {
        int left = 0;
        int right = array.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (array[mid] == target){
                return mid;
            }
            else if (array[mid] < target){
                left = mid + 1;
            }
            else {
                right = mid - 1;
            }
        }
        return -1;
    }

    public static int ricercaLineare(int[] array, int target) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == target){
                return i;
            }
        }
        return -1;
    }

    public static int lowerBound(int[] array, int  target) {
        int left = 0;
        int right = array.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if(array[mid] < target){
                left = mid + 1;
            }
            else {
                right = mid;
            }
        }
        return left;
    }

    public static int upperBound(int[] array, int  target) {
        int left = 0;
        int right = array.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if(array[mid] <= target){
                left = mid + 1;
            }
            else {
                right = mid;
            }
        }
        return left;
    }

    public static int contaInRange(int[] array, int lower, int upper) {
        int cont = 0;
        for (int i = 0; i < array.length; i++) {
            if(array[i] >= lower && array[i] <= upper){
                cont++;
            }
        }
        return cont;
    }

    public static int contaOccorrenze(int[] array, int target) {
        int cont = upperBound(array, target) - lowerBound(array, target);
        return cont;
    }

    public static void provaTempoEsecuzione() {
        int[] dimensioni = {10, 100, 1000, 10000, 100000, 1000000};
        Random random = new Random();
        for (int n : dimensioni) {
            int[] array = new int[n];
            for (int i = 0; i < n; i++) {
                int r = random.nextInt(100);
                if (i != 0){
                    if (r <= array[i - 1]){
                        array[i] = r;
                    }
                }
            }
            int target = random.nextInt(n);
            long startTime = System.nanoTime();
            ricercaLineare(array, target);
            long endTime = System.nanoTime();
            long duration = endTime - startTime;
            System.out.print("Elementi: " + array.length + " \tLineare: " + duration + " ns");
            startTime = System.nanoTime();
            ricercaBinaria(array, target);
            endTime = System.nanoTime();
            duration = endTime - startTime;
            System.out.println("\tBinaria: " + duration + " ns");
        }
    }

    public static void main(String[] args) {
        int[] a = {1,2,2,2,2,3,3,3,4,5,6,7,8,8,8,9,9,10,11,12,12,12,13,13,14,15,15,15};
        System.out.println(contaInRange(a, 5, 11));
        System.out.println(contaOccorrenze(a, 3));
    }
}
