package vehicules;

import interfaces.Maintenable;

public class Moto extends Vehicule implements Maintenable {
    private int cylindree;
    private int kmProchainEntretien = KM_ENTRE_ENTRETIENS;

    public Moto() {
        super();
        this.cylindree = 125;
        System.out.println("Constructeur par défaut de Moto appelé");
    }

    public Moto(String immat, String marque, String modele, double tarif, int cylindree) {
        super(immat, marque, modele, tarif);
        this.cylindree = cylindree;
        System.out.println("Constructeur d'initialisation de Moto appelé");
    }

    public Moto(Moto m) {
        super(m);
        this.cylindree = m.cylindree;
        this.kmProchainEntretien = m.kmProchainEntretien;
        System.out.println("Constructeur de copie de Moto appelé");
    }

    public boolean necessitePermisA2OuA() {
        return cylindree > 125;
    }

    public int getCylindree() { return cylindree; }
    public void setCylindree(int cylindree) { this.cylindree = cylindree; }

    @Override
    public String toString() {
        return super.toString() + String.format(" | Moto (%d cm3)", cylindree);
    }

    @Override
    public String getCategorie() {
        return "Moto";
    }

    @Override
    public double calculerTarifLocation(int nbJours) {
        return tarifJournalier * nbJours;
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