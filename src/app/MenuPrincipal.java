package app;

import clients.Client;
import clients.Entreprise;
import clients.Particulier;
import location.AgenceLocation;
import location.ContratLocation;
import vehicules.Moto;
import vehicules.Utilitaire;
import vehicules.Vehicule;
import vehicules.VehiculeLuxe;
import vehicules.Voiture;

import java.util.Scanner;

public class MenuPrincipal {

    private static final Scanner scanner = new Scanner(System.in);
    private static final AgenceLocation agence = new AgenceLocation(50, 50, 100);

    public static void main(String[] args) {
        chargerDonneesDemo();

        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            switch (choix) {
                case 1:
                    ajouterVehicule();
                    break;
                case 2:
                    ajouterClient();
                    break;
                case 3:
                    louerVehicule();
                    break;
                case 4:
                    retournerVehicule();
                    break;
                case 5:
                    agence.afficherFlotte();
                    break;
                case 6:
                    agence.afficherVehiculesDisponibles();
                    break;
                case 7:
                    agence.afficherVehiculesAEntretenir();
                    break;
                case 8:
                    effectuerEntretien();
                    break;
                case 9:
                    agence.afficherStatistiques();
                    break;
                case 10:
                    agence.afficherCatalogueParCategorie();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide, veuillez saisir un nombre entre 0 et 10.");
            }
        } while (choix != 0);

