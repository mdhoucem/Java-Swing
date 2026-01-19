package metier;
import java.util.Date;
public class LigneAchats {
    private int codeBonAchat;
    private int codeArticle;
    private int qte;
    private Date date;

    // Constructeur
    public LigneAchats(int codeBonAchat, int codeArticle, int qte, Date date) {
        this.codeBonAchat = codeBonAchat;
        this.codeArticle = codeArticle;
        this.qte = qte;
        this.date = date;
    }

    public LigneAchats() {
       
    }

    // Getters et Setters
    public int getCodeBonAchat() {
        return codeBonAchat;
    }

    public void setCodeBonAchat(int codeBonAchat) {
        this.codeBonAchat = codeBonAchat;
    }

    public int getCodeArticle() {
        return codeArticle;
    }

    public void setCodeArticle(int codeArticle) {
        this.codeArticle = codeArticle;
    }

    public int getQte() {
        return qte;
    }

    public void setQte(int qte) {
        this.qte = qte;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    // Méthode toString pour afficher les informations de la ligne d'achat
    @Override
    public String toString() {
        return "LigneAchats{" +
                "codeBonAchat=" + codeBonAchat +
                ", codeArticle=" + codeArticle +
                ", qte=" + qte +
                ", date=" + date +
                '}';
    }
}
