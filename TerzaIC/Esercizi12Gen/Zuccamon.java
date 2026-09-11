package Esercizi12Gen;

public class Zuccamon {
    protected String nome;
    protected Elemento elemento;
    protected int puntiVita;
    protected int attacco;
    public Zuccamon(String nome, Elemento elemento, int puntiVita, int attacco) {
        this.nome = nome;
        this.elemento = elemento;
        this.puntiVita = puntiVita;
        this.attacco = attacco;
    }
    
    public void attacca(Zuccamon bersaglio) {
        double efficacia = this.elemento.calcolaEfficacia(bersaglio.elemento);
        if (efficacia == 2.0) {
            System.out.println("È super efficace!");
        } else if (efficacia == 0.5) {
            System.out.println("Non è molto efficace...");
        } else if (efficacia == 0.0) {
            System.out.println("Non ha effetto.");
        }
        int danno = (int)(this.attacco * efficacia);
        bersaglio.riceviDanno(danno);
    }

    public void riceviDanno(int danno) {
        this.puntiVita -= danno;
        if (this.puntiVita < 0) {
            this.puntiVita = 0;
        }
    }

    public boolean isVivo(){
        return this.puntiVita > 0;
    }

    @Override
    public String toString() {
        return String.format("Nome: " + this.nome + ", Elemento: " + this.elemento + ", Punti Vita: " + this.puntiVita + ", Attacco: " + this.attacco);
    }
}
