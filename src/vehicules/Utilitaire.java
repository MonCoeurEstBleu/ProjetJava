
package vehicules;

public class Utilitaire extends Vehicule {

    private double volumeChargement;
    private double capaciteCharge;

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

    @Override
    public String toString() {
        return super.toString()
                + " | Volume : " + volumeChargement + " m3"
                + " | Capacité : " + capaciteCharge + " kg";
    }
}
