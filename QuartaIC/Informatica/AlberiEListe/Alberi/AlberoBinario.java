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

    public void ordine(){
        
    }
}
