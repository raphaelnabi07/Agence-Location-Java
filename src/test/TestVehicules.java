package test;

import interfaces.Maintenable;
import vehicules.*;

import java.util.Arrays;
import java.util.Scanner;

public class TestVehicules {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Constructeurs, saisie clavier et encapsulation (Vehicule étant désormais abstraite)
        Voiture v1 = new Voiture();
        v1.afficherInfos();

        System.out.print("Marque du véhicule : ");
        String marque = sc.nextLine();
        System.out.print("Modèle du véhicule : ");
        String modele = sc.nextLine();

        Voiture v2 = new Voiture("AB-123-CD", marque, modele, 35.0, 5, "Essence", false);
        v2.afficherInfos();

        v2.rouler(250);
        System.out.println("Après 250 km :");
        v2.afficherInfos();

        Voiture v3 = new Voiture(v2);
        v3.afficherInfos();

        v2.setTarifJournalier(-20.0);
        v2.setKilometrage(-50);

        Voiture v4 = new Voiture("AB-123-CD", "Peugeot", "208", 40.0, 5, "Diesel", false);
        System.out.println("v2 == v4 : " + (v2 == v4));
        System.out.println("v2.equals(v4) : " + v2.equals(v4));
        System.out.println("Véhicules créés : " + Vehicule.getCompteurVehicules());

        // Flotte polymorphe, tarifs par catégorie et downcasts
        String[] optionsLuxe = {"WiFi", "Bar", "Sièges chauffants"};
        Voiture voiture = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        Moto moto = new Moto("BB-222-CC", "Yamaha", "MT-07", 30.0, 689);
        Utilitaire utilitaire = new Utilitaire("CC-333-DD", "Renault", "Master", 60.0, 12.0, 1200.0);
        VehiculeLuxe luxe = new VehiculeLuxe("DD-444-EE", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, optionsLuxe);

        voiture.rouler(10500);
        voiture.souscrireAssurance(300.0);

        Vehicule[] flotte = {voiture, moto, utilitaire, luxe};

        System.out.println("\nFlotte polymorphe :");
        for (Vehicule v : flotte) {
            System.out.println(v);
            System.out.printf(" -> Tarif 7 jours : %.2f EUR | Prime assurance : %.2f EUR/j%n",
                    v.calculerTarifLocation(7), v.calculerPrimeAssurance());

            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println(" -> Permis A2/A requis : " + m.necessitePermisA2OuA());
            } else if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println(" -> Peut transporter 900 kg : " + u.peutTransporter(900));
                System.out.println(" -> Peut transporter 1500 kg : " + u.peutTransporter(1500));
            }
        }

        // Filtrage des véhicules Maintenable nécessitant un entretien
        System.out.println("\nVéhicules à entretenir :");
        for (Vehicule v : flotte) {
            if (v instanceof Maintenable) {
                Maintenable m = (Maintenable) v;
                if (m.necessiteEntretien()) {
                    System.out.println("Entretien nécessaire pour : " + v.getImmatriculation());
                    m.effectuerEntretien();
                }
            }
        }

        // Vérification de la copie indépendante des options sur VehiculeLuxe
        VehiculeLuxe copieLuxe = new VehiculeLuxe(luxe);
        String[] modifs = copieLuxe.getOptions();
        modifs[0] = "Option modifiée";
        copieLuxe.setOptions(modifs);
        optionsLuxe[1] = "Autre modif";
        System.out.println("\nOptions original : " + Arrays.toString(luxe.getOptions()));
        System.out.println("Options copie : " + Arrays.toString(copieLuxe.getOptions()));

        sc.close();
    }
}