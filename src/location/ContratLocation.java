package location;

import clients.Client;
import vehicules.Vehicule;

public class ContratLocation {

    private Client client;
    private Vehicule vehicule;
    private int dateDebut;
    private int dureeJours;
    private boolean cloture;

    public ContratLocation(Client c, Vehicule v, int dateDebut, int dureeJours) {
        this.client = c;
        this.vehicule = v;
        this.dateDebut = dateDebut;
        this.dureeJours = dureeJours;
        this.cloture = false;
        this.vehicule.reserver(c, dureeJours);
    }

    public double calculerMontantTotal() {
        return vehicule.calculerTarifLocation(dureeJours) * (1.0 - client.calculerRemise());
    }

    public void cloturerContrat() {
        if (!cloture) {
            this.cloture = true;
            this.vehicule.libererReservation();
        }
    }

    // Getters utiles pour AgenceLocation
    public Client getClient() {
        return client;
    }

    public Vehicule getVehicule() {
        return vehicule;
    }

    public int getDateDebut() {
        return dateDebut;
    }

    public int getDureeJours() {
        return dureeJours;
    }

    public boolean isCloture() {
        return cloture;
    }

    @Override
    public String toString() {
        return String.format("Contrat [Client: %s %s (%s) | Véhicule: %s (%s) | Début: J%d | Durée: %d j | Montant: %.2f EUR | %s]",
                client.getPrenom(), client.getNom(), client.getNumeroPermis(),
                vehicule.getImmatriculation(), vehicule.getCategorie(),
                dateDebut, dureeJours, calculerMontantTotal(),
                cloture ? "CLÔTURÉ" : "EN COURS");
    }
}