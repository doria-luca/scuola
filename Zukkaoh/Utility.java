package Zukkaoh;

public class Utility {
    public static Carta[] insertionSortTotale(Carta[] array){
        for (int i = 1; i < array.length; i++) {
            if (array[i] != null) {
                Carta elemento = array[i];
                int j = i - 1;
                if (array[j] != null){
                    while (j >= 0 && elemento.getPuntiTotali() < array[j].getPuntiTotali()){
                        array[j + 1] = array[j];
                        j--;
                    }
                    array[j + 1] = elemento;
                }
            }
        }
        return array;
    }

    public static Carta[] selectionSortTotale(Carta[] array){
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null) {
                Carta minore = array[i];
                int pos = i;
                for (int j = i; j < array.length; j++) {
                    if (array[j] != null && minore.getPuntiTotali() > array[j].getPuntiTotali()){
                        minore = array[j];
                        pos = j;
                    }
                }
                array[pos] = array[i];
                array[i] = minore;
            }
        }
        return array;
    }

    public static Carta[] insertionSortVita(Carta[] array){
        for (int i = 1; i < array.length; i++) {
            if (array[i] != null) {
                Carta elemento = array[i];
                int j = i - 1;
                if (array[j] != null){
                    while (j >= 0 && elemento.hp < array[j].hp){
                        array[j + 1] = array[j];
                        j--;
                    }
                }
                array[j + 1] = elemento;
            }
        }
        return array;
    }

    public static Carta[] selectionSortVita(Carta[] array){
        for (int i = 0; i < array.length; i++) {
            if (array[i] != null) {
                Carta minore = array[i];
                int pos = i;
                for (int j = i; j < array.length; j++) {
                    if (array[j] != null && minore.hp > array[j].hp){
                        minore = array[j];
                        pos = j;
                    }
                }
                array[pos] = array[i];
                array[i] = minore;
            }
        }
        return array;
    }
}
