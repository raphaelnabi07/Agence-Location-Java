package test;

import interfaces.Maintenable;
import vehicules.*;

import java.util.Arrays;
import java.util.Scanner;

public class TestVehicules {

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
        Scanner sc = new Scanner(System.in);

        // Constructeurs, saisie clavier et encapsulation (Vehicule étant désormais abstraite)
        Voiture v1 = new Voiture();
        v1.afficherInfos();
        verifier("Constructeur par defaut Voiture (immat N/A, disponible)",
                "N/A".equals(v1.getImmatriculation()) && v1.isDisponible());

        System.out.print("Marque du véhicule : ");
        String marque = sc.nextLine();
        System.out.print("Modèle du véhicule : ");
        String modele = sc.nextLine();

        Voiture v2 = new Voiture("AB-123-CD", marque, modele, 35.0, 5, "Essence", false);
        v2.afficherInfos();
        verifier("Constructeur initialisation Voiture",
                "AB-123-CD".equals(v2.getImmatriculation()) && v2.getTarif() == 35.0);

        v2.rouler(250);
        System.out.println("Après 250 km :");
        v2.afficherInfos();
        verifier("Incrementation kilometrage rouler(250)", v2.getKilometrage() == 250);

        Voiture v3 = new Voiture(v2);
        v3.afficherInfos();
        verifier("Constructeur de copie Voiture",
                v3.getImmatriculation().equals(v2.getImmatriculation()) && v3.getKilometrage() == 250);

        v2.setTarif(-20.0);
        v2.setKilometrage(-50);
        verifier("Protection setters contre valeurs negatives",
                v2.getTarif() == 35.0 && v2.getKilometrage() == 250);

        Voiture v4 = new Voiture("AB-123-CD", "Peugeot", "208", 40.0, 5, "Diesel", false);
        System.out.println("v2 == v4 : " + (v2 == v4));
        System.out.println("v2.equals(v4) : " + v2.equals(v4));
        System.out.println("Véhicules créés : " + Vehicule.getCompteurVehicules());
        verifier("Comparaison references (v2 != v4)", v2 != v4);
        verifier("Egalite metier sur immatriculation (v2.equals(v4))", v2.equals(v4));
        verifier("Compteur statique vehicules crees (4)", Vehicule.getCompteurVehicules() == 4);

        // Flotte polymorphe, tarifs par catégorie et downcasts
        String[] optionsLuxe = {"WiFi", "Bar", "Sièges chauffants"};
        Voiture voiture = new Voiture("AA-111-BB", "Peugeot", "308", 45.0, 5, "Essence", false);
        Moto moto = new Moto("BB-222-CC", "Yamaha", "MT-07", 30.0, 689);
        Utilitaire utilitaire = new Utilitaire("CC-333-DD", "Renault", "Master", 60.0, 12.0, 1200.0);
        VehiculeLuxe luxe = new VehiculeLuxe("DD-444-EE", "Mercedes", "Classe S", 250.0, 4, "Essence", true, true, optionsLuxe);

        voiture.rouler(10500);
        voiture.souscrireAssurance(300.0);
        verifier("Souscription assurance (estAssure() == true)", voiture.estAssure());

        Vehicule[] flotte = {voiture, moto, utilitaire, luxe};

        System.out.println("\nFlotte polymorphe :");
        for (Vehicule v : flotte) {
            System.out.println(v);
            System.out.printf(" -> Tarif 7 jours : %.2f EUR | Prime assurance : %.2f EUR/j%n",
                    v.calculerTarifLocation(7), v.calculerPrimeAssurance());
            verifier("Calcul tarif 7j et prime assurance positifs pour " + v.getImmatriculation(),
                    v.calculerTarifLocation(7) > 0 && v.calculerPrimeAssurance() > 0);

            if (v instanceof Moto) {
                Moto m = (Moto) v;
                System.out.println(" -> Permis A2/A requis : " + m.necessitePermisA2OuA());
                verifier("Downcast Moto (689cc -> permis A2/A requis)", m.necessitePermisA2OuA());
            } else if (v instanceof Utilitaire) {
                Utilitaire u = (Utilitaire) v;
                System.out.println(" -> Peut transporter 900 kg : " + u.peutTransporter(900));
                System.out.println(" -> Peut transporter 1500 kg : " + u.peutTransporter(1500));
                verifier("Downcast Utilitaire capacite charge (900kg OK, 1500kg KO)",
                        u.peutTransporter(900) && !u.peutTransporter(1500));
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
                    verifier("Entretien effectue sur " + v.getImmatriculation() + " (necessiteEntretien passe a false)",
                            !m.necessiteEntretien());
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
        verifier("Copie profonde (independance des tableaux options)",
                !Arrays.equals(luxe.getOptions(), copieLuxe.getOptions())
                        && !"Autre modif".equals(luxe.getOptions()[1]));

        sc.close();
    }
}