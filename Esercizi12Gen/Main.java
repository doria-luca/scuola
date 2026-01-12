package Esercizi12Gen;

public class Main {
    public static void main(String[] args) {
        Zuccamon squirtle = new Zuccamon("Squirtle", Elemento.WATER, 120, 25);
        ZuccamonEvolvibile charmander = new ZuccamonEvolvibile("Charmander", Elemento.FIRE, 90, 35, "Charmeleon");

        System.out.println(squirtle);
        System.out.println(charmander);

        squirtle.attacca(charmander);
        charmander.guadagnaEsperienza(50);

        System.out.println(squirtle);
        System.out.println(charmander);
    }
}
