package Esercizi19Gen;

public class RicercaUova {
    public static int ricercaLineare(EggGame gioco, int numeroPiani) {
        for (int i = 1; i < numeroPiani; i++) {
            if(gioco.lanciaUovo(i).equals("SPLAT")){
                return i - 1;
            }
        }
        return -1;
    }

    public static int ricercaBinaria(EggGame gioco, int numeroPiani){
        int left = 0;
        int right = numeroPiani;

        while (left < right){
            int mid = (left + right + 1) / 2;
            if(gioco.lanciaUovo(mid).equals("SALVO")){
                left = mid;
            }
            else {
                right = mid - 1;
            }
        }
        return left;
    }

    public static void confrontaRicerche(){
        for (int i = 10; i < 100000; i *= 10) {
            EggGame gioco = new EggGame(i);
            System.out.print("Piani: " + i + "\tLineare: ");
            ricercaLineare(gioco, i);
            System.out.print(gioco.getContatoreNlanci() + " lanci\tBinaria: ");
            gioco.resetContatore();
            ricercaBinaria(gioco, i);
            System.out.println(gioco.getContatoreNlanci() + " lanci");
            gioco.resetContatore();
        }
    }
    
}
