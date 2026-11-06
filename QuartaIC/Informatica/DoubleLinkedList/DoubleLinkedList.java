package QuartaIC.Informatica.DoubleLinkedList;

import java.util.Iterator;
import java.util.function.Function;

public class DoubleLinkedList<T> implements Iterable<T> {
    protected  class Nodo {
        private Nodo prec;
        private final T dato;
        private Nodo succ;

        public Nodo(T dato) {
            this.prec = null;
            this.dato = dato;
            this.succ = null;
        }

        public Nodo(T dato, Nodo succ) {
            this.prec = null;
            this.dato = dato;
            this.succ = succ;
        }

        public Nodo(Nodo prec, T dato) {
            this.prec = prec;
            this.dato = dato;
            this.succ = null;
        }

        public Nodo(Nodo prec, T dato, Nodo succ) {
            this.prec = prec;
            this.dato = dato;
            this.succ = succ;
        }

        public Nodo getPrec() {
            return this.prec;
        }

        public T getDato() {
            return this.dato;
        }

        public Nodo getSucc() {
            return this.succ;
        }

        public void setPrec(Nodo prec) {
            this.prec = prec;
        }

        public void setSucc(Nodo succ) {
            this.succ = succ;
        }
    }

    protected class Iteratore implements Iterator<T> {
        private Nodo cursore;

        public Iteratore(){
            cursore = testa;
        }
        
        @Override
        public boolean hasNext() {
            return cursore != null;
        }

        @Override
        public T next() {
            T temp = cursore.getDato();
            cursore = cursore.getSucc();
            return temp;
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iteratore();
    }

    protected Nodo testa;
    protected Nodo coda;
    protected int length;

    public DoubleLinkedList(){
        this.testa = null;
        this.coda = null;
        this.length = 0;
    }

    protected int getPuntoMedio(){
        return (this.length + 1) / 2;
    }

    public T get(int position){
        if (position < 0 || position >= this.length) throw new IndexOutOfBoundsException("Posizione " + position + " fuori dai limiti");
        else if (position == 0) return this.testa.getDato();
        else if (position == this.length - 1) return  this.coda.getDato();
        else {
            Nodo scan;
            if (position < this.length / 2){
                scan = this.testa;
                for (int i = 0; i < position; i++) {
                    scan = scan.getSucc();
                }
            }
            else {
                scan = this.coda;
                for (int i = this.length; position > i; i--) {
                    scan = scan.getPrec();
                }
            }
            return scan.getDato();
        }
    }

    public void insert(T elemento, int position) {
        if (position < 0 || position > this.length) throw new IndexOutOfBoundsException("Posizione " + position + " fuori dai limiti");
        else if (this.length == 0) {
            this.testa = new Nodo(elemento);
            this.coda = this.testa;
        }
        else if (position == 0) {
            Nodo n = new Nodo(elemento, this.testa);
            this.testa.setPrec(n);
            this.testa = n;
        }
        else if (position == this.length) {
            Nodo n = new Nodo(this.coda, elemento);
            this.coda.setSucc(n);
            this.coda = n;
        }
        else {
            Nodo scan;
            if (position < this.length / 2){
                scan = this.testa;
                for (int i = 0; i < position - 1; i++) {
                    scan = scan.getSucc();
                }
                Nodo n = new Nodo(scan, elemento, scan.getSucc());
                scan.setSucc(n);
                n.getSucc().setPrec(n);
            }
            else {
                scan = this.coda;
                for (int i = this.length; position + 1 < i; i--) {
                    scan = scan.getPrec();
                }
                Nodo n = new Nodo(scan.getPrec(), elemento, scan);
                scan.setPrec(n);
                n.getPrec().setSucc(n);
            }
        }
        this.length++;
    }
    
    public void add(T element) {
        this.insert(element, this.length);
    }

    public void remove(int position) {
        if (position < 0 || position >= this.length) throw new IndexOutOfBoundsException("Posizione " + position + " fuori dai limiti");
        else if (this.length == 1) {
            this.testa = null;
            this.testa = null;
        }
        else if (this.length == 2) {
            if (position == 0) {
                coda.setPrec(null);
                testa = coda;
            }
            else {
                testa.setSucc(null);
                coda = testa;
            }
        }
        else if (position == 0){
            this.testa = this.testa.getSucc();
            this.testa.setPrec(null);
        }
        else if (position == this.length - 1){
            this.coda = this.coda.getPrec();
            this.coda.setSucc(null);
        }
        else {
            Nodo scan;
            if (position < this.length / 2){
                scan = this.testa;
                for (int i = 0; i < position - 1; i++) {
                    scan = scan.getSucc();
                }
            }
            else {
                scan = this.coda;
                for (int i = this.length; position + 1 < i; i--) {
                    scan = scan.getPrec();
                }
            }
            scan.getPrec().setSucc(scan.getSucc());
            scan.getSucc().setPrec(scan.getPrec());
        }
        this.length--;
    }

