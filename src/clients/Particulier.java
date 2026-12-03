package clients;

public class Particulier extends Client {

    private boolean estAssurePlusUnAn ;

    public Particulier (){
        // on appele le premier constructeur dans client (par defaut)
        super();
        estAssurePlusUnAn = false ;
        System.out.println("Constructeur par défaut Particulier appelé");
    }

    public  Particulier (String nom,String prenom,String numeroPermis,String telephon,int anneeNaissance,boolean estAssurePlusUnAn){
        // on a déja déclaré les types dans les paramètres (mon erreur : je les remets pas dans le super)
        super(nom,prenom,numeroPermis,telephon,anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn ;
        System.out.println("Constructeur d'initialisation Particulier appelé");
    }

    public Particulier (Particulier o){
        super(o);
        this.estAssurePlusUnAn = o.estAssurePlusUnAn ;
        System.out.println("Constructeur de copie Particulier appelé");
    }


    // Getter
    public boolean getEstAssurePlusUnAn(){
        return estAssurePlusUnAn ;
    }

    // Setter
    public void setEstAssurePlusUnAn (boolean estAssurePlusUnAn){
        this.estAssurePlusUnAn = estAssurePlusUnAn ;
    }

    @Override
    // calculerRemise() modifié
    public double calculerRemise() {
        if (estAssurePlusUnAn) {
            return 0.05;
        } else {
            return 0.0;
        }
    }

    @Override
    public String toString(){
        // Aucune conversion ( String.format() est nécessaire car java convertie estAssurePlusUnAn (le boleen en texte false/true)
        return super.toString() + "|" + estAssurePlusUnAn ;
    }

    @Override
    public void afficher_infos(){

        super.afficher_infos();
        System.out.println("Particulier assuré plus d'un an : " + estAssurePlusUnAn ) ;

    }
}
