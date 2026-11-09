package QuartaIC.TPSIT.KaitenZushi;

public class Cuoco implements Runnable{

    private String nome;
    private Ristorante ristorante;
    public Cuoco(String nome, Ristorante ristorante) {
        this.nome = nome;
        this.ristorante = ristorante;
    }

    public String getNome() {
        return nome;
    }

    public Ristorante getRistorante() {
        return ristorante;
    }

    @Override
    public void run() {
        for (int i = 0; i < 15; i++) {
            ristorante.creaPiatto(this);
            try {
                Thread.sleep((long) (Math.random() * 300));
            } catch (InterruptedException e) {}
        }
    }
}
