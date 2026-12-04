package TerzaIC.ASCIICanvas;

public class Rettangolo implements Forma{
    private double bassoSxX;
    private double bassoSxY;
    private double base;
    private double altezza;
    private char carattere;
    public Rettangolo(double bassoSxX, double bassoSxY, double base, double altezza, char carattere) {
        this.bassoSxX = bassoSxX;
        this.bassoSxY = bassoSxY;
        this.base = base - 1; 
        this.altezza = altezza - 1;
        this.carattere = carattere;
    }
    
    @Override
    public boolean contiene(double x, double y){
        return (bassoSxX <= x && x <= bassoSxX + base) && (bassoSxY <= y && y <= bassoSxY + altezza);
    }

    @Override
    public char getCarattere(){
        return this.carattere;
    }
}