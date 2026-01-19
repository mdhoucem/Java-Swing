package metier;

public class Fournisseur {
    private int codeFournisseur;
    private String nom;
    private String adresse;
    private String telephone;

    // Constructeur
    public Fournisseur(int codeFournisseur, String nom, String adresse, String telephone) {
        this.codeFournisseur = codeFournisseur;
        this.nom = nom;
        this.adresse = adresse;
        this.telephone = telephone;
    }
    public Fournisseur() {
        // Initialisation par défaut ou laissez les champs vides selon vos besoins
    }

    // Getters
    public int getCodeFournisseur() {
        return codeFournisseur;
    }

    public String getNom() {
        return nom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getTelephone() {
        return telephone;
    }

    // Setters
    public void setCodeFournisseur(int codeFournisseur) {
        this.codeFournisseur = codeFournisseur;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    // Méthode toString pour afficher les informations du fournisseur
    @Override
    public String toString() {
        return "Fournisseur{" +
                "codeFournisseur=" + codeFournisseur +
                ", nom='" + nom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}

