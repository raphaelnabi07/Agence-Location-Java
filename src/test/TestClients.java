package test;

import clients.*;

public class TestClients {

    public static void main(String[] args) {
        // --- Étapes 1 et 2 (conservées) ---
        Client c1 = new Client();
        c1.afficher_infos();

        Client c2 = new Client("Dupont", "Claire", "PERMIS-1001", "0612345678", 1998);
        c2.afficher_infos();
        System.out.println("Âge de " + c2.getPrenom() + " en 2026 : " + c2.calculerAge(2026) + " ans");

        Client c3 = new Client(c2);
        System.out.println("Copie : " + c3);

        Client c4 = new Client("Martin", "Luc", "PERMIS-2002", "0698765432", 1985);
        c4.setTelephone("0700112233");
        System.out.println("Client 4 : " + c4);

        System.out.println("c2 == c3 : " + (c2 == c3));
        System.out.println("c2.equals(c3) : " + c2.equals(c3));
        System.out.println("c2.equals(c4) : " + c2.equals(c4));
        System.out.println("Même hashCode (c2 / c3) : " + (c2.hashCode() == c3.hashCode()));
        System.out.println("Clients créés : " + Client.getCompteurClients());

        // --- Étape 3 : Héritage et polymorphisme ---
        Particulier pMoinsUnAn = new Particulier("Petit", "Lucas", "PERMIS-3003", "0611223344", 2004, false);
        Particulier pPlusUnAn = new Particulier("Moreau", "Julie", "PERMIS-4004", "0655667788", 1990, true);
        Entreprise ent = new Entreprise("Durand", "Marc", "PERMIS-5005", "0144556677", 1980, "TechSolutions SAS", "81234567800019");

        Client[] clients = {c2, pMoinsUnAn, pPlusUnAn, ent};

        System.out.println("\nTableau polymorphe de clients :");
        for (Client c : clients) {
            System.out.println(c);
        }

        System.out.println("\nVérification des remises :");
        System.out.println("Client standard : " + c2.calculerRemise());
        System.out.println("Particulier < 1 an : " + pMoinsUnAn.calculerRemise());
        System.out.println("Particulier > 1 an : " + pPlusUnAn.calculerRemise());
        System.out.println("Entreprise : " + ent.calculerRemise());

        System.out.println("\nDowncast sur Entreprise :");
        for (Client c : clients) {
            if (c instanceof Entreprise) {
                Entreprise e = (Entreprise) c;
                System.out.println("Raison sociale : " + e.getRaisonSociale());
            }
        }

        // Égalité sur le numéro de permis entre un Client et une sous-classe
        Particulier memePermisQueC2 = new Particulier("Dupont", "Claire", "PERMIS-1001", "0612345678", 1998, true);
        System.out.println("\nc2.equals(memePermisQueC2) : " + c2.equals(memePermisQueC2));
    }
}