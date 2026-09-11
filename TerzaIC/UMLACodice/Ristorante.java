package UMLACodice;

public class Ristorante {
    private String nome;
    private Indirizzo indirizzo;
    private String codFiscaleGestore;
    public Ristorante(String nome, Indirizzo indirizzo, String codFiscaleGestore) {
        this.nome = nome;
        this.indirizzo = indirizzo;
        this.codFiscaleGestore = codFiscaleGestore;
    }

    public String getNome() {
        return nome;
    }

    public Indirizzo getIndirizzo() {
        return indirizzo;
    }

    public String getCodFiscaleGestore() {
        return codFiscaleGestore;
    }
}
