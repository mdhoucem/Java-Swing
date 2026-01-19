package metier;
import java.util.*;
import java.util.Date;

public class LigneCommande {
    private int codeCommande;
    private int codeArticle;
    private int qte;
    private Date date;

    // Constructeur
    public LigneCommande(int codeCommande, int codeArticle, int qte, Date date) {
        this.codeCommande = codeCommande;
        this.codeArticle = codeArticle;
        this.qte = qte;
        this.date = date;
    }
    public LigneCommande() {
     
    }

    // Getters
    public int getCodeCommande() {
        return codeCommande;
    }

    public int getCodeArticle() {
        return codeArticle;
    }

    public int getQte() {
        return qte;
    }

    public Date getDate() {
        return date;
    }

    // Setters
    public void setCodeCommande(int codeCommande) {
        this.codeCommande = codeCommande;
    }

    public void setCodeArticle(int codeArticle) {
        this.codeArticle = codeArticle;
    }

    public void setQte(int qte) {
        this.qte = qte;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    // Méthode toString pour afficher les informations de la ligne de commande
    @Override
    public String toString() {
        return "LigneCommande{" +
                "codeCommande=" + codeCommande +
                ", codeArticle=" + codeArticle +
                ", qte=" + qte +
                ", date=" + date +
                '}';
    }
}

