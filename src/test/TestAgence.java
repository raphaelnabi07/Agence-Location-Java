package test;

import clients.*;
import location.*;
import vehicules.*;

public class TestAgence {

    private static final String VERT = "\u001B[32m";
    private static final String ROUGE = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    private static void verifier(String nomTest, boolean condition) {
        if (condition) {
            System.out.println(VERT + "[OK - VALIDE] " + nomTest + RESET);
        } else {
            System.out.println(ROUGE + "[ECHEC] " + nomTest + RESET);
        }
    }

    public static void main(String[] args) {
        AgenceLocation agence = new AgenceLocation(10, 10, 20);

        // Ajout des véhicules et vérification du refus des doublons
        Voiture v1 = new Voiture("FR-101-AA", "Peugeot", "208", 40.0, 5, "Essence", false);
        Moto v2 = new Moto("FR-202-BB", "Yamaha", "MT-07", 35.0, 689);
        Utilitaire v3 = new Utilitaire("FR-303-CC", "Renault", "Master", 70.0, 12.0, 1200.0);
        VehiculeLuxe v4 = new VehiculeLuxe("FR-404-DD", "Mercedes", "Classe S", 250.0, 4, "Hybride", true,
                true, new String[]{"WiFi", "Bar"});

        boolean ajoutV1 = agence.ajouterVehicule(v1);
        boolean ajoutV2 = agence.ajouterVehicule(v2);
        boolean ajoutV3 = agence.ajouterVehicule(v3);
        boolean ajoutV4 = agence.ajouterVehicule(v4);
        boolean ajoutDoublonV = agence.ajouterVehicule(new Voiture("FR-101-AA", "Doublon", "Test", 30.0, 5, "Diesel", false));

        verifier("Ajout des 4 vehicules dans la flotte", ajoutV1 && ajoutV2 && ajoutV3 && ajoutV4);
        verifier("Refus du vehicule doublon (FR-101-AA)", !ajoutDoublonV);

        // Ajout des clients et vérification du refus des doublons
        Client p1 = new Particulier("Dupont", "Claire", "PERMIS-1001", "0612345678", 1998, true);
        Client e1 = new Entreprise("Martin", "Luc", "PERMIS-2002", "0145678910", 1985, "TechSolutions", "81234567800019");
        boolean ajoutC1 = agence.ajouterClient(p1);
        boolean ajoutC2 = agence.ajouterClient(e1);
        boolean ajoutDoublonC = agence.ajouterClient(new Particulier("Dupont", "Claire", "PERMIS-1001", "0612345678", 1998, true));

        verifier("Ajout des clients Particulier et Entreprise", ajoutC1 && ajoutC2);
        verifier("Refus du client doublon (PERMIS-1001)", !ajoutDoublonC);

        // Affichage polymorphe des véhicules disponibles et du catalogue
        System.out.println("\n--- Véhicules disponibles au départ ---");
        agence.afficherVehiculesDisponibles();
        verifier("Tous les vehicules sont disponibles au depart",
                v1.isDisponible() && v2.isDisponible() && v3.isDisponible() && v4.isDisponible());

        System.out.println("\n--- Catalogue par catégorie ---");
        agence.afficherCatalogueParCategorie();

        // Création d'un contrat de location et tentative de double location
        System.out.println("\n--- Location et contrôle de disponibilité ---");
        ContratLocation contrat1 = agence.louerVehicule(p1, v1, 15, 7);
        System.out.println(contrat1);
        verifier("Creation du contrat de location et vehicule passe a non disponible",
                contrat1 != null && !v1.isDisponible() && v1.getEtat() == EtatVehicule.LOUE);

        // Doit être refusé car v1 est déjà LOUE
        ContratLocation contratRefuse = agence.louerVehicule(e1, v1, 17, 3);
        verifier("Refus de location sur un vehicule deja loue", contratRefuse == null);

        System.out.println("\n--- Véhicules disponibles après location ---");
        agence.afficherVehiculesDisponibles();

        System.out.println("\n--- Statistiques avant clôture ---");
        agence.afficherStatistiques();

        // Restitution du véhicule, clôture du contrat et mise à jour du chiffre d'affaires
        System.out.println("\n--- Restitution et statistiques après clôture ---");
        boolean retourOk = agence.retournerVehicule("FR-101-AA");
        verifier("Restitution du vehicule, cloture du contrat et retour a DISPONIBLE",
                retourOk && contrat1 != null && contrat1.isCloture() && v1.isDisponible());

        agence.afficherStatistiques();
        agence.afficherHistoriqueClient("PERMIS-1001");

        // Gestion de l'entretien
        System.out.println("\n--- Suivi de la maintenance ---");
        v3.rouler(11500);
        verifier("Detection entretien necessaire apres 11500 km sur v3", v3.necessiteEntretien());

        agence.afficherVehiculesAEntretenir();
        boolean entretienOk = agence.effectuerEntretien("FR-303-CC");
        verifier("Entretien effectue et compteur reinitialise sur v3", entretienOk && !v3.necessiteEntretien());

        agence.afficherVehiculesAEntretenir();
    }
}