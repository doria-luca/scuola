package Giochi_di_Societa;

import java.util.Random;

public class Gioco {
    private Random random = new Random(); 

    private Giocatore[] players;
    private int lastWinner;
    public Gioco(int howManyPlayers) {
        this.players = createPlayers(howManyPlayers);
        this.lastWinner = -1;
    }
    
    public Giocatore[] createPlayers(int howManyPlayers){
        Giocatore[] players = new Giocatore[howManyPlayers];
        for (int i = 0; i < players.length; i++) {
            players[i] = new Giocatore();
        }
        return players;
    }

    public void round(){
        int sum = 0;
        for (int i = 0; i < players.length; i++) {
            sum += players[i].randomNumber();
        }
        int pos = sum % players.length;
        players[pos].hasWon();
        lastWinner = pos;
    }

    public void tournament(){
        int howManyRounds = random.nextInt(101);
        for (int i = 0; i < howManyRounds; i++) {
            this.round();
        }
        this.leaderboard();
    }

    public void leaderboard(){
        for (int i = 0; i < players.length; i++) {
            boolean nonScambio = true;
            for (int j = 0; j < players.length - i - 1; j++) {
                if(players[j].getNumberOfWin() < players[j + 1].getNumberOfWin()){
                    Giocatore cambia = players[j];
                    players[j] = players[j + 1];
                    players[j + 1] = cambia;
                    nonScambio = false;
                }
            }
            if (nonScambio){
                break;
            }
        }
        for (int i = 0; i < players.length; i++) {
            System.out.println((i + 1) + "°\tName: " + players[i].getName() + "\tWins: " + players[i].getNumberOfWin());
        }
    }

    public static void main(String[] args) {
        Gioco game = new Gioco(10);
        game.tournament();
    }
}