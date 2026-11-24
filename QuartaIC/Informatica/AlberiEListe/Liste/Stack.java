package QuartaIC.Informatica.AlberiEListe.Liste;

import java.util.Iterator;
import java.util.function.Consumer;

public class Stack<T> implements Iterable<T>{
    private class Iteratore implements Iterator<T>{
        private Stack<T> s;
        public Iteratore(Stack<T> s) {
            this.s = s;
        }

        @Override
        public boolean hasNext() {
            return s.peek() != null;
        }

        @Override
        public T next() {
            return s.pop();
        }
        
    }

    private DoubleLinkedList<T> stack;
    public Stack() {
        this.stack = new DoubleLinkedList<>();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iteratore(this);
    }

    public void push(T element) {
        this.stack.insert(element, 0);;
    }

    public T pop() {
        T aux = this.peek();
        if (aux != null) this.stack.remove(aux);
        return aux;
    }

    public T peek(){
        if (this.stack.length == 0) return null;
        return this.stack.get(0);
    }

    public void doAction (Consumer<T> f) {
        this.forEach(f);  
    }
}