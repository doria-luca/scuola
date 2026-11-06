package CorrezioneVerifica.VerificaConErrori;
public class Esercizio1 {
    public static int upperBound(double[] array, double target, double kmPerLitro){
        int cittaVisitabili = 1;
        for (int i = 0; i < array.length; i++) {
            if (array[i] > target){
                return cittaVisitabili;
            }
            target -= array[i] * kmPerLitro / 10;
            cittaVisitabili++;
        }
        return cittaVisitabili;
    }

    public static void main(String[] args) {
        double capacita = 20.0, kmPerLitro = 2.0;
        double[] distanze = {10.5, 10.0, 5.0, 15.0, 30.0};
        System.out.println(upperBound(distanze, capacita, kmPerLitro));
    }
}