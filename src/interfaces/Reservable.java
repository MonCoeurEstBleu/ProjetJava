package interfaces;

import clients.Client;

/** Capacité d'un objet à être réservé. */
public interface Reservable {
    boolean estDisponiblePourReservation();
    void reserver(Client client, int dureeJours);
    void libererReservation();
}