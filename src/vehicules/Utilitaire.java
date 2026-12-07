
package vehicules;

import interfaces.Maintenable;


public class Utilitaire extends Vehicule implements Maintenable {

    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Utilitaire(String immat, String marque, String modele,
                      double tarif, double volume, double capacite) {

        super(immat, marque, modele, tarif);

        this.volumeChargement = volume;
        this.capaciteCharge = capacite;

        System.out.println("Constructeur Utilitaire appelé");
    }

    public double getVolumeChargement() {
        return volumeChargement;
    }

    public double getCapaciteCharge() {
        return capaciteCharge;
    }

    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge && poidsKg >= 0;
    }

    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    /**
     * Tarif : tarif x nbJours + 20 EUR de frais fixes.
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            System.out.println("Erreur : nombre de jours invalide.");
            return 0.0;
        }
        return tarifJournalier * nbJours + 20.0;
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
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
                + " | Volume : " + volumeChargement + " m3"
                + " | Capacité : " + capaciteCharge + " kg";
    }
}
