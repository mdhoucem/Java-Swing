package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import metier.Article;
public class ArticleDAOImp implements ArticleDAO {

    @Override
    public void add(Article article) {
        if (articleExists(article.getCodeArticle())) {
            System.out.println("Larticle avec le code " + article.getCodeArticle() + " existe déjà.");
            return;
        }
        
        String query = "INSERT INTO Article (codeArticle, nom, codeCategorie, quantite,prix) VALUES (?,  ?, ?, ?,?)";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, article.getCodeArticle());
            statement.setString(2, article.getNom());
            statement.setInt(3, article.getCodeCategorie());
            statement.setInt(4, article.getQuantite());
            statement.setDouble(5, article.getPrix());

            statement.executeUpdate();
            System.out.println("Article ajouté avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Article article) {
        if (!articleExists(article.getCodeArticle())) {
            System.out.println("L'article avec le code " + article.getCodeArticle() + " n'existe pas.");
            return;
        }
        
        String query = "DELETE FROM Article WHERE codeArticle = ?";
        try (Connection conn =  SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, article.getCodeArticle());
            statement.executeUpdate();
            System.out.println("Article supprimé avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Article article) {
        // Vérifier si l'article existe avant de tenter la mise à jour
        if (!articleExists(article.getCodeArticle())) {
            System.out.println("L'article avec le code " + article.getCodeArticle() + " n'existe pas.");
            return;
        }
/*
        String query = "UPDATE Article SET nom = ?, codeCategorie = ?, quantite = ? WHERE codeArticle = ?";

        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {

            // Définir les valeurs pour la requête préparée
            statement.setString(1, article.getNom());           // Nom de l'article
            statement.setInt(2, article.getCodeCategorie());    // Code de la catégorie
            statement.setInt(3, article.getQuantite());         // Quantité de l'article
            statement.setInt(4, article.getCodeArticle());      // Code de l'article à mettre à jour (dans la clause WHERE)
            statement.setDouble(5, article.getPrix()); 
            // Exécuter la mise à jour
            int rowsAffected = statement.executeUpdate();

            // Vérifier si la mise à jour a eu lieu
            if (rowsAffected > 0) {
                System.out.println("Article mis à jour avec succès.");
            } else {
                System.out.println("Aucun article n'a été mis à jour.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            throw new DAOException("Erreur lors de la mise à jour de l'article", e);
        }*/
        
        
        
        
        String query = "UPDATE Article SET nom = ?, codeCategorie = ?, quantite = ?, prix = ? WHERE codeArticle = ?";

        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {

            statement.setString(1, article.getNom());
            statement.setInt(2, article.getCodeCategorie());
            statement.setInt(3, article.getQuantite());
            statement.setDouble(4, article.getPrix());  // Ajouté ici
            statement.setInt(5, article.getCodeArticle()); // Code article en dernier

            int rowsAffected = statement.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Article mis à jour avec succès.");
            } else {
                System.out.println("Aucun article mis à jour.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }



    public List<Article> getAll() {
        List<Article> articles = new ArrayList<>();
        String query = "SELECT * FROM Article";
        try (Connection conn =  SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Article article = new Article();
                article.setCodeArticle(rs.getInt("codeArticle"));
                article.setNom(rs.getString("nom"));
                
                article.setCodeCategorie(rs.getInt("codeCategorie"));
                article.setQuantite(rs.getInt("quantite"));
                article.setPrix(rs.getDouble("prix"));

                articles.add(article);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return articles;
    }

    @Override
    public Article getById(int id) {
        Article article = null;
        String query = "SELECT * FROM Article WHERE codeArticle = ?";
        try (Connection conn =  SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    article = new Article();
                    article.setCodeArticle(rs.getInt("codeArticle"));
                    article.setNom(rs.getString("nom"));
                  
                    article.setCodeCategorie(rs.getInt("codeCategorie"));
                    article.setQuantite(rs.getInt("quantite"));
                    article.setPrix(rs.getDouble("prix"));

                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return article;
    }
    
    // Méthode pour vérifier si un article existe déjà dans la base de données
    private boolean articleExists(int codeArticle) {
        String query = "SELECT * FROM Article WHERE codeArticle = ?";
        try (Connection conn =  SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, codeArticle);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next(); // Si rs.next() retourne true, l'article existe déjà
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // En cas d'erreur, considérons par défaut que l'article n'existe pas
        }
    }

	@Override
	public void add(Object object) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void delete(Object object) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update(Object object) {
		// TODO Auto-generated method stub
		
	}
}


