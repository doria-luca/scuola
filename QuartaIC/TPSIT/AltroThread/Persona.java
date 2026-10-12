package QuartaIC.TPSIT.AltroThread;

public class Persona implements Runnable{
    private final String nome;
    private final Kuchengeterwanzvimbo kuchengeterwanzvimbo;
    public Persona(String nome, Kuchengeterwanzvimbo kuchengeterwanzvimbo) {
        this.nome = nome;
        this.kuchengeterwanzvimbo = kuchengeterwanzvimbo;
    }

    public String getNome() {
        return nome;
    }

    public Kuchengeterwanzvimbo getKuchengeterwanzvimbo() {
        return kuchengeterwanzvimbo;
    }

    @Override
    public void run() {
        if (kuchengeterwanzvimbo.compraKuchengeterwanzvimbo()) {
            System.out.println(this.nome + " ha fatto una kuchengeterwanzvimbo per " + kuchengeterwanzvimbo.getxCosa() + " :D");
        }
        else {
            System.out.println(nome + ", la kuchengeterwanzvimbo non è andata a buon fine ;(");
        }
    }
}
