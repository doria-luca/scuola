package Turtle;

import java.awt.Color;
import java.awt.Font;
import java.util.Random;

public class GiocoDel15 extends TurtleScreen {
    private final int[][] positions = generatePositions();
    private static final int GRID_SIZE = 4; // Da lasciare 4
    private static final int CELL_SIZE = 100;
    private static final int CANVAS_SIZE = GRID_SIZE * CELL_SIZE;

    public GiocoDel15() {
        super(CANVAS_SIZE, CANVAS_SIZE);
    }

    private Turtle griglia;
    private Turtle vuota;
    private Turtle testo; 

    private int dx = 0, dy = 0;

    @Override
    public void setup() {
        bgcolor(new Color(245, 245, 220));

        griglia = createTurtle();
        griglia.hideTurtle();
        griglia.speed(0);

        vuota = createTurtle();
        vuota.hideTurtle();
        vuota.speed(0);

        testo = createTurtle();
        testo.hideTurtle();
        testo.speed(0);
        testo.penUp();

        shuffle();
    }

    @Override
    public void loop() {
        if (checkWin()) {
            clear();
            testoFinale();
            return;
        }
        render();
        handleInput();
        spostaNumeriMatrice();
    }

    private void render() {
        disegnaGriglia();
        disegnaVuota();
        disegnaNumeri();
    }

    private void disegnaGriglia() {
        griglia.setPenColor(new Color(60, 60, 80));
        griglia.setPenSize(1);

        // Linee verticali
        for (int i = 0; i <= GRID_SIZE; i++) {
            double x = i * CELL_SIZE - CANVAS_SIZE / 2.0;
            griglia.penUp();
            griglia.goTo(x, -CANVAS_SIZE / 2.0);
            griglia.penDown();
            griglia.goTo(x, CANVAS_SIZE / 2.0);
        }

        // Linee orizzontali
        for (int i = 0; i <= GRID_SIZE; i++) {
            double y = i * CELL_SIZE - CANVAS_SIZE / 2.0;
            griglia.penUp();
            griglia.goTo(-CANVAS_SIZE / 2.0, y);
            griglia.penDown();
            griglia.goTo(CANVAS_SIZE / 2.0, y);
        }
    }

    private void disegnaVuota(){
        int y = (CELL_SIZE * GRID_SIZE) - CELL_SIZE;
        for (int i = 0; i < positions.length; i++) {
            int x = -((CELL_SIZE * GRID_SIZE) - CELL_SIZE);
            y -= CELL_SIZE;
            for (int j = 0; j < positions[i].length; j++) {
                x += CELL_SIZE;
                if (positions[i][j] == 0){
                    vuota.penUp();
                    vuota.goTo(x, y);
                    vuota.penDown();
                    vuota.setFillColor(new Color(247, 231, 206));
                    vuota.beginFill();
                    for (int k = 0; k < 4; k++) {
                        vuota.forward(CELL_SIZE);
                        vuota.right(90);
                    }
                    vuota.endFill();
                    return;
                }
            }
        }
    }

    private void handleInput() {
        String key = getLastKey();
        if (key == null) return;

        switch (key) {
            case "up" -> dx = -1;
            case "down" -> dx = 1;
            case "left" -> dy = -1;
            case "right" -> dy = 1;
        }
    }

    private void spostaNumeriMatrice() {
        for (int i = 0; i < positions.length; i++) {
            for (int j = 0; j < positions[i].length; j++) {
                if (positions[i][j] == 0) {
                    try{
                    positions[i][j] = positions[i + dx][j + dy];
                    positions[i + dx][j + dy] = 0;
                    }
                    catch (ArrayIndexOutOfBoundsException e ) {}
                    dx = 0;
                    dy = 0;
                }
            }
        }
    }

    public void testoFinale() {
        testo.setPenColor(Color.BLACK);
        Font f = new Font("Arial", Font.BOLD, 24);
        testo.penUp();
        testo.goTo(0, 0);
        testo.penDown();
        testo.write("Hai vinto!", "center", f);
}

    private void disegnaNumeri() {
        testo.setPenColor(Color.BLACK);
        Font f = new Font("Arial", Font.PLAIN, 30);
        int position = 0;
        int y = CELL_SIZE + (CELL_SIZE / 2 - 10);
        for (int i = 0; i < 4; i++) {
            int x = -(CELL_SIZE * 2) - (CELL_SIZE / 2);
            for (int j = 0; j < 4; j++) {
                x += CELL_SIZE;
                if (positions[i][j] != 0) {
                    testo.penUp();
                    testo.goTo(x, y);
                    testo.penDown();
                    testo.write("" + positions[position / 4][position % 4], "center", f);
                }
                position++;
            }
            y -= CELL_SIZE;
        }
    }

    private static int[][] generatePositions() {
        int[][] positions = new int[4][4];
        int num = 1;
        for (int i = 0; i < positions.length; i++) {
            for (int j = 0; j < positions[i].length; j++) {
                positions[i][j] = num++;
                if (num == 16) num = 0;
            }
        }
        return positions;
    }

    private void shuffle() {
        for (int i = 0; i < 100; i++) {
            Random r = new Random();
            int num = r.nextInt(4);
    
            switch (num) {
                case 0 -> dx = -1;
                case 1 -> dx = 1;
                case 2 -> dy = -1;
                case 3 -> dy = 1;
            }
            spostaNumeriMatrice();
        }
    }
    
    private boolean checkWin() {
        int[][] positionsGiuste = new int[4][4];
        int num = 1;
        for (int i = 0; i < positionsGiuste.length; i++) {
            for (int j = 0; j < positionsGiuste[i].length; j++) {
                positionsGiuste[i][j] = num++;
                if (num == 16) num = 0;
            }
        }
        
        for (int i = 0; i < positions.length; i++) {
            for (int j = 0; j < positions[i].length; j++) {
                if (positions[i][j] != positionsGiuste[i][j]) return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        TurtleScreen t = new GiocoDel15();
        t.run();
    }
}
