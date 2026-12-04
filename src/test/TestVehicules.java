package test;

import vehicules.*;
import java.util.Arrays;
import java.util.Scanner;

public class TestVehicules {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // --- Étapes 1 et 2 (conservées) ---
        Vehicule v1 = new Vehicule();
        v1.afficherInfos();

        System.out.print("Marque du véhicule : ");
        String marque = sc.nextLine();
        System.out.print("Modèle du véhicule : ");
        String modele = sc.nextLine();

        Vehicule v2 = new Vehicule("AB-123-CD", marque, modele, 35.0);
        v2.setDisponible(true);
        v2.afficherInfos();

        v2.rouler(250);
        System.out.println("Après 250 km :");
        v2.afficherInfos();

        Vehicule v3 = new Vehicule(v2);
        v3.afficherInfos();

        v2.setTarif(-20.0);
        v2.setKilometrage(-50);

        Vehicule v4 = new Vehicule("AB-123-CD", "Peugeot", "208", 40.0);
        System.out.println("v2 == v4 : " + (v2 == v4));
        System.out.println("v2.equals(v4) : " + v2.equals(v4));
        System.out.println("v2.equals(v1) : " + v2.equals(v1));
        System.out.println("Véhicules créés : " + Vehicule.getCompteurVehicules());

        Vehicule[] vehicules = {
                v2,
                new Vehicule("EF-456-GH", "Toyota", "Yaris", 38.0),
                new Vehicule("IJ-789-KL", "BMW", "Série 1", 75.0)
        };

        System.out.println("\nListe des véhicules :");
        for (Vehicule v : vehicules) {
            System.out.println(v);
        }

        // --- Étape 3 : Héritage et polymorphisme ---
        String[] optionsLuxe = {"WiFi", "Bar", "Sièges chauffants"};
        Voiture voiture = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        Moto moto = new Moto("BB-222-CC", "Yamaha", "MT-07", 30.0, 689);
        Utilitaire utilitaire = new Utilitaire("CC-333-DD", "Renault", "Master", 60.0, 12.0, 1200.0);
        VehiculeLuxe luxe = new VehiculeLuxe("DD-444-EE", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, optionsLuxe);

        Vehicule[] flotte = {voiture, moto, utilitaire, luxe};

        System.out.println("\nFlotte polymorphe :");
        for (Vehicule v : flotte) {
            System.out.println(v);
        }

        System.out.println("\nMéthodes spécifiques (instanceof + downcast) :");
        for (Vehicule v : flotte) {
            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println("Permis A2/A requis (" + m.getModele() + ") : " + m.necessitePermisA2OuA());
            } else if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println("Peut transporter 900 kg : " + u.peutTransporter(900));
                System.out.println("Peut transporter 1500 kg : " + u.peutTransporter(1500));
            }
        }

        // Copie indépendante du tableau options sur VehiculeLuxe
        VehiculeLuxe copieLuxe = new VehiculeLuxe(luxe);
        String[] modifs = copieLuxe.getOptions();
        modifs[0] = "Option modifiée";
        copieLuxe.setOptions(modifs);
        optionsLuxe[1] = "Autre modif";
        System.out.println("\nOptions original : " + Arrays.toString(luxe.getOptions()));
        System.out.println("Options copie : " + Arrays.toString(copieLuxe.getOptions()));

        // Égalité sur l'immatriculation entre deux sous-classes
        Voiture voitureDoublon = new Voiture("AA-111-BB", "Renault", "Clio", 35.0, 5, "Diesel", false);
        System.out.println("voiture.equals(voitureDoublon) : " + voiture.equals(voitureDoublon));

        sc.close();
    }
}