package clients;

public class Entreprise extends Client {

    private String raisonSociale  ;
    private String siret ;

    public Entreprise (){
        super();
        raisonSociale = "N/A" ;
        siret = "N/A" ;
        System.out.println("Constructeur par défaut Entreprise appelé");
    }

    public Entreprise (String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance,String raisonSociale,String siret){
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.raisonSociale = raisonSociale ;
        this.siret = siret ;
        System.out.println("Constructeur d'initialisation Entreprise appelé");

    }

    public Entreprise (Entreprise o){
        super(o);
        this.raisonSociale = o.raisonSociale ;
        this.siret = o.siret ;
        System.out.println("Constructeur de copie Entreprise appelé");

    }


    // Getters & Setters

    public String getRaisonSociale (){
        return raisonSociale ;
    }

    public String getSiret (){
        return siret ;
    }

    public void setRaisonSociale (String raisonSociale){
        this.raisonSociale = raisonSociale ;
    }

    @Override
    // Méthode calculerRemise modifié pour entreprise
    public double calculerRemise(){
        return  0.10 ;
    }

    // Redéfinition
    @Override
    public String toString(){
        return super.toString() + "| Raison Sociale : " + this.raisonSociale + "| N°Siret : " + this.siret ;
    }

    @Override
    public void afficher_infos(){

        super.afficher_infos();
        System.out.println("Raison Sociale   : " + raisonSociale);
        System.out.println("Siret            : " +siret);
    }





}
