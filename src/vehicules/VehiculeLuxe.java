package vehicules;

import java.util.Arrays;

public class VehiculeLuxe extends Voiture {
    private boolean chauffeurInclus;
    private String[] options;

    public VehiculeLuxe() {
        super();
        this.chauffeurInclus = false;
        this.options = new String[0];
        System.out.println("Constructeur par défaut de VehiculeLuxe appelé");
    }

    public VehiculeLuxe(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto, boolean chauffeur, String[] options) {
        super(immat, marque, modele, tarif, places, carburant, auto);
        this.chauffeurInclus = chauffeur;
        if (options != null) {
            this.options = Arrays.copyOf(options, options.length);
        } else {
            this.options = new String[0];
        }
        System.out.println("Constructeur d'initialisation de VehiculeLuxe appelé");
    }

    public VehiculeLuxe(VehiculeLuxe vl) {
        super(vl);
        this.chauffeurInclus = vl.chauffeurInclus;
        if (vl.options != null) {
            this.options = Arrays.copyOf(vl.options, vl.options.length);
        } else {
            this.options = new String[0];
        }
        System.out.println("Constructeur de copie de VehiculeLuxe appelé");
    }

    public boolean isChauffeurInclus() {
        return chauffeurInclus;
    }

    public void setChauffeurInclus(boolean chauffeurInclus) {
        this.chauffeurInclus = chauffeurInclus;
    }

    public String[] getOptions() {
        return Arrays.copyOf(this.options, this.options.length);
    }

    public void setOptions(String[] options) {
        if (options != null) {
            this.options = Arrays.copyOf(options, options.length);
        } else {
            this.options = new String[0];
        }
    }

    @Override
    public String toString() {
        String chauffeur = chauffeurInclus ? "Oui" : "Non";
        return super.toString() + String.format(" | Luxe (Chauffeur : %s, Options : %s)",
                chauffeur, Arrays.toString(options));
    }

    @Override
    public String getCategorie() {
        return "VehiculeLuxe";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = super.calculerTarifLocation(nbJours) * 1.5;
        if (chauffeurInclus) {
            total = total + (80.0 * nbJours);
        }
        return total;
    }
}