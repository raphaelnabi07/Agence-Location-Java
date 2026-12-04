package location;

import clients.Client;
import interfaces.Maintenable;
import vehicules.*;

public class AgenceLocation {

    private Vehicule[] flotte;
    private Client[] clients;
    private ContratLocation[] contrats;
    private int nbVehicules, nbClients, nbContrats;

    public AgenceLocation(int capV, int capC, int capCo) {
        this.flotte = new Vehicule[capV];
        this.clients = new Client[capC];
        this.contrats = new ContratLocation[capCo];
        this.nbVehicules = 0;
        this.nbClients = 0;
        this.nbContrats = 0;
    }

    public Vehicule rechercherParImmatriculation(String immat) {
        if (immat == null) return null;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getImmatriculation().equals(immat)) {
                return flotte[i];
            }
        }
        return null;
    }

    public void afficherVehiculesDisponibles() {
        System.out.println("\n--- Véhicules disponibles ---");
        boolean aucun = true;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.DISPONIBLE) {
                System.out.println(" - " + flotte[i]);
                aucun = false;
            }
        }
        if (aucun) {
            System.out.println("Aucun véhicule disponible.");
        }
    }

    public ContratLocation louerVehicule(Client c, Vehicule v, int dateDebut, int duree) {
        if (c == null || v == null || !v.estDisponiblePourReservation()) {
            System.out.println("Location refusée : le véhicule n'est pas disponible.");
            return null;
        }
        if (nbContrats >= contrats.length) {
            System.out.println("Location refusée : capacité maximale de contrats atteinte.");
            return null;
        }
        ContratLocation contrat = new ContratLocation(c, v, dateDebut, duree);
        contrats[nbContrats] = contrat;
        nbContrats++;
        return contrat;
    }

    public void afficherStatistiques() {
        double ca = 0.0;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].isCloture()) {
                ca += contrats[i].calculerMontantTotal();
            }
        }

        int nbLoues = 0;
        int nbAReviser = 0;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].getEtat() == EtatVehicule.LOUE) {
                nbLoues++;
            }
            if (flotte[i] instanceof Maintenable) {
                if (((Maintenable) flotte[i]).necessiteEntretien()) {
                    nbAReviser++;
                }
            }
        }

        double tauxOccupation = (nbVehicules > 0) ? ((double) nbLoues / nbVehicules) * 100.0 : 0.0;

        System.out.println("\n=== Statistiques de l'agence ===");
        System.out.printf("Chiffre d'affaires (contrats clôturés) : %.2f EUR%n", ca);
        System.out.printf("Taux d'occupation : %.1f%% (%d / %d véhicules loués)%n", tauxOccupation, nbLoues, nbVehicules);
        System.out.println("Véhicules à réviser : " + nbAReviser);
    }

    public void compterVehiculesParCategorie() {
        int nbVoitures = 0;
        int nbMotos = 0;
        int nbUtilitaires = 0;
        int nbLuxe = 0;

        for (int i = 0; i < nbVehicules; i++) {
            // VehiculeLuxe hérite de Voiture : on le teste en premier
            if (flotte[i] instanceof VehiculeLuxe) {
                nbLuxe++;
            } else if (flotte[i] instanceof Voiture) {
                nbVoitures++;
            } else if (flotte[i] instanceof Moto) {
                nbMotos++;
            } else if (flotte[i] instanceof Utilitaire) {
                nbUtilitaires++;
            }
        }

        System.out.println("\n--- Comptage des véhicules par catégorie ---");
        System.out.println("Voitures       : " + nbVoitures);
        System.out.println("Motos          : " + nbMotos);
        System.out.println("Utilitaires    : " + nbUtilitaires);
        System.out.println("Véhicules Luxe : " + nbLuxe);
    }

    public boolean ajouterVehicule(Vehicule v) {
        if (v == null || nbVehicules >= flotte.length) {
            return false;
        }
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i].equals(v)) {
                return false;
            }
        }
        flotte[nbVehicules] = v;
        nbVehicules++;
        return true;
    }

    public boolean ajouterClient(Client c) {
        if (c == null || nbClients >= clients.length) {
            return false;
        }
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumeroPermis().equals(c.getNumeroPermis())) {
                return false;
            }
        }
        clients[nbClients] = c;
        nbClients++;
        return true;
    }

    public Client rechercherClientParPermis(String numeroPermis) {
        if (numeroPermis == null) return null;
        for (int i = 0; i < nbClients; i++) {
            if (clients[i].getNumeroPermis().equals(numeroPermis)) {
                return clients[i];
            }
        }
        return null;
    }

    public boolean retournerVehicule(String immat) {
        if (immat == null) return false;
        for (int i = 0; i < nbContrats; i++) {
            if (!contrats[i].isCloture() && contrats[i].getVehicule().getImmatriculation().equals(immat)) {
                contrats[i].cloturerContrat();
                return true;
            }
        }
        return false;
    }

    public void afficherFlotte() {
        System.out.println("\n--- Flotte complète de l'agence ---");
        for (int i = 0; i < nbVehicules; i++) {
            System.out.println(" - " + flotte[i]);
        }
    }

    public void afficherVehiculesAEntretenir() {
        System.out.println("\n--- Véhicules nécessitant un entretien ---");
        boolean aucun = true;
        for (int i = 0; i < nbVehicules; i++) {
            if (flotte[i] instanceof Maintenable) {
                Maintenable m = (Maintenable) flotte[i];
                if (m.necessiteEntretien()) {
                    System.out.println(" - " + flotte[i]);
                    aucun = false;
                }
            }
        }
        if (aucun) {
            System.out.println("Aucun véhicule à entretenir.");
        }
    }

    public boolean effectuerEntretien(String immat) {
        Vehicule v = rechercherParImmatriculation(immat);
        if (v instanceof Maintenable) {
            ((Maintenable) v).effectuerEntretien();
            return true;
        }
        return false;
    }

    public void afficherCatalogueParCategorie() {
        System.out.println("\n--- Catalogue par catégorie ---");
        String[] categories = {"Voiture", "Moto", "Utilitaire", "VehiculeLuxe"};
        for (String cat : categories) {
            System.out.println("Catégorie [" + cat + "] :");
            boolean trouve = false;
            for (int i = 0; i < nbVehicules; i++) {
                if (flotte[i].getCategorie().equalsIgnoreCase(cat)) {
                    System.out.println("   * " + flotte[i]);
                    trouve = true;
                }
            }
            if (!trouve) {
                System.out.println("   (aucun véhicule)");
            }
        }
    }

    public void afficherHistoriqueClient(String numeroPermis) {
        System.out.println("\n--- Historique des contrats pour le permis " + numeroPermis + " ---");
        boolean aucun = true;
        for (int i = 0; i < nbContrats; i++) {
            if (contrats[i].getClient().getNumeroPermis().equals(numeroPermis)) {
                System.out.println(" - " + contrats[i]);
                aucun = false;
            }
        }
        if (aucun) {
            System.out.println("Aucun contrat trouvé pour ce client.");
        }
    }
}