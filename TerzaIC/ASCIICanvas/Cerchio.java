package TerzaIC.ASCIICanvas;

public class Cerchio implements Forma {
    private double centroX;
    private double centroY;
    private double raggio;
    private char carattere;
    public Cerchio(double centroX, double centroY, double raggio, char carattere) {
        this.centroX = centroX;
        this.centroY = centroY;
        this.raggio = raggio;
        this.carattere = carattere;
    }
    
    @Override
    public boolean contiene(double x, double y){
        return Math.pow(x - centroX, 2.0) + Math.pow(y - centroY, 2) <= Math.pow(raggio, 2);
    }
    @Override
    public char getCarattere(){
        return this.carattere;
    }
}