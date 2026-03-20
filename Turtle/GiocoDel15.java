package Turtle;

import java.awt.Color;
import java.awt.Font;
import java.util.Random;

public class GiocoDel15 extends TurtleScreen {
    private int[] positions = generatePositions();
    private static final int GRID_SIZE = 4;
    private static final int CELL_SIZE = 100;
    private static final int CANVAS_SIZE = GRID_SIZE * CELL_SIZE;
    public GiocoDel15() {
        super(CANVAS_SIZE, CANVAS_SIZE);
    }
    private Turtle griglia;
    private Turtle testo; 

    @Override
    public void setup() {
        bgcolor(new Color(245, 245, 220));

        griglia = createTurtle();
        griglia.hideTurtle();
        griglia.speed(0);

        testo = createTurtle();
        testo.hideTurtle();
        testo.speed(0);
        testo.penUp();
    }

    @Override
    public void loop() {
        render();
    }

    private void render() {
        disegnaGriglia();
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

    private void disegnaNumeri() {
        testo.setPenColor(Color.BLACK);
        Font f = new Font("Arial", Font.PLAIN, 30);
        int position = 0;
        int y = 140;
        for (int i = 0; i < 4; i++) {
            int x = -250;
            for (int j = 0; j < 4; j++) {
                x += 100;
                if (position != 15) {
                    testo.penUp();
                    testo.goTo(x, y);
                    testo.penDown();
                    testo.write("" + positions[position], "center", f);
                }
                position++;
            }
            y -= 100;
        }
    }

    public static int[] generatePositions() {
        int[] positions = new int[16];
        Random rdm = new Random();
        int position = 0;
        while (position < 15){
            boolean isInside = false;
            int randNum = rdm.nextInt(1, 16);
            for (int i = 0; i < positions.length; i++) {
                if (randNum == positions[i]) {
                    isInside = true;
                    position--;
                    break;
                }
            }
            if (!isInside) positions[position] = randNum;
            position++;
        }
        return positions;
    }

    public static void main(String[] args) {
        TurtleScreen t = new GiocoDel15();
        t.run();
    }
}
