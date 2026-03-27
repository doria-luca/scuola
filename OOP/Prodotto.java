package OOP;

public abstract class Prodotto {
    protected final String nome;
    protected double prezzo;
    public Prodotto(String nome, double prezzo) {
        this.nome = nome;
        this.prezzo = prezzo;
    }

    public void applicaIVA(double aliquota){
        this.prezzo += prezzo / (aliquota * 100);
    }

    @Override
    public abstract String toString();
}