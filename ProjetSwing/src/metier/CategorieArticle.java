package metier;


public class CategorieArticle {
    private int codeCategorie;
    private String nom;

    // Constructeur
    public CategorieArticle(int codeCategorie, String nom) {
        this.codeCategorie = codeCategorie;
        this.nom = nom;
    }
     public CategorieArticle() {
       
    }

    // Getters
    public int getCodeCategorie() {
        return codeCategorie;
    }

    public String getNom() {
        return nom;
    }

    // Setters
    public void setCodeCategorie(int codeCategorie) {
        this.codeCategorie = codeCategorie;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    // Méthode toString pour afficher les informations de la catégorie d'article
    @Override
    public String toString() {
        return "CategorieArticle{" +
                "codeCategorie=" + codeCategorie +
                ", nom='" + nom + '\'' +
                '}';
    }
}

