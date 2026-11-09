package QuartaIC.TPSIT.KaitenZushi;

public class Cuoco {
    private static final String[] NOMI_PIATTI = {"Pasta", "Pizza", "Patatine Fritte"};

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
    
    public void creaPiatto(){
        if (ristorante.getPiattiDisponibili() < ristorante.getPiatti().length){
            for (int i = 0; i < ristorante.getPiatti().length; i++) {
                if (ristorante.getPiatti()[i] == null){
                    ristorante.getPiatti()[i] == new Piatto(NOMI_PIATTI[i % 3], i);
                }
            }
        }
    }
}
