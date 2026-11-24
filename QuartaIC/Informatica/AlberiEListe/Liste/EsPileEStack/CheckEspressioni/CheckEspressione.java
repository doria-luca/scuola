package QuartaIC.Informatica.AlberiEListe.Liste.EsPileEStack.CheckEspressioni;

import QuartaIC.Informatica.AlberiEListe.Liste.Stack;

public class CheckEspressione {
    private Stack<String> parentesi;
    public CheckEspressione() {
        this.parentesi = new Stack<>();
    }

    public Stack<String> getParentesi() {
        return parentesi;
    }
    
    public boolean isCorretta(String espressione){
        boolean isGraffa = false;
        boolean isQuadra = false;
        boolean isTonda = false;
        for (int i = 0; i < espressione.length(); i++) {
            String sub = espressione.substring(i, i + 1);
            if (sub.equals("(")){
                if (isGraffa) return false;
                isQuadra = false;
                isTonda = true;
                this.getParentesi().push(sub);
            }
            else if (sub.equals("[")){
                if (isTonda || isQuadra) return false;
                isGraffa = false;
                isQuadra = true;
                this.getParentesi().push(sub);
            }
            else if (sub.equals("{")){
                if (isTonda || isQuadra) return false;
                isGraffa = true;
                this.getParentesi().push(sub);
            }
            else if (sub.equals(")") || sub.equals("]") || sub.equals("}")){
                String prec = this.getParentesi().pop();
                if ((prec == null) || !(prec.equals("(") && sub.equals(")") || prec.equals("[") && sub.equals("]") || prec.equals("{") && sub.equals("}"))) return false;
            }
        }
        if (this.getParentesi().pop() == null) return true;
        return false;
    }

    public static void main(String[] args) {
        CheckEspressione c = new CheckEspressione();
        System.out.println(c.isCorretta("{[()(())]}"));
    }
}
