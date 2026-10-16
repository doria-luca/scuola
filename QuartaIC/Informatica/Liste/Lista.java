package QuartaIC.Informatica.Liste;

public class Lista<T> {
    protected  class Nodo {
        private final T dato;
        private Nodo succ;

        public Nodo(T dato) {
            this.dato = dato;
            this.succ = null;
        }

        public Nodo(T dato, Nodo succ) {
            this.dato = dato;
            this.succ = succ;
        }

        public T getDato() {
            return this.dato;
        }

        public Nodo getSucc() {
            return this.succ;
        }

        public void setSucc(Nodo succ) {
            this.succ = succ;
        }
    }

    protected Nodo testa;

    public Lista() {
        this.testa = null;
    }

    public int length() {
        int l = 0;
        Nodo scan = this.testa;
        while(scan != null) {
            l++;
            scan = scan.getSucc();
        }
        return l;
    }

    public T get(int i){
        if (i < 0 || i >= this.length()) throw new IndexOutOfBoundsException();
        Nodo scan = this.testa;
        for (int j = 0; j < i; j++) {
            scan = scan.getSucc();
        }
        return scan.getDato();
    }

    public void insert(T dato, int i){
        if (this instanceof SortedList) throw new MetodoNonUtilizzabile("Questo metodo è per le liste normali");
        if (i < 0 || i > this.length()) throw new IndexOutOfBoundsException();
        if (i == 0){
            Nodo n = new Nodo(dato, this.testa);
            this.testa = n;
        }
        else {
            Nodo scan = this.testa;
            for (int j = 0; j < this.length(); j++) {
                scan = scan.getSucc();
            }
            Nodo n = new Nodo(dato, scan.getSucc());
            scan.setSucc(n);
        }
    }

    public void add(T dato){
        insert(dato, this.length());
    }

    public void remove(int i){
        if (i < 0 || i >= this.length()) throw new IndexOutOfBoundsException();
        if (i == 0) this.testa = testa.getSucc();
        else {
            Nodo scan = this.testa;
            for (int j = 0; j < i; j++) {
                scan = scan.getSucc();
            }
            scan.setSucc(scan.getSucc().getSucc());
        }
    }

    public void stampaLista(){
        Nodo temp = this.testa;
        for (int i = 0; i < this.length(); i++) {
            System.out.print(temp.getDato() + " ");
            temp = temp.getSucc();
        }
        System.out.println();
    }
}