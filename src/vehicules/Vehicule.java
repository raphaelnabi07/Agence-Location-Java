package vehicules;

import interfaces.Assurable;
import interfaces.Reservable;
import clients.Client;


public abstract class Vehicule implements Assurable, Reservable {

    protected String immatriculation, marque, modele;
    protected int kilometrage;
    protected double tarifJournalier;
    protected EtatVehicule etat;
    private static int compteurVehicules;
    public static final String DEVISE = "EUR";
    protected boolean assure;
    protected double montantFranchise;
    protected Client clientReserve;
    protected int dureeReservation;

    /// ///Constructeurs

    public Vehicule() {

        immatriculation = "N/A";
        marque = "N/A";
        modele = "N/A";
        etat = EtatVehicule.DISPONIBLE;
        kilometrage = 0;
        tarifJournalier = 0.0;
        System.out.println("Constructeur par défaut de véhicule appelé");
        compteurVehicules++;
    }

    public Vehicule(String immat, String marque, String modele, double tarif) {

        this.immatriculation = immat;
        this.marque = marque;
        this.modele = modele;
        this.tarifJournalier = tarif;
        this.etat = EtatVehicule.DISPONIBLE;
        this.kilometrage = 0;
        System.out.println("Constructeur d'initialisation de véhicule appelé");
        compteurVehicules++;
    }

    protected Vehicule(Vehicule v) {
        this.immatriculation = v.immatriculation;
        this.marque = v.marque;
        this.modele = v.modele;
        this.kilometrage = v.kilometrage;
        this.tarifJournalier = v.tarifJournalier;
        this.etat = v.etat;
        System.out.println("Constructeur de copie de véhicule appelé");
        compteurVehicules++;
    }

    /// ///Méthodes

    public void rouler(int km) {
        this.kilometrage += km;
    }

    public void afficherInfos() {
        System.out.println("Immatriculation : " + immatriculation
                + " | Marque : " + marque
                + " | Modèle : " + modele
                + " | Etat : " + etat
                + " | Kilométrage : " + kilometrage + " km"
                + " | Tarif : " + tarifJournalier + DEVISE + "€/jour");
    }

    public static int getCompteurVehicules() {
        return compteurVehicules;
    }

    public abstract double calculerTarifLocation(int nbJours);

    public abstract String getCategorie();

    protected void journaliser(String action) {
        System.out.println("[LOG] " + getCategorie() + " " + immatriculation + " : " + action);
    }


    /// ///Getters et Setters

    public String getImmatriculation() {
        return immatriculation;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public String getModele() {
        return modele;
    }

    public void setModele(String modele) {
        this.modele = modele;
    }

    public boolean isDisponible() {
        return etat == EtatVehicule.DISPONIBLE;
    }

    public void setEtat(EtatVehicule etat) {
        this.etat = etat;
    }

    public int getKilometrage() {
        return kilometrage;
    }

    public void setKilometrage(int kilometrage) {
        if (kilometrage < 0) {
            System.out.println("Erreur : le kilométrage ne peut pas être négatif.");
            return;
        }
        this.kilometrage = kilometrage;
    }

    public double getTarif() {
        return tarifJournalier;
    }

    public void setTarif(double tarif) {
        if (tarif < 0) {
            System.out.println("Erreur : le tarif ne peut pas être négatif.");
            return;
        }
        this.tarifJournalier = tarif;
    }


    /// ///Redéfinitions

    @Override
    public String toString() {
        return String.format("[%s] %s %s - %d km - %.2f %s/jour - %s",
                immatriculation, marque, modele, kilometrage, tarifJournalier, DEVISE, etat);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Vehicule autre = (Vehicule) obj;
        return this.immatriculation.equals(autre.immatriculation);
    }

    @Override
    public int hashCode() {
        return immatriculation != null ? immatriculation.hashCode() : 0;
    }

    // --- Implémentation Assurable ---
    @Override
    public double calculerPrimeAssurance() {
        if (assure) {
            return (tarifJournalier * TAUX_BASE_ASSURANCE) + (montantFranchise * 0.01);
        } else {
            return 0.0;
        }
    }

    @Override
    public boolean estAssure() {
        return assure;
    }

    @Override
    public void souscrireAssurance(double montantFranchise) {
        this.assure = true;
        this.montantFranchise = montantFranchise;
        journaliser("Assurance souscrite (franchise : " + montantFranchise + " EUR)");
    }

    // --- Implémentation Reservable ---
    @Override
    public boolean estDisponiblePourReservation() {
        if (this.etat == EtatVehicule.DISPONIBLE && this.clientReserve == null) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public void reserver(Client client, int dureeJours) {
        if (estDisponiblePourReservation()) {
            this.clientReserve = client;
            this.dureeReservation = dureeJours;
            this.etat = EtatVehicule.LOUE;
            journaliser("Réservé pour " + dureeJours + " jours par " + client.getNom());
        } else {
            journaliser("Échec réservation (véhicule non disponible)");
        }
    }

    @Override
    public void libererReservation() {
        this.clientReserve = null;
        this.dureeReservation = 0;
        this.etat = EtatVehicule.DISPONIBLE;
        journaliser("Réservation libérée");
    }
}