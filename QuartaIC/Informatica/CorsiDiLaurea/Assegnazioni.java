package QuartaIC.Informatica.CorsiDiLaurea;

import QuartaIC.Informatica.Liste.List;

public class Assegnazioni {
    private List<Tesi> tesi;
    private List<Studente> laureandi;
    public Assegnazioni() {
        this.tesi = new List<>();
        this.laureandi = new List<>();
    }

    public List<Tesi> getTesi() {
        return tesi;
    }

    public List<Studente> getLaureandi() {
        return laureandi;
    }

    public void setTesi(List<Tesi> tesi) {
        this.tesi = tesi;
    }

    public void setLaureandi(List<Studente> laureandi) {
        this.laureandi = laureandi;
    }

    public void aggiungiTesi(String titoloTesi){
        tesi.add(new Tesi(titoloTesi));
    }

    public void aggiungiStudente(String nomeStudente, String titoloTesi){
        Tesi t = new Tesi(titoloTesi);
        laureandi.add(new Studente(nomeStudente, t));
        if (!trovaTesi(titoloTesi)) tesi.add(t);
    }

    public void laureato(String nomeStudente){
        
    }

    public boolean trovaTesi (String titoloTesi){
        for (Tesi x : tesi) {
            if (titoloTesi.equals(x.getTitolo())) return true;
        }
        return false;
    }

    public boolean trovaLaureando(String nomeStudente){
        for (Studente x: laureandi) {
            if (nomeStudente.equals(x.getNome())) return true;
        }
        return false;
    }
}