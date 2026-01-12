package Esercizi12Gen;

public class ZuccamonEvolvibile extends Zuccamon {
    protected String formaEvoluta;
    protected int esperienza;
    protected boolean evoluto;
    public ZuccamonEvolvibile(String nome, Elemento elemento, int puntiVita, int attacco, String formaEvoluta) {
        super(nome, elemento, puntiVita, attacco);
        this.formaEvoluta = formaEvoluta;
        this.esperienza = 0;
        this.evoluto = false;
    }
    
    public void guadagnaEsperienza(int exp) {
        this.esperienza += exp;
        if (this.esperienza >= 50) {
            evolvi();
        }
    }

    public void evolvi() {
        this.nome = this.formaEvoluta;
        this.puntiVita += 20;
        this.attacco += 10;
        this.evoluto = true;
    }

    
}
