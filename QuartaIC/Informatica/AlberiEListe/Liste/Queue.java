package QuartaIC.Informatica.AlberiEListe.Liste;

import CodePile.Coda;
import java.util.Iterator;
import java.util.function.Consumer;

public class Queue<T> implements Iterable<T>{
    private class Iteratore implements Iterator<T>{
        private Queue<T> q;
        public Iteratore(Queue<T> q) {
            this.q = q;
        }

        @Override
        public boolean hasNext() {
            return !q.isEmpty();
        }

        @Override
        public T next() {
            return q.dequeue();
        }
        
    }

    private DoubleLinkedList<T> queue;
    public Queue() {
        this.queue = new DoubleLinkedList<>();
    }

    @Override
    public Iterator<T> iterator() {
        return new Iteratore(this);
    }

    public void enqueue(T element) {
        this.queue.add(element);
    }

    public T dequeue() {
        if (this.queue.isEmpty()) return null;
        T aux = this.queue.get(0);
        this.queue.remove(0);
        return aux;
    }

    public boolean isEmpty(){
        return this.queue.isEmpty();
    }

    public void doAction (Consumer<T> f) {
        this.forEach(f);  
    }
}