package QuartaIC.Informatica.ElencoMultiservizio;

public class Veicolo extends RichiestaGenerica{
    private String targa;
    private String proprietario;
    private int kilometraggio;
    public Veicolo(String codiceIdentificativo, String targa, String proprietario, int kilometraggio) {
        super(codiceIdentificativo);
        this.targa = targa;
        this.proprietario = proprietario;
        this.kilometraggio = kilometraggio;
    }

    public String getTarga() {
        return targa;
    }

    public String getProprietario() {
        return proprietario;
    }

    public int getKilometraggio() {
        return kilometraggio;
    }

    @Override 
    public String toString(){
        return "[VEICOLO] " + super.toString();
    }

    @Override 
    public String prospetto(){
        return this.targa + " (Proprietario: " + this.proprietario +") - Km: " + this.kilometraggio +  "(Codice: " + super.toString() + ")";
    }
}
