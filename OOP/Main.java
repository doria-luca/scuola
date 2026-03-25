package OOP;

public class Main {
    public static void main(String[] args) {
        ProdottoAlimentare a = new ProdottoAlimentare("Pasta", 1.50, 350, false);
        System.out.println(a);
        Elettronico e1 = new Elettronico("Laptop", 800.0, 24);
        System.out.println(e1);
        Abbigliamento ab = new Abbigliamento("Giacca", 120.0, "L");
        System.out.println(ab);
        e1.applicaIVA(0.22);
        System.out.println(e1);
/*----------------------------------------------------------------------------------------------------------- */
        Elettronico e2 = new Elettronico("Laptop", 1000.0, 24);
        System.out.println(e2.getPrezzoAttuale());
        e2.applicaSconto(20);
        System.out.println(e2.getPrezzoAttuale());
        Digitale d = new Digitale("Suite Office", 149.0);
        System.out.println(d);
        System.out.println(d.calcolaSpese());
        System.out.println(d.corriere());
/*----------------------------------------------------------------------------------------------------------- */
        Prodotto[] catalogo = {
            new ProdottoAlimentare("Pasta", 1.50, 350, false),
            new Elettronico("Laptop", 999.0, 24),
            new Digitale("Antivirus", 29.99)
        };
        Magazzino.stampaInventario(catalogo);
        Magazzino.scontaTutto(catalogo, 10);
        Object[] ordini = {
            new Digitale("Ebook", 9.99),
            new Elettronico("Mouse", 30.0, 12),
            new Digitale("Gioco", 19.99)
        };
        Magazzino.stampaSpedizioni(ordini);
    }
}
