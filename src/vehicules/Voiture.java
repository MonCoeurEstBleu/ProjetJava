package vehicules;

import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable {

    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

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


    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    /**
     * Tarif : tarif x nbJours, -10% si nbJours >= 7.
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            System.out.println("Erreur : nombre de jours invalide.");
            return 0.0;
        }
        double total = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            total *= 0.90;
        }
        return total;
    }

    @Override
    public String getCategorie() {
        return "Voiture";
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        this.etat = EtatVehicule.EN_MAINTENANCE;
        journaliser("entretien effectué à " + kilometrage + " km");
        this.kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        this.etat = EtatVehicule.DISPONIBLE;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Places : " + nombrePlaces
                + " | Carburant : " + typeCarburant
                + " | Automatique : " + boiteAutomatique;
    }
}
