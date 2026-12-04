
package vehicules;

import java.util.Objects;

/**
 * Représente un véhicule de l'agence AutoLoc Pro.
 */
public class Vehicule {

    // Attributs protégés

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected boolean disponible;

    // Attributs statiques
    private static int compteurVehicules = 0;
    public static final String DEVISE = "EUR";

    /**
     * Constructeur par défaut.
     */
    public Vehicule() {
        this.immatriculation = "N/A";
        this.marque = "N/A";
        this.modele = "N/A";
        this.kilometrage = 0;
        this.tarifJournalier = 0.0;
        this.disponible = true;

        compteurVehicules++;
        System.out.println("Constructeur par défaut appelé");
    }

    /**
     * Constructeur d'initialisation.
     */
    public Vehicule(String immat, String marque,
                    String modele, double tarif) {

        this.immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        this.kilometrage = 0;
        this.tarifJournalier = tarif >= 0 ? tarif : 0.0;
        this.disponible = true;

        compteurVehicules++;
        System.out.println("Constructeur d'initialisation appelé");
    }

    /**
     * Constructeur de copie.
     */
    public Vehicule(Vehicule v) {
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        this.disponible = v.disponible;

        compteurVehicules++;
        System.out.println("Constructeur de copie appelé");
    }

    // GETTERS

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public String getModele() {
        return modele;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public double getTarifJournalier() {
        return tarifJournalier;
    }

    public boolean isDisponible() {
        return disponible;
    }

    // SETTERS

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage >= 0) {
            this.kilometrage = kilometrage;
        } else {
            System.out.println("Erreur : kilométrage négatif interdit.");
        }
    }

    public void setTarifJournalier(double tarifJournalier) {
        if (tarifJournalier >= 0) {
            this.tarifJournalier = tarifJournalier;
        } else {
            System.out.println("Erreur : tarif négatif interdit.");
        }
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    // COMPTEUR STATIQUE

    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    // METHODES D'INSTANCE

    public void rouler(int km) {
        if (km >= 0) {
            this.kilometrage += km;
        } else {
            System.out.println("Erreur : distance négative.");
        }
    }

    public void afficherInfos() {
        System.out.println(this);
    }

    // TOSTRING

    @Override
    public String toString() {
        return String.format(
                "[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation,
                marque,
                modele,
                kilometrage,
                tarifJournalier,
                DEVISE,
                disponible ? "DISPONIBLE" : "INDISPONIBLE"
        );
    }

    // EQUALS

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Vehicule autre = (Vehicule) obj;

        return Objects.equals(
                this.immatriculation,
                autre.immatriculation
        );
    }

    // HASHCODE

    @Override
    public int hashCode() {
        return Objects.hash(immatriculation);
    }
}
