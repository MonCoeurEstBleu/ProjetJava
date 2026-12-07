package vehicules;

import clients.Client;
import interfaces.Assurable;
import interfaces.Reservable;

import java.util.Objects;

/**
 * Représente un véhicule de l'agence AutoLoc Pro (classe abstraite).
 */
public abstract class Vehicule implements Assurable, Reservable {

    // Attributs protégés

    protected String immatriculation;
    protected String marque;
    protected String modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;

    // Assurance
    private boolean assure;
    private double franchise;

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
        this.etat = EtatVehicule.DISPONIBLE;
        this.assure = false;
        this.franchise = 0.0;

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
        this.etat = EtatVehicule.DISPONIBLE;
        this.assure = false;
        this.franchise = 0.0;

        compteurVehicules++;
        System.out.println("Constructeur d'initialisation appelé");
    }

    /**
     * Constructeur de copie (protégé : la classe est abstraite).
     */
    protected Vehicule(Vehicule v) {
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        this.etat = v.etat;
        this.assure = v.assure;
        this.franchise = v.franchise;

        compteurVehicules++;
        System.out.println("Constructeur de copie appelé");
    }

    // METHODES ABSTRAITES

    /**
     * Calcule le tarif de location (hors remise client).
     *
     * @param nbJours nombre de jours de location (doit être positif)
     * @return le tarif en euros
     */
    public abstract double calculerTarifLocation(int nbJours);

    /**
     * @return le nom de la catégorie du véhicule
     */
    public abstract String getCategorie();

    // METHODE CONCRETE PROTEGEE

    /**
     * Log uniforme sur la console.
     *
     * @param action description de l'action effectuée
     */
    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " "
                + immatriculation + " : " + action);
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

    public EtatVehicule getEtat() {
        return etat;
    }

    public double getFranchise() {
        return franchise;
    }

    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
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

    public void setEtat(EtatVehicule etat) {
        if (etat != null) {
            this.etat = etat;
        } else {
            System.out.println("Erreur : état invalide.");
        }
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

    // ASSURABLE

    @Override
    public double calculerPrimeAssurance() {
        return TAUX_BASE_ASSURANCE * tarifJournalier;
    }

    @Override
    public boolean estAssure() {
        return assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        if (montantFranchise < 0) {
            System.out.println("Erreur : franchise négative interdite.");
            return;
        }
        this.franchise = montantFranchise;
        this.assure = true;
    }

    // RESERVABLE

    @Override
    public boolean estDisponiblePourReservation() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    @Override
    public void reserver(Client client, int dureeJours) {
        if (!estDisponiblePourReservation()) {
            System.out.println("Erreur : le véhicule " + immatriculation
                    + " ne peut pas être loué (" + etat + ").");
            return;
        }
        this.etat = EtatVehicule.LOUE;
        journaliser("réservé pour " + dureeJours + " jour(s)");
    }

    @Override
    public void libererReservation() {
        this.etat = EtatVehicule.DISPONIBLE;
        journaliser("réservation libérée");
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
                etat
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