package Giochi_di_Societa;

import java.util.Random;
import java.util.UUID;

public class Giocatore {
    private Random random = new Random();
    int desiredLength = 5;

    private final String name;
    private int numberOfWin;
    public Giocatore() {
        this.name = UUID.randomUUID().toString().substring(0, desiredLength);
        this.numberOfWin = 0;
    }

    public int randomNumber(){
        return random.nextInt(11);
    }

    public void hasWon(){
        System.out.println("The winner is " + this.name + "!");
        this.numberOfWin ++;
    }

    public String getName(){
        return this.name;
    }

    public int getNumberOfWin(){
        return this.numberOfWin;
    }
}
