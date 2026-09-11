package UMLACodice;

public class Utente {
    private String email;
    private String password;
    private String cartaCredito;
    private Indirizzo indirizzo;
    public Utente(String email, String password, String cartaCredito, Indirizzo indirizzo) {
        this.email = email;
        this.password = password;
        this.cartaCredito = cartaCredito;
        this.indirizzo = indirizzo;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getCartaCredito() {
        return cartaCredito;
    }

    public Indirizzo getIndirizzo() {
        return indirizzo;
    }
}
