package test;

import clients.*;

public class TestClients {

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
        // Constructeurs, méthodes de base et égalité
        Client c1 = new Client();
        c1.afficher_infos();
        verifier("Constructeur par defaut Client (nom N/A)", "N/A".equals(c1.getNom()));

        Client c2 = new Client("Dupont", "Claire", "PERMIS-1001", "0612345678", 1998);
        c2.afficher_infos();
        System.out.println("Âge de " + c2.getPrenom() + " en 2026 : " + c2.calculerAge(2026) + " ans");
        verifier("Calcul age client (1998 -> 28 ans en 2026)", c2.calculerAge(2026) == 28);

        Client c3 = new Client(c2);
        System.out.println("Copie : " + c3);
        verifier("Constructeur de copie Client",
                c3.getNom().equals(c2.getNom()) && c3.getNumeroPermis().equals(c2.getNumeroPermis()));

        Client c4 = new Client("Martin", "Luc", "PERMIS-2002", "0698765432", 1985);
        c4.setTelephone("0700112233");
        System.out.println("Client 4 : " + c4);
        verifier("Setter telephone Client", "0700112233".equals(c4.getTelephone()));

        System.out.println("c2 == c3 : " + (c2 == c3));
        System.out.println("c2.equals(c3) : " + c2.equals(c3));
        System.out.println("c2.equals(c4) : " + c2.equals(c4));
        System.out.println("Même hashCode (c2 / c3) : " + (c2.hashCode() == c3.hashCode()));
        System.out.println("Clients créés : " + Client.getCompteurClients());
        verifier("Comparaison references (c2 != c3)", c2 != c3);
        verifier("Egalite sur permis (c2.equals(c3) == true)", c2.equals(c3));
        verifier("Inegalite permis differents (c2.equals(c4) == false)", !c2.equals(c4));
        verifier("Coherence hashCode (c2 / c3)", c2.hashCode() == c3.hashCode());
        verifier("Compteur statique clients crees (4)", Client.getCompteurClients() == 4);

        // Polymorphisme, remises et downcast sur les sous-classes
        Particulier pMoinsUnAn = new Particulier("Petit", "Lucas", "PERMIS-3003", "0611223344", 2004, false);
        Particulier pPlusUnAn = new Particulier("Moreau", "Julie", "PERMIS-4004", "0655667788", 1990, true);
        Entreprise ent = new Entreprise("Durand", "Marc", "PERMIS-5005", "0144556677", 1980, "TechSolutions SAS", "81234567800019");

        Client[] clients = {c2, pMoinsUnAn, pPlusUnAn, ent};

        System.out.println("\nListe polymorphe des clients :");
        for (Client c : clients) {
            System.out.println(c + " -> Remise : " + (c.calculerRemise() * 100) + "%");
        }
        verifier("Remise Client standard (0%)", c2.calculerRemise() == 0.0);
        verifier("Remise Particulier < 1 an (0%)", pMoinsUnAn.calculerRemise() == 0.0);
        verifier("Remise Particulier > 1 an (5%)", pPlusUnAn.calculerRemise() == 0.05);
        verifier("Remise Entreprise (> 0%)", ent.calculerRemise() > 0.0);

        System.out.println("\nVérification des entreprises (instanceof + downcast) :");
        boolean entrepriseTrouvee = false;
        for (Client c : clients) {
            if (c instanceof Entreprise) {
                Entreprise e = (Entreprise) c;
                System.out.println("Raison sociale : " + e.getRaisonSociale());
                entrepriseTrouvee = "TechSolutions SAS".equals(e.getRaisonSociale());
            }
        }
        verifier("Downcast Entreprise et lecture raison sociale", entrepriseTrouvee);

        // Égalité sur le numéro de permis entre Client et sous-classe
        Particulier memePermisQueC2 = new Particulier("Dupont", "Claire", "PERMIS-1001", "0612345678", 1998, true);
        System.out.println("\nc2.equals(memePermisQueC2) : " + c2.equals(memePermisQueC2));
        verifier("Egalite entre Client et sous-classe sur numero de permis", c2.equals(memePermisQueC2));
    }
}