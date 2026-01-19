package metier;
import java.util.Date;

public class CommandeClient {
    private int codeCommande;
    private Date dateCommande;
    private int codeClient;
    private double Montant;

    public double getMontant() {
        return Montant;
    }

    public void setMontant(double Montant) {
        this.Montant = Montant;
    }

    // Constructeur
    public CommandeClient(int codeCommande, Date dateCommande, int codeClient,double Montant) {
        this.codeCommande = codeCommande;
        this.dateCommande = dateCommande;
        this.codeClient = codeClient;
        this.Montant=Montant;
    }
     public CommandeClient() {
        // Initialisation par défaut ou laissez les champs vides selon vos besoins
    }

    // Getters
    public int getCodeCommande() {
        return codeCommande;
    }

    public Date getDateCommande() {
        return dateCommande;
    }

    public int getCodeClient() {
        return codeClient;
    }

    // Setters
    public void setCodeCommande(int codeCommande) {
        this.codeCommande = codeCommande;
    }

    public void setDateCommande(Date dateCommande) {
        this.dateCommande = dateCommande;
    }

    public void setCodeClient(int codeClient) {
        this.codeClient = codeClient;
    }

    // Méthode toString pour afficher les informations de la commande client
    @Override
    public String toString() {
        return "CommandeClient{" +
                "codeCommande=" + codeCommande +
                ", dateCommande=" + dateCommande +
                ", codeClient=" + codeClient +
                '}';
    }
}


