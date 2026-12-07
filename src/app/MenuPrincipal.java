
package app;

import java.util.Scanner;

import clients.Client;
import clients.Particulier;
import clients.Entreprise;

import vehicules.Vehicule;
import vehicules.Voiture;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.VehiculeLuxe;

import location.AgenceLocation;
import location.ContratLocation;

/**
 * Menu principal de l'application AutoLoc Pro.
 */
public class MenuPrincipal {

    private static Scanner scanner = new Scanner(System.in);
    private static AgenceLocation agence =
            new AgenceLocation(50, 50, 100);

    public static void main(String[] args) {

        initialiserDonneesDemo();

        System.out.println("================================");
        System.out.println("       BIENVENUE AUTOLoc PRO");
        System.out.println("================================");

        int choix;

        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");

            switch (choix) {

                case 1:
                    ajouterVehicule();
                    break;

                case 2:
                    ajouterClient();
                    break;

                case 3:
                    louerVehicule();
                    break;

                case 4:
                    retournerVehicule();
                    break;

                case 5:
                    agence.afficherFlotte();
                    break;

                case 6:
                    agence.afficherVehiculesDisponibles();
                    break;

                case 7:
                    agence.afficherVehiculesAEntretenir();
                    break;

                case 8:
                    effectuerEntretien();
                    break;

                case 9:
                    agence.afficherStatistiques();
                    break;

                case 10:
                    agence.afficherCatalogueParCategorie();
                    break;

                case 0:
                    System.out.println("Merci d'avoir utilisé AutoLoc Pro !");
                    break;

                default:
                    System.out.println("Choix invalide. Réessayez.");
            }

        } while (choix != 0);

