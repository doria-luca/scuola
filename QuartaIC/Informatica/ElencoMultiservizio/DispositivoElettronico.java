package QuartaIC.Informatica.ElencoMultiservizio;

public class DispositivoElettronico extends RichiestaGenerica{
    private String modello;
    private String tipoGuasto;
    public DispositivoElettronico(String codiceIdentificativo, String modello, String tipoGuasto) {
        super(codiceIdentificativo);
        this.modello = modello;
        this.tipoGuasto = tipoGuasto;
    }

    public String getModello() {
        return modello;
    }

    public String getTipoGuasto() {
        return tipoGuasto;
    }

    @Override 
    public String toString(){
        return "[DISPOSITIVO ELETTRONICO] " + super.toString();
    }

    @Override 
    public String prospetto(){
        return this.modello + " - Guasto: " + this.tipoGuasto + "(Codice: " + super.toString() + ")";
    }
}
