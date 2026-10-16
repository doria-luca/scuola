package QuartaIC.Informatica.Liste;

public class SortedList<T extends Comparable<T>> extends Lista<T>{
    public void insert(T dato){
        if (this.testa == null) {
            this.testa = new Nodo(dato);
            return;
        }
        Nodo temp1 = this.testa;
        Nodo temp2 = null;
        while (true) {
            if (temp1 == null || dato.compareTo(temp1.getDato()) < 0) break;
            temp2 = temp1;
            temp1 = temp1.getSucc();
        }
        Nodo nuovo = new Nodo(dato, temp1);
        if (temp1 != this.testa) temp2.setSucc(nuovo);
        else this.testa = nuovo;
    }

    @Override 
    public void add(T dato){
        insert(dato);
    }
}
