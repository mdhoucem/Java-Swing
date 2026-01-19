package metier;

public class Article {
    private int codeArticle;
    private String nom;
    private int codeCategorie;
    private int quantite;
    private double prix;

    // Constructeur
 public Article(int codeArticle,String nom, int codeCategorie,int quantite,double prix) {
        this.codeArticle = codeArticle;
        this.nom=nom;
        this.codeCategorie = codeCategorie;
        this.quantite=quantite;
        this.prix=prix;
    }
 public Double getPrix() {
     return prix;
 }

 public void setPrix(Double prix) {
     this.prix = prix;
 }
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
public Article() {
        // Initialisation par défaut ou laissez les champs vides selon vos besoins
}
    // Getters

    public int getQuantite() {
        return quantite;
    }

    public void setQuantite(int quantite) {
        this.quantite = quantite;
    }



    // Setters
    public void setCodeArticle(int codeArticle) {
        this.codeArticle = codeArticle;
    }

   

    public void setCodeCategorie(int codeCategorie) {
        this.codeCategorie = codeCategorie;
    }

    // Méthode toString pour afficher les informations de l'article
    @Override
    public String toString() {
        return "Article{" +
                "codeArticle=" + codeArticle +
                
                ", codeCategorie=" + codeCategorie +
                '}';
    }

    public int getCodeArticle() {
        return codeArticle   ; 
       
    }

    public int getCodeCategorie() {
       return codeCategorie;
    }
}
