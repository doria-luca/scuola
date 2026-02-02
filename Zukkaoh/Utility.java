package Zukkaoh;

public class Utility {
    public static Carta[] selectionSortTotale(Carta[] array){
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null) {
                Carta minore = array[i];
                int pos = i;
                for (int j = i; j < array.length; j++) {
                    if (array[j] != null){
                        if (minore.getPuntiTotali() > array[j].getPuntiTotali()){
                            minore = array[j];
                            pos = j;
                        }
                    }
                }
                array[pos] = array[i];
                array[i] = minore;
            }
        }
        return array;
    }

    public static Carta[] bubbleSortVita(Carta[] array){
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (array[j] == null){
                    continue;
                }
                if (array[j + 1] == null){
                    Carta scambio = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = scambio;
                }
                else if (array[j].hp < array[j + 1].hp){
                    Carta scambio = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = scambio;
                }
            }
        }
        return array;
    }
}
