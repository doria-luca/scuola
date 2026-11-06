package CorrezioneVerifica.VerificaCorretta;

public class Esercizio1 {
    public static int upperBound(double[] array, double target) {
        int left = 0, right = array.length;
        while (left < right) {
            int mid = (left + right) / 2;
            if (array[mid] <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }
        return left;
    }

    public static int cittaVisitabili(double[] array, int capacita, int kmPerLitro){
        double kmTotali = capacita * kmPerLitro;
        double[] distanzeCumulate = new double[array.length];
        double somma = 0;
        for (int i = 0; i < array.length; i++) {
            somma += array[i];
            distanzeCumulate[i] = somma;
        }
        return upperBound(distanzeCumulate, kmTotali) + 1;
    }

    public static void main(String[] args) {
        double[] arr = {1.0, 3.0, 3.0, 5.0, 7.0};
        System.out.println(upperBound(arr, 3.0));
        System.out.println(upperBound(arr, 7.0));
        System.out.println(upperBound(arr, 0.5));
        cittaVisitabili(arr, capacita, kmPerLitro);
    }
}
