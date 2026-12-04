package vehicules;

import interfaces.Maintenable;

public class Utilitaire extends Vehicule implements Maintenable {
    private double volumeChargement;
    private double capaciteCharge;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Utilitaire() {
        super();
        this.volumeChargement = 0.0;
        this.capaciteCharge = 0.0;
        System.out.println("Constructeur par défaut d'Utilitaire appelé");
    }

    public Utilitaire(String immat, String marque, String modele, double tarif, double volume, double capacite) {
        super(immat, marque, modele, tarif);
        this.volumeChargement = volume;
        this.capaciteCharge = capacite;
        System.out.println("Constructeur d'initialisation d'Utilitaire appelé");
    }

    public Utilitaire(Utilitaire u) {
        super(u);
        this.volumeChargement = u.volumeChargement;
        this.capaciteCharge = u.capaciteCharge;
        this.kmProchainEntretien = u.kmProchainEntretien;
        System.out.println("Constructeur de copie d'Utilitaire appelé");
    }

    public boolean peutTransporter(double poidsKg) {
        return poidsKg <= capaciteCharge;
    }

    public double getVolumeChargement() { return volumeChargement; }
    public void setVolumeChargement(double volumeChargement) { this.volumeChargement = volumeChargement; }

    public double getCapaciteCharge() { return capaciteCharge; }
    public void setCapaciteCharge(double capaciteCharge) { this.capaciteCharge = capaciteCharge; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Utilitaire (%.1f m3, max %.0f kg)",
                volumeChargement, capaciteCharge);
    }

    @Override
    public String getCategorie() {
        return "Utilitaire";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        return (tarifJournalier * nbJours) + 20.0;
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