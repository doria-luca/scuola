package TerzaIC.ASCIICanvas;

public class ASCIICanvas {
    private Forma[] forme;
    private int numeroForme;
    private int larghezza;
    private int altezza;
    private char[][] video;
    public ASCIICanvas(int larghezza, int altezza) {
        this.forme = new Forma[12];
        this.numeroForme = 0;
        this.video = creaMatrice(larghezza, altezza);
    }

    public char[][] creaMatrice(int larghezza, int altezza){
        char[][] matrice = new char[altezza][larghezza];
        for (int i = 0; i < matrice.length; i++) {
            for (int j = 0; j < matrice[i].length; j++) {
                matrice[i][j] = ' ';
            }
        }
        return matrice;
    }

    public void aggiungiForma(Forma f) {
        forme[numeroForme++] = f;
    }

    public void rimuoviForma(int indice) {
        if (!(indice >= 0 && indice < numeroForme)){
            System.out.println("Impossibile rimuovere");
        }
        else {
            forme[indice] = null;
            for (int i = 0; i < forme.length - 1; i++) {
                if (forme[i] == null && forme[i + 1] != null){
                    Forma cambio = forme[i + 1];
                    forme[i + 1] = forme[i];
                    forme[i] = cambio;
                }
            }
            numeroForme--;
        }

    }

    public void disegna() {
        for (int i = 0; i < forme.length; i++) {
            if (forme[i] != null){
                for (int j = 0; j < video.length; j++) {
                    for (int j2 = 0; j2 < video[j].length; j2++) {
                        if (forme[i].contiene(j2, j)){
                            video[j][j2] = forme[i].getCarattere();
                        }
                    }
                }
            }
        }   
    }

    public void stampaVideo(){
        for (int i = 0; i < video.length; i++) {
            for (int j = 0; j < video[i].length; j++) {
                System.out.print(video[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Cerchio f1 = new Cerchio(10, 10, 7, '#');
        Rettangolo f2 = new Rettangolo(10, 10, 5, 2, '?');
        ASCIICanvas a = new ASCIICanvas(50, 50);
        a.aggiungiForma(f1);
        a.aggiungiForma(f2);
        a.disegna();
        a.stampaVideo();
    }
}