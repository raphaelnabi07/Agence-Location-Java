package vehicules;

import interfaces.Maintenable;

public class Voiture extends Vehicule implements Maintenable {
    private int nombrePlaces;
    private String typeCarburant;
    private boolean boiteAutomatique;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Voiture() {
        super();
        this.nombrePlaces = 5;
        this.typeCarburant = "Essence";
        this.boiteAutomatique = false;
        System.out.println("Constructeur par défaut de Voiture appelé");
    }

    public Voiture(String immat, String marque, String modele, double tarif, int places, String carburant, boolean auto) {
        super(immat, marque, modele, tarif);
        this.nombrePlaces = places;
        this.typeCarburant = carburant;
        this.boiteAutomatique = auto;
        System.out.println("Constructeur d'initialisation de Voiture appelé");
    }

    public Voiture(Voiture v) {
        super(v);
        this.nombrePlaces = v.nombrePlaces;
        this.typeCarburant = v.typeCarburant;
        this.boiteAutomatique = v.boiteAutomatique;
        this.kmProchainEntretien = v.kmProchainEntretien;
        System.out.println("Constructeur de copie de Voiture appelé");
    }

    public int getNombrePlaces() { return nombrePlaces; }
    public void setNombrePlaces(int nombrePlaces) { this.nombrePlaces = nombrePlaces; }

    public String getTypeCarburant() { return typeCarburant; }
    public void setTypeCarburant(String typeCarburant) { this.typeCarburant = typeCarburant; }

    public boolean isBoiteAutomatique() { return boiteAutomatique; }
    public void setBoiteAutomatique(boolean boiteAutomatique) { this.boiteAutomatique = boiteAutomatique; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Voiture (%d places, %s, Boîte %s)",
                nombrePlaces, typeCarburant, boiteAutomatique ? "Auto" : "Manuelle");
    }

    @Override
    public String getCategorie() {
        return "Voiture";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        double total = tarifJournalier * nbJours;
        if (nbJours >= 7) {
            total = total * 0.90;
        }
        return total;
    }

    @Override
    public void planifierEntretien(int kmProchainEntretien) {
        this.kmProchainEntretien = kmProchainEntretien;
    }

    @Override
    public boolean necessiteEntretien() {
        return kilometrage >= kmProchainEntretien;
    }

    @Override
    public void effectuerEntretien() {
        setEtat(EtatVehicule.EN_MAINTENANCE);
        journaliser("entretien effectué à " + kilometrage + " km");
        kmProchainEntretien = kilometrage + KM_ENTRE_ENTRETIENS;
        setEtat(EtatVehicule.DISPONIBLE);
    }

    public int getKmProchainEntretien() {
        return kmProchainEntretien;
    }
}