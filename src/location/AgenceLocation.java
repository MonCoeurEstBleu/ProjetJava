package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.EtatVehicule;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

/**
 * Classe de gestion centrale de l'agence AutoLoc Pro.
 */
public class AgenceLocation {

    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules;
    private int nbClients;
    private int nbContrats;

    /**
     * @param capV  capacité maximale de la flotte
     * @param capC  capacité maximale de clients
     * @param capCo capacité maximale de contrats
     */
    public AgenceLocation(int capV, int capC, int capCo) {
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    /**
     * Ajoute un véhicule (refus si doublon d'immatriculation ou flotte pleine).
     *
     * @param v le véhicule
     * @return true si l'ajout a réussi
     */
    public boolean ajouterVehicule(Vehicule v) {
        if (v == null) {
            return false;
        }
        if (rechercherParImmatriculation(v.getImmatriculation()) != null) {
            System.out.println("Refus : immatriculation déjà enregistrée.");
            return false;
        }
        if (nbVehicules >= flotte.length) {
            System.out.println("Refus : flotte pleine.");
            return false;
        }
        flotte[nbVehicules++] = v;
        return true;
    }

    /**
     * Ajoute un client (refus si doublon de numéro de permis ou tableau plein).
     *
     * @param c le client
     * @return true si l'ajout a réussi
     */
    public boolean ajouterClient(Client c) {
        if (c == null) {
            return false;
        }
        if (rechercherClientParPermis(c.getNumeroPermis()) != null) {
            System.out.println("Refus : numéro de permis déjà enregistré.");
            return false;
        }
        if (nbClients >= clients.length) {
            System.out.println("Refus : nombre maximal de clients atteint.");
            return false;
        }
        clients[nbClients++] = c;
        return true;
    }

    /**
     * @param immat immatriculation recherchée
     * @return le véhicule, ou null s'il n'existe pas
     */
    public Vehicule rechercherParImmatriculation(String immat) {
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getImmatriculation().equalsIgnoreCase(immat)) {
                return flotte[i];
            }
        }
        return null;
    }

    /**
     * @param numeroPermis numéro de permis recherché
     * @return le client, ou null s'il n'existe pas
     */
    public Client rechercherClientParPermis(String numeroPermis) {
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumeroPermis().equalsIgnoreCase(numeroPermis)) {
                return clients[i];
            }
        }
        return null;
    }

    /**
     * Affiche tous les véhicules (toString polymorphe).
     */
    public void afficherFlotte() {
        if (nbVehicules == 0) {
            System.out.println("Aucun véhicule.");
            return;
        }
        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(flotte[i]);
        }
    }

    /**
     * Affiche les véhicules à l'état DISPONIBLE.
     */
    public void afficherVehiculesDisponibles() {
        boolean trouve = false;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].isDisponible()) {
                System.out.println(flotte[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun véhicule disponible.");
        }
    }

    /**
     * Crée un contrat si le véhicule est disponible.
     *
     * @param c         le client
     * @param v         le véhicule
     * @param dateDebut jour de début (1 à 365)
     * @param duree     durée en jours (positive)
     * @return le contrat créé, ou null en cas de refus
     */
    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree) {
        if (c == null || v == null) {
            System.out.println("Refus : client ou véhicule invalide.");
            return null;
        }
        if (dateDebut < 1 || dateDebut > 365 || duree <= 0) {
            System.out.println("Refus : date (1 à 365) ou durée invalide.");
            return null;
        }
        if (!v.estDisponiblePourReservation()) {
            System.out.println("Refus : le véhicule " + v.getImmatriculation()
                    + " n'est pas disponible (" + v.getEtat() + ").");
            return null;
        }
        if (nbContrats >= contrats.length) {
            System.out.println("Refus : nombre maximal de contrats atteint.");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats++] = contrat;
        return contrat;
    }

    /**
     * Clôture le contrat en cours du véhicule.
     *
     * @param immat immatriculation du véhicule
     * @return true si un contrat en cours a été clôturé
     */
    public boolean retournerVehicule(String immat) {
        for (int i = 0; i < nbContrats; i++) {
            ContratLocation ct = contrats[i];
            if (!ct.isCloture()
                    && ct.getVehicule().getImmatriculation().equalsIgnoreCase(immat)) {
                ct.cloturerContrat();
                return true;
            }
        }
        System.out.println("Aucun contrat en cours pour " + immat + ".");
        return false;
    }

    /**
     * Affiche les véhicules Maintenable dont l'entretien est nécessaire.
     */
    public void afficherVehiculesAEntretenir() {
        boolean trouve = false;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof Maintenable
                    && ((Maintenable) flotte[i]).necessiteEntretien()) {
                System.out.println(flotte[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("Aucun véhicule à entretenir.");
        }
    }

    /**
     * Effectue l'entretien d'un véhicule Maintenable (refusé s'il est loué).
     *
     * @param immat immatriculation du véhicule
     * @return true si l'entretien a été effectué
     */
    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);
        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return false;
        }
        if (!(v instanceof Maintenable)) {
            System.out.println("Ce véhicule n'est pas maintenable.");
            return false;
        }
        if (v.getEtat() == EtatVehicule.LOUE) {
            System.out.println("Refus : véhicule actuellement loué.");
            return false;
        }
        ((Maintenable) v).effectuerEntretien();
        return true;
    }

    /**
     * Affiche chiffre d'affaires, taux d'occupation et véhicules à réviser.
     */
    public void afficherStatistiques() {
        double ca = 0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].isCloture()) {
                ca += contrats[i].calculerMontantTotal();
            }
        }

        int loues = 0;
        int aReviser = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                loues++;
            }
            if (flotte[i] instanceof Maintenable
                    && ((Maintenable) flotte[i]).necessiteEntretien()) {
                aReviser++;
            }
        }
        double taux = nbVehicules == 0 ? 0 : 100.0 * loues / nbVehicules;

        System.out.printf("Chiffre d'affaires (contrats clôturés) : %.2f %s%n", ca, Vehicule.DEVISE);
        System.out.printf("Taux d'occupation : %.1f %% (%d/%d)%n", taux, loues, nbVehicules);
        System.out.println("Véhicules à réviser : " + aReviser);
    }

    /**
     * Compte les véhicules par sous-type avec instanceof.
     */
    public void compterVehiculesParCategorie() {
        int nbVoitures = 0;
        int nbMotos = 0;
        int nbUtilitaires = 0;
        int nbLuxe = 0;

        for (int i = 0; i < nbVehicules; i++) {
            Vehicule v = flotte[i];
            if (v instanceof VehiculeLuxe) {
                nbLuxe++;
            } else if (v instanceof Voiture) {
                nbVoitures++;
            } else if (v instanceof Moto) {
                nbMotos++;
            } else if (v instanceof Utilitaire) {
                nbUtilitaires++;
            }
        }
        System.out.println("Voitures : " + nbVoitures);
        System.out.println("Motos : " + nbMotos);
        System.out.println("Utilitaires : " + nbUtilitaires);
        System.out.println("Véhicules de luxe : " + nbLuxe);
    }

    /**
     * Affiche les véhicules regroupés selon getCategorie().
     */
    public void afficherCatalogueParCategorie() {
        String[] vues = new String[nbVehicules];
        int nbVues = 0;

        for (int i = 0; i < nbVehicules; i++) {
            String cat = flotte[i].getCategorie();
            boolean dejaVue = false;
            for (int j = 0; j < nbVues; j++) {
                if (vues[j].equals(cat)) {
                    dejaVue = true;
                    break;
                }
            }
            if (dejaVue) {
                continue;
            }
            vues[nbVues++] = cat;

            System.out.println("--- " + cat + " ---");
            for (int k = 0; k < nbVehicules; k++) {
                if (flotte[k].getCategorie().equals(cat)) {
                    System.out.println("  " + flotte[k]);
                }
            }
        }
    }

    /**
     * Liste les contrats d'un client.
     *
     * @param numeroPermis numéro de permis du client
     */
    public void afficherHistoriqueClient(String numeroPermis) {
        Client c = rechercherClientParPermis(numeroPermis);
        if (c == null) {
            System.out.println("Client introuvable.");
            return;
        }
        System.out.println("Historique de " + c.getPrenom() + " " + c.getNom() + " :");
        boolean trouve = false;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().getNumeroPermis().equals(numeroPermis)) {
                System.out.println("  " + contrats[i]);
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println("  Aucun contrat.");
        }
    }
}