    public void remove(T element) {
        Nodo scan1 = this.testa;
        Nodo scan2 = this.coda;
        int index = 0;
        boolean found = false;
        for (int i = 0; i < getPuntoMedio(); i++) {
            if (scan1.getDato().equals(element)) {
                index = i;
                found = true;
                break;
            }
            else if (scan2.getDato().equals(element)) {
                index = length - i - 1;
                found = true;
                break;
            }
            scan1 = scan1.getSucc();
            scan2 = scan2.getPrec();
        }
        if (!found) throw new IllegalArgumentException("L' elemento " + element + " non è nella lista");
        if (length == 1) {
            this.testa = null;
            this.coda = null;
        }

        else if (length == 2) {
            if (index == 0) {
                this.coda.setPrec(null);
                this.testa = coda;
            }
            else {
                this.testa.setSucc(null);
                this.coda = testa;
            }
        }

        else if (index == 0) {
            this.testa = this.testa.getSucc();
            this.testa.setPrec(null);
        }
        
        else if (index == length - 1) {
            this.coda = this.coda.getPrec();
            this.coda.setSucc(null);
        }

        else {
            Nodo scan = (index < getPuntoMedio()) ? scan1 : scan2;
            scan.getPrec().setSucc(scan.getSucc());
            scan.getSucc().setPrec(scan.getPrec());
        }
    }

    public int indexOf(T element){
        Nodo scan1 = this.testa;
        Nodo scan2 = this.coda;
        for (int i = 0; i < this.getPuntoMedio(); i++) {
            if (scan1.getDato().equals(element)) return i;
            else if (scan2.getDato().equals(element)) return this.length - i;
            scan1 = scan1.getSucc();
            scan2 = scan2.getPrec();
        }
        return -1;
    }

    public boolean contains(T element){
        Nodo scan1 = this.testa;
        Nodo scan2 = this.coda;
        for (int i = 0; i < this.getPuntoMedio(); i++) {
            if (scan1.getDato().equals(element) || scan2.getDato().equals(element)) return true;
            scan1 = scan1.getSucc();
            scan2 = scan2.getPrec();
        }
        return false;
    }

    public void swapConsecutive(int position) {
        if (position < 0 || position >= this.length) {
            throw new IndexOutOfBoundsException("Posizione " + position + " fuori dai limiti");
        }

        if (position + 1 == this.length) {
            return;
        }
        Nodo scan1;
        if (position < this.getPuntoMedio()) {
            scan1 = this.testa;
            for (int i = 0; i < position; i++) {
                scan1 = scan1.getSucc();
            }
        }
        else {
            scan1 = this.coda;
            for (int i = this.length - 1; i > position; i--) {
                scan1 = scan1.getPrec();
            }
        }
        Nodo scan2 = scan1.getSucc();
        if (scan1 == this.testa) {
            this.testa = scan2;
        }
        else {
            scan1.getPrec().setSucc(scan2);
        }
        if (scan2 == this.coda) {
            this.coda = scan1;
        }
        else {
            scan1.getPrec().setSucc(scan2);
        }
        scan1.setSucc(scan2.getSucc());
        scan2.setSucc(scan1);
        scan2.setPrec(scan1.getPrec());
        scan1.setPrec(scan2);
    }

    public <E> DoubleLinkedList<E> map(Function<T, E> f) {
        DoubleLinkedList<E> newList = new DoubleLinkedList<>();
        forEach(e -> newList.add(f.apply(e)));
        return newList;
    }

    public void print(){
        this.forEach(t -> System.out.print(t + " "));
        System.out.println();
    }

    public void printLine(){
        this.forEach(t -> System.out.println(t + " "));
    }

    public int length() {
        return this.length;
    }

    public static void main(String[] args) {
        DoubleLinkedList<Integer> l = new DoubleLinkedList<>();
        l.add(2);
        l.add(3);
        l.add(4);
        l.add(5);
        l.add(6);
        l.add(7);
        l.add(8);
        l.add(9);
        l.print();
    }
}