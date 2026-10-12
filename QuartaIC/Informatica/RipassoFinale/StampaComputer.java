package QuartaIC.Informatica.RipassoFinale;

public class StampaComputer implements Elaboratore<Computer>{
    public StampaComputer() {
    }

    @Override
    public void elabora(Computer elemento) {
        elemento.accendi();
    }
}
