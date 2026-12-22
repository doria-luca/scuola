package QuartaIC.Informatica.AlberiEListe.Alberi;

import java.util.function.Consumer;

public class AlberoBinario<T> {
    protected class NodoAlbero {
        private NodoAlbero sx;
        private T dato; 
        private NodoAlbero dx;
        public NodoAlbero(T dato) {
            this.dato = dato;
        }

        public NodoAlbero(NodoAlbero sx, T dato){
            this.sx = sx;
            this.dato = dato;
        }

        public NodoAlbero(T dato, NodoAlbero dx){
            this.dato = dato;
            this.dx = dx;
        }

        public NodoAlbero(NodoAlbero sx, T dato, NodoAlbero dx){
            this.sx = sx;
            this.dato = dato;
            this.dx = dx;
        }

        public NodoAlbero getSx() {
            return sx;
        }

        public T getDato() {
            return dato;
        }

        public NodoAlbero getDx() {
            return dx;
        }
        
        public void setSx(NodoAlbero sx){
            this.sx = sx;
        }

        public void setDx(NodoAlbero dx){
            this.dx = dx;
        }
    }

    private NodoAlbero radice;

    public void preordine(Consumer<T> c){
        this.preordineAux(c, this.radice);
    }

    private void preordineAux(Consumer<T> c, NodoAlbero n){
        if (n == null) return;
        c.accept(n.getDato());
        this.preordineAux(c, n.getSx());
        this.preordineAux(c, n.getDx());
    }

    public void ordine(Consumer<T> c){
        this.ordineAux(c, this.radice);
    }

    private void ordineAux(Consumer<T> c, NodoAlbero n){
        if (n == null) return;
        this.preordineAux(c, n.getSx());
        c.accept(n.getDato());
        this.ordineAux(c, n.getDx());
    }

    public void postordine(Consumer<T> c){
        this.postordineAux(c, this.radice);
    }

    private void postordineAux(Consumer<T> c, NodoAlbero n){
        if (n == null) return;
        this.preordineAux(c, n.getSx());
        this.ordineAux(c, n.getDx());
        c.accept(n.getDato());
    }
}
