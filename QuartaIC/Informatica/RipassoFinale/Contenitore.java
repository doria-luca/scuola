package QuartaIC.Informatica.RipassoFinale;

public interface Contenitore<T> {
    void inserisciElemento(T aggiungi);
    T estraiElemento();
    boolean verificaContenitoreVuoto();
}
