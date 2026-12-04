package TerzaIC.Automa.BonusAutoma1D;

import TerzaIC.Automa.Automa1D;

public class AutomaXOR extends Automa1D{
    public AutomaXOR(int larghezza, int regola) { 
        super(larghezza, regola); 
    } 
    @Override
    public int calcolaNewStato(int[] valori, double sx, double cc, double dx) {
        if (sx == 1 || dx == 1){
            return 1;
        }
        return 0;
    }
}
