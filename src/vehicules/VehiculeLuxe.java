
package vehicules;

import java.util.Arrays;

public class VehiculeLuxe extends Voiture {

    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe(String immat, String marque, String modele,
                        double tarif, int places, String carburant,
                        boolean auto, boolean chauffeur,
                        String[] options) {

        super(immat, marque, modele, tarif, places, carburant, auto);

        this.chauffeurInclus = chauffeur;
        this.options = options;

        System.out.println("Constructeur VehiculeLuxe appelé");
    }

    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    public String[] getOptions() {
        return Arrays.copyOf(options, options.length);
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Chauffeur inclus : " + chauffeurInclus
                + " | Options : " + Arrays.toString(options);
    }
}
