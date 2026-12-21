package QuartaIC.TPSIT.DigitalAgency;

import java.util.ArrayList;
import java.util.List;

public class Agenzia {
    private List<Campagna> campagne;

    public Agenzia(int numCampagne) {
        campagne = new ArrayList<>();
        for (int i = 0; i < numCampagne; i++) {
            double budget = 5000 + Math.random() * 15000;
            Campagna c = new Campagna(i + 1, "Cliente " + (i + 1), budget);
            campagne.add(c);
        }
    }

    public Campagna getCampagnaCasuale() {
        int indice = (int) (Math.random() * campagne.size());
        return campagne.get(indice);
    }

    public List<Campagna> getCampagne() {
        return campagne;
    }
}
