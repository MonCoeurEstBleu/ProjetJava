
package clients;

public class Particulier extends Client {

    private boolean estAssurePlusUnAn;

    public Particulier(String nom, String prenom,
                       String numeroPermis, String telephone,
                       int anneeNaissance, boolean assurePlusUnAn) {

        super(nom, prenom, numeroPermis, telephone, anneeNaissance);

        this.estAssurePlusUnAn = assurePlusUnAn;

        System.out.println("Constructeur Particulier appelé");
    }

    public boolean isEstAssurePlusUnAn() {
        return estAssurePlusUnAn;
    }

    @Override
    public double calculerRemise() {
        return 0.05;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Assuré depuis plus d'un an : "
                + estAssurePlusUnAn;
    }
}
