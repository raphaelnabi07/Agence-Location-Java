package test;

import clients.*;
import location.*;
import vehicules.*;

public class TestAgence {

    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(10, 10, 20);

        // Ajout des véhicules et vérification du refus des doublons
        Voiture v1 = new Voiture("FR-101-AA", "Peugeot", "208", 40.0, 5, "Essence", false);
        Moto v2 = new Moto("FR-202-BB", "Yamaha", "MT-07", 35.0, 689);
        Utilitaire v3 = new Utilitaire("FR-303-CC", "Renault", "Master", 70.0, 12.0, 1200.0);
        VehiculeLuxe v4 = new VehiculeLuxe("FR-404-DD", "Mercedes", "Classe S", 250.0, 4, "Hybride", true,
                true, new String[]{"WiFi", "Bar"});

        agence.ajouterVehicule(v1);
        agence.ajouterVehicule(v2);
        agence.ajouterVehicule(v3);
        agence.ajouterVehicule(v4);
        agence.ajouterVehicule(new Voiture("FR-101-AA", "Doublon", "Test", 30.0, 5, "Diesel", false));

        // Ajout des clients et vérification du refus des doublons
        Client p1 = new Particulier("Dupont", "Claire", "PERMIS-1001", "0612345678", 1998, true);
        Client e1 = new Entreprise("Martin", "Luc", "PERMIS-2002", "0145678910", 1985, "TechSolutions", "81234567800019");
        agence.ajouterClient(p1);
        agence.ajouterClient(e1);
        agence.ajouterClient(new Particulier("Dupont", "Claire", "PERMIS-1001", "0612345678", 1998, true));

        // Affichage polymorphe des véhicules disponibles et du catalogue
        System.out.println("\n--- Véhicules disponibles au départ ---");
        agence.afficherVehiculesDisponibles();

        System.out.println("\n--- Catalogue par catégorie ---");
        agence.afficherCatalogueParCategorie();

        // Création d'un contrat de location et tentative de double location
        System.out.println("\n--- Location et contrôle de disponibilité ---");
        ContratLocation contrat1 = agence.louerVehicule(p1, v1, 15, 7);
        System.out.println(contrat1);

        // Doit être refusé car v1 est déjà LOUE
        agence.louerVehicule(e1, v1, 17, 3);

        System.out.println("\n--- Véhicules disponibles après location ---");
        agence.afficherVehiculesDisponibles();

        System.out.println("\n--- Statistiques avant clôture ---");
        agence.afficherStatistiques();

        // Restitution du véhicule, clôture du contrat et mise à jour du chiffre d'affaires
        System.out.println("\n--- Restitution et statistiques après clôture ---");
        agence.retournerVehicule("FR-101-AA");
        agence.afficherStatistiques();
        agence.afficherHistoriqueClient("PERMIS-1001");

        // Gestion de l'entretien
        System.out.println("\n--- Suivi de la maintenance ---");
        v3.rouler(11500);
        agence.afficherVehiculesAEntretenir();
        agence.effectuerEntretien("FR-303-CC");
        agence.afficherVehiculesAEntretenir();
    }
}