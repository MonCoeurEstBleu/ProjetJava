package location;

import clients.Client;
import vehicules.Vehicule;

import java.util.Objects;

/**
 * Contrat de location reliant un client, un véhicule et une période.
 */
public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    /**
     * Crée un contrat et réserve le véhicule.
     * La disponibilité est vérifiée au préalable par l'agence.
     *
     * @param c          le client
     * @param v          le véhicule loué
     * @param dateDebut  numéro de jour de début (1 à 365)
     * @param dureeJours durée en jours
     */
    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;

        v.reserver(c, dureeJours);
    }

    public Client getClient() {
        return client;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public boolean isCloture() {
        return cloture;
    }

    /**
     * Calcule le montant total du contrat, remise du client incluse.
     *
     * @return le montant en euros
     */
    public double calculerMontantTotal() {
        return vehicule.calculerTarifLocation(dureeJours) * (1 - client.calculerRemise());
    }

    /**
     * Clôture le contrat et libère le véhicule.
     */
    public void cloturerContrat() {
        if (cloture) {
            System.out.println("Erreur : contrat déjà clôturé.");
            return;
        }
        this.cloture = true;
        vehicule.libererReservation();
    }

    @Override
    public String toString() {
        return String.format("Contrat{client=%s %s, vehicule=%s, debut=jour %d, duree=%d j, montant=%.2f %s, %s}",
                client.getPrenom(), client.getNom(),
                vehicule.getImmatriculation(),
                dateDebut, dureeJours,
                calculerMontantTotal(), Vehicule.DEVISE,
                cloture ? "CLOTURE" : "EN COURS");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContratLocation autre = (ContratLocation) obj;
        return dateDebut == autre.dateDebut
                && Objects.equals(client, autre.client)
                && Objects.equals(vehicule, autre.vehicule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(client, vehicule, dateDebut);
    }
}