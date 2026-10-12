package QuartaIC.Informatica.ElencoMultiservizio;

public class RichiestaGenerica implements  MeccanismoDiElaborazionePrioritaria{
    private String codiceIdentificativo;

    public RichiestaGenerica(String codiceIdentificativo) {
        this.codiceIdentificativo = codiceIdentificativo;
    }

    public String getCodiceIdentificativo() {
        return codiceIdentificativo;
    }
    
    @Override 
    public String toString(){
        return "{" + this.codiceIdentificativo + "}";
    }

    @Override 
    public String prospetto(){
        return this.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof RichiestaGenerica)) return false;

        RichiestaGenerica other = (RichiestaGenerica) obj;

        return this.codiceIdentificativo.equals(other.codiceIdentificativo);
    }
}
