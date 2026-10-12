package QuartaIC.Informatica.RipassoFinale;

import java.util.NoSuchElementException;

public class Cella<T> implements Contenitore<T> {
    private T elemento;
    public Cella(T elemento) {
        this.elemento = elemento;
    }

    public T getElemento() {
        return elemento;
    }
    
    @Override
    public void inserisciElemento(T aggiungi) {
        if (this.elemento != null) throw new IllegalStateException("La cella è già piena");
        this.elemento = aggiungi;
    }

    @Override
    public T estraiElemento() {
        if (this.elemento == null) throw new NoSuchElementException("La cella è gia vuota");
        T appoggio = this.elemento;
        this.elemento = null;
        return appoggio;
    }

    @Override
    public boolean verificaContenitoreVuoto() {
        return this.elemento == null;
    }
}
