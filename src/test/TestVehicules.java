package test;

import clients.Client;
import interfaces.Maintenable;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

import java.util.Scanner;

public class TestVehicules {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        titre("ÉTAPE 1 : constructeurs et saisie clavier");

        Voiture vDefaut = new Voiture();
        System.out.println(vDefaut);

        System.out.print("Marque du véhicule : ");
        String marque = sc.nextLine();
        System.out.print("Modèle du véhicule : ");
        String modele = sc.nextLine();
        Voiture v1 = new Voiture("AB-123-CD", marque, modele, 35.0, 5, "Essence", false);
        System.out.println(v1);

        v1.rouler(250);
        System.out.println("Après 250 km : " + v1);

        Voiture vCopie = new Voiture(v1);
        System.out.println("Copie : " + vCopie);

        titre("ÉTAPE 2 : encapsulation, static, equals/hashCode");

        v1.setTarifJournalier(-10);
        v1.setKilometrage(-5);
        System.out.println("Après tentatives invalides : " + v1);

        Voiture a = new Voiture("ZZ-999-ZZ", "Peugeot", "208", 30.0, 5, "Diesel", false);
        Voiture b = new Voiture("ZZ-999-ZZ", "Peugeot", "208", 30.0, 5, "Diesel", false);
        System.out.println("a == b              : " + (a == b));
        System.out.println("a.equals(b)         : " + a.equals(b));
        System.out.println("hashCode identiques : " + (a.hashCode() == b.hashCode()));

        System.out.println("Devise : " + Vehicule.DEVISE);
        System.out.println("Nombre de véhicules créés : " + Vehicule.getCompteurVehicules());

        Vehicule[] trois = {
                new Voiture("AA-001-AA", "Renault", "Clio", 35.0, 5, "Essence", false),
                new Voiture("AA-002-AA", "Citroën", "C3", 32.5, 5, "Diesel", false),
                new Voiture("AA-003-AA", "Toyota", "Yaris", 38.0, 5, "Hybride", true)
        };
        for (Vehicule v : trois) {
            System.out.println(v);
        }
        System.out.println("Nombre de véhicules créés : " + Vehicule.getCompteurVehicules());

        titre("ÉTAPE 3 : héritage et polymorphisme");

        Vehicule[] flotte = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                        true, new String[]{"WiFi", "Bar"})
        };

        for (Vehicule v : flotte) {
            System.out.println(v);
            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println("   Permis A2/A requis : " + m.necessitePermisA2OuA());
            } else if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println("   Peut transporter 1000 kg : " + u.peutTransporter(1000));
            }
        }

        titre("ÉTAPE 4 : classes abstraites et interfaces");

        System.out.println("--- Tarifs de location (3 jours / 7 jours) ---");
        for (Vehicule v : flotte) {
            System.out.printf("%-12s %-10s : 3 j = %8.2f %s | 7 j = %8.2f %s%n",
                    v.getCategorie(), v.getImmatriculation(),
                    v.calculerTarifLocation(3), Vehicule.DEVISE,
                    v.calculerTarifLocation(7), Vehicule.DEVISE);
        }

        System.out.println("--- Assurable ---");
        Vehicule voiture = flotte[0];
        System.out.println("Assurée avant souscription : " + voiture.estAssure());
        voiture.souscrireAssurance(500.0);
        System.out.println("Assurée après souscription : " + voiture.estAssure());
        System.out.printf("Prime journalière : %.2f %s%n", voiture.calculerPrimeAssurance(), Vehicule.DEVISE);

        System.out.println("--- Reservable ---");
        Client client = new Client("Dupont", "Jean", "PERMIS-001", "0601020304", 1995);
        Vehicule moto = flotte[1];
        System.out.println("Disponible avant réservation : " + moto.estDisponiblePourReservation());
        moto.reserver(client, 3);
        System.out.println("Disponible après réservation : " + moto.estDisponiblePourReservation());
        moto.libererReservation();
        System.out.println("Disponible après libération  : " + moto.estDisponiblePourReservation());

        System.out.println("--- Maintenable ---");
        flotte[2].rouler(Maintenable.KM_ENTRE_ENTRETIENS + 500);
        for (Vehicule v : flotte) {
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                if (m.necessiteEntretien()) {
                    System.out.println("Entretien nécessaire : " + v);
                    m.effectuerEntretien();
                    System.out.println("Après entretien, encore nécessaire ? " + m.necessiteEntretien());
                }
            }
        }

        sc.close();
    }

    private static void titre(String texte) {
        System.out.println();
        System.out.println("===== " + texte + " =====");
    }
}