package QuartaIC.Informatica.AlberiEListe.Liste.EsPileEStack.CalcoloEspressioni;

import QuartaIC.Informatica.AlberiEListe.Liste.Queue;
import QuartaIC.Informatica.AlberiEListe.Liste.Stack;

public class Espressione {
    private final String espressione;
    private Stack<String> stack;
    private Queue<String> queue;
    public Espressione(String espressione) {
        this.espressione = espressione;
        this.stack = new Stack<>();
        this.queue = new Queue<>();
    }
    
    public String controllaLunghezaNumero(String s){
        String numero = s.substring(0, 1);
        for (int i = 1; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) break;
            numero += s.substring(i, i + 1);
        }
        return numero;
    }

    public void convertiInRPN() {
        String ultimoIns = "";
        for (int i = 0; i < espressione.length(); i++) {
            String sub = espressione.substring(i, i + 1);
            if (sub != " "){
                if (Character.isDigit(espressione.charAt(i))) {
                    String n = controllaLunghezaNumero(espressione.substring(i));
                    i += n.length();
                    queue.enqueue(n);
                }
                else if (sub.equals("(")) {
                    stack.push(sub);
                    ultimoIns = sub;
                }
                else if (sub.equals("+") || sub.equals("-") || sub.equals("*") || sub.equals("/")){
                    if (ultimoIns.equals("(")) {
                        stack.push(sub);
                        ultimoIns = sub;
                    }
                    else if (ultimoIns.equals("")) {
                        stack.enqueue(sub);
                    }
                    else {
                        queue.enqueue(stack.pop());
                        stack.push(sub);
                        ultimoIns = sub;
                    }
                }
                else if (sub.equals(")")){
                    queue.enqueue(stack.pop());
                    stack.pop();
                }
            }
        }
        while (!queue.isEmpty()) {
            System.out.print(queue.dequeue());
        }
    }

    public static void main(String[] args) {
        Espressione e = new Espressione("1 + 14352 + 1");
        e.convertiInRPN();
    }
}
