package vehicules;

public class Moto extends Vehicule {

    private int cylindree;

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

    @Override
    public String toString() {
        return super.toString()
                + " | Cylindrée : " + cylindree + " cm3";
    }
}
