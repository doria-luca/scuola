package Risiko;

import java.util.Random;

public class Dado {
    public int lanciaDado(){
        Random rdm = new Random();
        return rdm.nextInt(7);
    }
}
