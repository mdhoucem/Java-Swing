package metier;

public class Client {
    private int codeClient;
    private String nom;
    private String prenom;
    private String adresse;
    private String email;
    private String telephone;

    // Constructeur
    public Client(int codeClient, String nom, String prenom, String adresse, String email, String telephone) {
        this.codeClient = codeClient;
        this.nom = nom;
        this.prenom = prenom;
        this.adresse = adresse;
        this.email = email;
        this.telephone = telephone;
    }
     public Client() {
        // Initialisation par défaut ou laissez les champs vides selon vos besoins
    }

    // Getters
    public int getCodeClient() {
        return codeClient;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public String getAdresse() {
        return adresse;
    }

    public String getEmail() {
        return email;
    }

    public String getTelephone() {
        return telephone;
    }

    // Setters
    public void setCodeClient(int codeClient) {
        this.codeClient = codeClient;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAdresse(String adresse) {
        this.adresse = adresse;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    // Méthode toString pour afficher les informations du client
    @Override
    public String toString() {
        return "Client{" +
                "codeClient=" + codeClient +
                ", nom='" + nom + '\'' +
                ", prenom='" + prenom + '\'' +
                ", adresse='" + adresse + '\'' +
                ", email='" + email + '\'' +
                ", telephone='" + telephone + '\'' +
                '}';
    }
}

