
package clients;

import java.util.Objects;

/**
 * Représente un client de l'agence AutoLoc Pro.
 */
public class Client {

    // Attributs privés
    private String nom;
    private String prenom;
    private String numeroPermis;
    private String telephone;
    private int anneeNaissance;

    // Compteur statique
    private static int compteurClients = 0;

    /**
     * Constructeur par défaut.
     */
    public Client() {
        this.nom = "N/A";
        this.prenom = "N/A";
        this.numeroPermis = "N/A";
        this.telephone = "N/A";
        this.anneeNaissance = 2000;

        compteurClients++;
        System.out.println("Constructeur Client par défaut appelé");
    }

    /**
     * Constructeur d'initialisation.
     */
    public Client(String nom, String prenom,
                  String numeroPermis, String telephone,
                  int anneeNaissance) {

        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;

        compteurClients++;
        System.out.println("Constructeur Client d'initialisation appelé");
    }

    /**
     * Constructeur de copie.
     */
    public Client(Client c) {
        this.nom = c.nom;
        this.prenom = c.prenom;
        this.numeroPermis = c.numeroPermis;
        this.telephone = c.telephone;
        this.anneeNaissance = c.anneeNaissance;

        compteurClients++;
        System.out.println("Constructeur Client de copie appelé");
    }

    // GETTERS

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getNumeroPermis() {
        return numeroPermis;
    }

    public String getTelephone() {
        return telephone;
    }

    public int getAnneeNaissance() {
        return anneeNaissance;
    }

    // SETTERS

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    public void setAnneeNaissance(int anneeNaissance) {
        if (anneeNaissance > 0) {
            this.anneeNaissance = anneeNaissance;
        } else {
            System.out.println("Erreur : année de naissance invalide.");
        }
    }

    // COMPTEUR STATIQUE

    public static int getCompteurClients() {
        return compteurClients;
    }

    // CALCUL AGE

    public int calculerAge(int anneeCourante) {
        return anneeCourante - anneeNaissance;
    }

    // TOSTRING

    @Override
    public String toString() {
        return String.format(
                "Client{nom='%s', prenom='%s', permis='%s', telephone='%s', naissance=%d}",
                nom,
                prenom,
                numeroPermis,
                telephone,
                anneeNaissance
        );
    }

    // EQUALS

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Client autre = (Client) obj;

        return Objects.equals(
                this.numeroPermis,
                autre.numeroPermis
        );
    }

    // HASHCODE

    @Override
    public int hashCode() {
        return Objects.hash(numeroPermis);
    }

    public double calculerRemise() {
        return 0.0;
    }
}