        scanner.close();
    }

    /**
     * Affiche les différentes options du menu.
     */
    private static void afficherMenu() {
        System.out.println();
        System.out.println("========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
        System.out.println("=================================");
    }

    /**
     * Initialise les données de démonstration.
     */
    private static void initialiserDonneesDemo() {

        // Clients de démonstration
        Client particulier = new Particulier(
                "Dupont", "Alice", "PERMIS001",
                "0612345678", 1998, true
        );

        Client entreprise = new Entreprise(
                "Martin", "Paul", "PERMIS002",
                "0623456789", 1985,
                "Martin Transport", "12345678901234"
        );

        agence.ajouterClient(particulier);
        agence.ajouterClient(entreprise);

        // Véhicules de démonstration
        Voiture voiture1 = new Voiture(
                "AA-111-BB", "Peugeot", "308",
                45.0, 5, "Essence", false
        );

        Voiture voiture2 = new Voiture(
                "BB-222-CC", "Renault", "Clio",
                40.0, 5, "Diesel", true
        );

        Moto moto = new Moto(
                "CC-333-DD", "Yamaha", "MT-07",
                30.0, 689
        );

        Utilitaire utilitaire = new Utilitaire(
                "DD-444-EE", "Renault", "Master",
                60.0, 12.0, 1200
        );

        VehiculeLuxe luxe = new VehiculeLuxe(
                "EE-555-FF", "Mercedes", "Classe S",
                250.0, 4, "Essence", true,
                true, new String[]{"WiFi", "Bar"}
        );

        // Un véhicule dépasse le seuil d'entretien.
        voiture1.setKilometrage(15000);

        agence.ajouterVehicule(voiture1);
        agence.ajouterVehicule(voiture2);
        agence.ajouterVehicule(moto);
        agence.ajouterVehicule(utilitaire);
        agence.ajouterVehicule(luxe);

        System.out.println("Données de démonstration chargées.");
    }

    /**
     * Ajoute un véhicule à l'agence.
     */
    private static void ajouterVehicule() {

        System.out.println("\n--- Ajouter un véhicule ---");
        System.out.println("1. Voiture");
        System.out.println("2. Moto");
        System.out.println("3. Utilitaire");
        System.out.println("4. Véhicule de luxe");

        int type = lireEntier("Type de véhicule : ");

        String immat = lireTexte("Immatriculation : ");
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDouble("Tarif journalier : ");

        Vehicule v;

        switch (type) {

            case 1:
                int places = lireEntier("Nombre de places : ");
                String carburant = lireTexte("Type de carburant : ");
                boolean auto = lireOuiNon("Boîte automatique ?");

                v = new Voiture(
                        immat, marque, modele, tarif,
                        places, carburant, auto
                );
                break;

            case 2:
                int cylindree = lireEntier("Cylindrée : ");

                v = new Moto(
                        immat, marque, modele, tarif, cylindree
                );
                break;

            case 3:
                double volume = lireDouble("Volume de chargement : ");
                double capacite = lireDouble("Capacité de charge : ");

                v = new Utilitaire(
                        immat, marque, modele, tarif,
                        volume, capacite
                );
                break;

            case 4:
                int placesLuxe = lireEntier("Nombre de places : ");
                String carburantLuxe =
                        lireTexte("Type de carburant : ");
                boolean boiteAuto =
                        lireOuiNon("Boîte automatique ?");
                boolean chauffeur =
                        lireOuiNon("Chauffeur inclus ?");

                String optionsSaisie =
                        lireTexte("Options séparées par des virgules : ");

                String[] options = optionsSaisie.split(",");

                v = new VehiculeLuxe(
                        immat, marque, modele, tarif,
                        placesLuxe, carburantLuxe,
                        boiteAuto, chauffeur, options
                );
                break;

            default:
                System.out.println("Type de véhicule invalide.");
                return;
        }

        if (agence.ajouterVehicule(v)) {
            System.out.println("Véhicule ajouté avec succès.");
        }
    }

    /**
     * Ajoute un client à l'agence.
     */
    private static void ajouterClient() {

        System.out.println("\n--- Ajouter un client ---");
        System.out.println("1. Particulier");
        System.out.println("2. Entreprise");

        int type = lireEntier("Type de client : ");

        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String permis = lireTexte("Numéro de permis : ");
        String telephone = lireTexte("Téléphone : ");
        int annee = lireEntier("Année de naissance : ");

        Client client;

        switch (type) {

            case 1:
                boolean assure =
                        lireOuiNon("Assuré depuis plus d'un an ?");

                client = new Particulier(
                        nom, prenom, permis,
                        telephone, annee, assure
                );
                break;

            case 2:
                String raisonSociale =
                        lireTexte("Raison sociale : ");
                String siret = lireTexte("SIRET : ");

                client = new Entreprise(
                        nom, prenom, permis,
                        telephone, annee,
                        raisonSociale, siret
                );
                break;

            default:
                System.out.println("Type de client invalide.");
                return;
        }

        if (agence.ajouterClient(client)) {
            System.out.println("Client ajouté avec succès.");
        }
    }

    /**
     * Crée un contrat de location.
     */
    private static void louerVehicule() {

        System.out.println("\n--- Louer un véhicule ---");

        String permis = lireTexte("Numéro de permis du client : ");
        Client client = agence.rechercherClientParPermis(permis);

        if (client == null) {
            System.out.println("Client introuvable.");
            return;
        }

        String immat = lireTexte("Immatriculation du véhicule : ");
        Vehicule vehicule =
                agence.rechercherParImmatriculation(immat);

        if (vehicule == null) {
            System.out.println("Véhicule introuvable.");
            return;
        }

        int dateDebut = lireEntier("Jour de début (1 à 365) : ");
        int duree = lireEntier("Durée en jours : ");

        ContratLocation contrat =
                agence.louerVehicule(client, vehicule, dateDebut, duree);

        if (contrat != null) {
            System.out.println("Location créée avec succès !");
            System.out.println(contrat);
        }
    }

    /**
     * Retourne un véhicule et clôture son contrat.
     */
    private static void retournerVehicule() {

        System.out.println("\n--- Retourner un véhicule ---");

        String immat =
                lireTexte("Immatriculation du véhicule : ");

        if (agence.retournerVehicule(immat)) {
            System.out.println("Véhicule retourné avec succès.");
        }
    }

    /**
     * Effectue l'entretien d'un véhicule.
     */
    private static void effectuerEntretien() {

        System.out.println("\n--- Effectuer un entretien ---");

        String immat =
                lireTexte("Immatriculation du véhicule : ");

        agence.effectuerEntretien(immat);
    }

    /**
     * Lit un entier et recommence si la saisie est invalide.
     */
    private static int lireEntier(String message) {

        while (true) {
            System.out.print(message);

            if (scanner.hasNextInt()) {
                int valeur = scanner.nextInt();
                scanner.nextLine();
                return valeur;
            }

            System.out.println("Erreur : veuillez saisir un entier.");
            scanner.nextLine();
        }
    }

    /**
     * Lit un nombre décimal.
     */
    private static double lireDouble(String message) {

        while (true) {
            System.out.print(message);

            if (scanner.hasNextDouble()) {
                double valeur = scanner.nextDouble();
                scanner.nextLine();
                return valeur;
            }

            System.out.println("Erreur : veuillez saisir un nombre.");
            scanner.nextLine();
        }
    }

    /**
     * Lit une chaîne de caractères.
     */
    private static String lireTexte(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    /**
     * Lit une réponse oui/non.
     */
    private static boolean lireOuiNon(String message) {

        while (true) {
            System.out.print(message + " (oui/non) : ");
            String reponse = scanner.nextLine();

            if (reponse.equalsIgnoreCase("oui")) {
                return true;
            }

            if (reponse.equalsIgnoreCase("non")) {
                return false;
            }

            System.out.println("Répondez par oui ou non.");
        }
    }
}
