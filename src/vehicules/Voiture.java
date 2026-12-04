package vehicules;

public class Voiture extends Vehicule {

    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;

    public Voiture(String immat, String marque, String modele,
                   double tarif, int places, String carburant,
                   boolean auto) {

        super(immat, marque, modele, tarif);

        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;

        System.out.println("Constructeur Voiture appelé");
    }

    public int getNombrePlaces() {
        return nombrePlaces;
    }

    public String getTypeCarburant() {
        return typeCarburant;
    }

    public boolean isBoiteAutomatique() {
        return boiteAutomatique;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Places : " + nombrePlaces
                + " | Carburant : " + typeCarburant
                + " | Automatique : " + boiteAutomatique;
    }
}
