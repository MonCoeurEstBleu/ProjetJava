package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {

    private int cylindree;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Moto(String immat, String marque, String modele,
                double tarif, int cylindree) {

        super(immat, marque, modele, tarif);

        this.cylindree = cylindree;

        System.out.println("Constructeur Moto appelé");
    }

    public int getCylindree() {
        return cylindree;
    }

    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }


    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }

    /**
     * Tarif : tarif x nbJours (pas de remise).
     */
    @Override
    public double calculerTarifLocation(int nbJours) {
        if (nbJours <= 0) {
            System.out.println("Erreur : nombre de jours invalide.");
            return 0.0;
        }
        return tarifJournalier * nbJours;
    }

    @Override
    public String getCategorie() {
        return "Moto";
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
                + " | Cylindrée : " + cylindree + " cm3";
    }
}
