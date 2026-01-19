package metier;
import java.util.*;

public class BonAchat {
    private int codeBonAchat;
    private Date dateAchat;
    private int codeFournisseur;

    // Constructeur
    public BonAchat(int codeBonAchat, Date dateAchat, int codeFournisseur) {
        this.codeBonAchat = codeBonAchat;
        this.dateAchat = dateAchat;
        this.codeFournisseur = codeFournisseur;
    }
    public BonAchat() {
        // Initialisation par défaut ou laissez les champs vides selon vos besoins
    }
    // Getters
    public int getCodeBonAchat() {
        return codeBonAchat;
    }

    public Date getDateAchat() {
        return dateAchat;
    }

    public int getCodeFournisseur() {
        return codeFournisseur;
    }

    // Setters
    public void setCodeBonAchat(int codeBonAchat) {
        this.codeBonAchat = codeBonAchat;
    }

    public void setDateAchat(Date dateAchat) {
        this.dateAchat = dateAchat;
    }

    public void setCodeFournisseur(int codeFournisseur) {
        this.codeFournisseur = codeFournisseur;
    }

    // Méthode toString pour afficher les informations du bon d'achat
    @Override
    public String toString() {
        return "BonAchat{" +
                "codeBonAchat=" + codeBonAchat +
                ", dateAchat=" + dateAchat +
                ", codeFournisseur=" + codeFournisseur +
                '}';
    }
}

