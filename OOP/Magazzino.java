package OOP;

public class Magazzino {
    public static void stampaInventario(Prodotto[] prodotti) {
        for (Prodotto p : prodotti) {
            System.out.println(p);
        }
    }

    public static void scontaTutto(Prodotto[] prodotti, int percentuale) {
        for (Prodotto p : prodotti) {
            if (p instanceof Scontabile) {
                ((Scontabile) p).applicaSconto(percentuale);
            }
        }
    }

    public static void stampaSpedizioni(Object[] ordini) {
        for (Object o : ordini) {
            if (o instanceof Spedibile) {
                Spedibile s = (Spedibile) o;
                System.out.println("Spese di spedizione: " + s.calcolaSpese() + " - Corriere: " + s.corriere());
            }
        }
    }
}
