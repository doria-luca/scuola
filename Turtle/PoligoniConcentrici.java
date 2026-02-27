package Turtle;

import java.util.Scanner;

public class PoligoniConcentrici extends TurtleScreen {
    private Turtle t;

    int quantiLati;
    int quantiPoligoni;
    public PoligoniConcentrici(int quantiLati, int quantiPoligoni) {
        super(1920, 1080);
        this.quantiLati = quantiLati;
        this.quantiPoligoni = quantiPoligoni;
    }

    @Override
    public void setup() {
        noLoop();
        t = createTurtle();
        double angolo = 360 / quantiLati;
        int avanti = 360 / quantiLati;
        int distanza = avanti;
        double circumraggio = 0.5 * avanti * (1 / Math.sin(Math.PI / quantiLati));
        double apotema = circumraggio * Math.cos(Math.PI / quantiLati);
        t.penUp();
        t.goTo(-Math.sqrt(Math.pow(circumraggio, 2) - Math.pow(apotema, 2)), -apotema);
        t.penDown();
        for (int i = 0; i < quantiPoligoni; i++) {
            for (int j = 0; j < quantiLati; j++) {
                t.forward(avanti);
                t.left(angolo);
            }
            quantiLati++;
            angolo = 360 / quantiLati;
            avanti += distanza;
            t.penUp();
            t.goTo(t.position()[0] - Math.sqrt(Math.pow(circumraggio, 2) - Math.pow(apotema, 2)), t.position()[1] - apotema);
            t.penDown();
        }
    }

    public static void main(String[] args) {
        Scanner kbd = new Scanner(System.in);

        System.out.print("Dimmi il numero di lati: ");
        int n = kbd.nextInt();
        System.out.print("Dimmi quanti poligoni disegnare: ");
        int k = kbd.nextInt();

        PoligoniConcentrici disegno = new PoligoniConcentrici(n, k);
        disegno.run();
    }
}