        scanner.close();
    }

    private static void afficherMenu() {
        System.out.println();
        System.out.println("========== AUTOLOC PRO ==========");
        System.out.println("1. Ajouter un véhicule");
        System.out.println("2. Ajouter un client");
        System.out.println("3. Louer un véhicule");
        System.out.println("4. Retourner un véhicule");
        System.out.println("5. Afficher la flotte complète");
        System.out.println("6. Afficher les véhicules disponibles");
        System.out.println("7. Afficher les véhicules à entretenir");
        System.out.println("8. Effectuer l'entretien d'un véhicule");
        System.out.println("9. Afficher les statistiques de l'agence");
        System.out.println("10. Afficher le catalogue par catégorie");
        System.out.println("0. Quitter");
    }

    private static void chargerDonneesDemo() {
        Client[] clientsDemo = {
                new Particulier("Dupont", "Marie", "P001", "0612345678", 1998, true),
                new Entreprise("Martin", "Paul", "P002", "0698765432", 1985, "TransExpress", "12345678900012")
        };

        Voiture voitureUsee = new Voiture("AA-555-BB", "Toyota", "Yaris", 40.0, 5, "Hybride", true);
        voitureUsee.rouler(12000);

        Vehicule[] vehiculesDemo = {
                new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false),
                new Moto("AA-222-BB", "Yamaha", "MT-07", 30.0, 689),
                new Utilitaire("AA-333-BB", "Renault", "Master", 60.0, 12.0, 1200),
                new VehiculeLuxe("AA-444-BB", "Mercedes", "Classe S", 250.0, 4, "Essence", true,
                        true, new String[]{"WiFi", "Bar"}),
                voitureUsee
        };

        for (Client c : clientsDemo) {
            agence.ajouterClient(c);
        }
        for (Vehicule v : vehiculesDemo) {
            agence.ajouterVehicule(v);
        }

        System.out.println();
        System.out.println("=== Jeu de données de démonstration ===");
        System.out.println("Clients :");
        for (Client c : clientsDemo) {
            System.out.println(" - " + c);
        }
        agence.afficherFlotte();
    }

    private static void ajouterVehicule() {
        System.out.println("Type de véhicule : 1. Voiture  2. Moto  3. Utilitaire  4. Véhicule de luxe");
        int type = lireEntierEntre("Votre choix : ", 1, 4);

        String immat = lireTexte("Immatriculation : ");
        if (agence.rechercherParImmatriculation(immat) != null) {
            System.out.println("Ajout refusé : cette immatriculation existe déjà.");
            return;
        }
        String marque = lireTexte("Marque : ");
        String modele = lireTexte("Modèle : ");
        double tarif = lireDoublePositif("Tarif journalier : ");

        Vehicule v;
        switch (type) {
            case 1:
                v = new Voiture(immat, marque, modele, tarif,
                        lireEntierEntre("Nombre de places : ", 1, 9),
                        lireTexte("Type de carburant : "),
                        lireBooleen("Boîte automatique (o/n) : "));
                break;
            case 2:
                v = new Moto(immat, marque, modele, tarif,
                        lireEntierEntre("Cylindrée (cm3) : ", 50, 3000));
                break;
            case 3:
                v = new Utilitaire(immat, marque, modele, tarif,
                        lireDoublePositif("Volume de chargement (m3) : "),
                        lireDoublePositif("Capacité de charge (kg) : "));
                break;
            default:
                int places = lireEntierEntre("Nombre de places : ", 1, 9);
                String carburant = lireTexte("Type de carburant : ");
                boolean auto = lireBooleen("Boîte automatique (o/n) : ");
                boolean chauffeur = lireBooleen("Chauffeur inclus (o/n) : ");
                String saisieOptions = lireTexte("Options (séparées par des virgules) : ");
                String[] options = saisieOptions.split("\\s*,\\s*");
                v = new VehiculeLuxe(immat, marque, modele, tarif, places, carburant, auto, chauffeur, options);
        }

        if (agence.ajouterVehicule(v)) {
            System.out.println("Véhicule ajouté : " + v);
        } else {
            System.out.println("Ajout refusé : doublon ou flotte pleine.");
        }
    }

    private static void ajouterClient() {
        System.out.println("Type de client : 1. Particulier  2. Entreprise");
        int type = lireEntierEntre("Votre choix : ", 1, 2);

        String permis = lireTexte("Numéro de permis : ");
        if (agence.rechercherClientParPermis(permis) != null) {
            System.out.println("Ajout refusé : ce numéro de permis existe déjà.");
            return;
        }
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prénom : ");
        String telephone = lireTexte("Téléphone : ");
        int annee = lireEntierEntre("Année de naissance : ", 1900, 2010);

        Client c;
        if (type == 1) {
            boolean assure = lireBooleen("Assuré depuis plus d'un an (o/n) : ");
            c = new Particulier(nom, prenom, permis, telephone, annee, assure);
        } else {
            String raisonSociale = lireTexte("Raison sociale : ");
            String siret = lireTexte("SIRET : ");
            c = new Entreprise(nom, prenom, permis, telephone, annee, raisonSociale, siret);
        }

        if (agence.ajouterClient(c)) {
            System.out.println("Client ajouté : " + c);
        } else {
            System.out.println("Ajout refusé : doublon ou liste de clients pleine.");
        }
    }

    private static void louerVehicule() {
        Client c = agence.rechercherClientParPermis(lireTexte("Numéro de permis du client : "));
        if (c == null) {
            System.out.println("Client introuvable.");
            return;
        }
        Vehicule v = agence.rechercherParImmatriculation(lireTexte("Immatriculation du véhicule : "));
        if (v == null) {
            System.out.println("Véhicule introuvable.");
            return;
        }
        int dateDebut = lireEntierEntre("Jour de début (1 à 365) : ", 1, 365);
        int duree = lireEntierEntre("Durée en jours : ", 1, 365);

        ContratLocation contrat = agence.louerVehicule(c, v, dateDebut, duree);
        if (contrat != null) {
            System.out.println("Contrat créé : " + contrat);
        }
    }

    private static void retournerVehicule() {
        String immat = lireTexte("Immatriculation du véhicule à retourner : ");
        if (agence.retournerVehicule(immat)) {
            System.out.println("Contrat clôturé, véhicule de nouveau disponible.");
        } else {
            System.out.println("Aucun contrat en cours pour ce véhicule.");
        }
    }

    private static void effectuerEntretien() {
        String immat = lireTexte("Immatriculation du véhicule : ");
        if (agence.effectuerEntretien(immat)) {
            System.out.println("Entretien effectué.");
        } else {
            System.out.println("Entretien impossible : véhicule introuvable ou non maintenable.");
        }
    }

    private static int lireEntier(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int valeur = scanner.nextInt();
                scanner.nextLine();
                return valeur;
            }
            scanner.nextLine();
            System.out.println("Saisie invalide, veuillez entrer un nombre entier.");
        }
    }

    private static int lireEntierEntre(String message, int min, int max) {
        while (true) {
            int valeur = lireEntier(message);
            if (valeur >= min && valeur <= max) {
                return valeur;
            }
            System.out.println("Valeur hors limites (" + min + " à " + max + ").");
        }
    }

    private static double lireDoublePositif(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                double valeur = scanner.nextDouble();
                scanner.nextLine();
                if (valeur >= 0) {
                    return valeur;
                }
                System.out.println("La valeur ne peut pas être négative.");
            } else {
                scanner.nextLine();
                System.out.println("Saisie invalide, veuillez entrer un nombre.");
            }
        }
    }

    private static String lireTexte(String message) {
        while (true) {
            System.out.print(message);
            String texte = scanner.nextLine().trim();
            if (!texte.isEmpty()) {
                return texte;
            }
            System.out.println("La saisie ne peut pas être vide.");
        }
    }

    private static boolean lireBooleen(String message) {
        while (true) {
            String reponse = lireTexte(message);
            if (reponse.equalsIgnoreCase("o") || reponse.equalsIgnoreCase("oui")) {
                return true;
            }
            if (reponse.equalsIgnoreCase("n") || reponse.equalsIgnoreCase("non")) {
                return false;
            }
            System.out.println("Répondez par o (oui) ou n (non).");
        }
    }
}
