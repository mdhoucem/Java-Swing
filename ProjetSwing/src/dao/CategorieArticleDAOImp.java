package dao;

import metier.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CategorieArticleDAOImp implements CategorieArticleDAO {

    @Override
    public void add(CategorieArticle categorieArticle) {
        String query = "INSERT INTO categorie (codeCategorie, nom) VALUES (?, ?)";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, categorieArticle.getCodeCategorie());
            preparedStatement.setString(2, categorieArticle.getNom());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune catégorie d'article n'a été ajoutée.");
            } else {
                System.out.println("Catégorie d'article ajoutée avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de l'ajout de la catégorie d'article", ex);
        }
    }

    @Override
    public void delete(CategorieArticle categorieArticle) {
        String query = "DELETE FROM categorie WHERE codeCategorie = ?";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, categorieArticle.getCodeCategorie());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune catégorie d'article avec le code " + categorieArticle.getCodeCategorie() + " n'a été trouvée.");
            } else {
                System.out.println("Catégorie d'article supprimée avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la suppression de la catégorie d'article", ex);
        }
    }

    @Override
    public void update(CategorieArticle categorieArticle) {
        String query = "UPDATE CategorieArticle SET nom = ? WHERE codeCategorie = ?";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setString(1, categorieArticle.getNom());
            preparedStatement.setInt(2, categorieArticle.getCodeCategorie());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune catégorie d'article avec le code " + categorieArticle.getCodeCategorie() + " n'a été trouvée.");
            } else {
                System.out.println("Catégorie d'article mise à jour avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la mise à jour de la catégorie d'article", ex);
        }
    }

    @Override
    public List<CategorieArticle> getAll() {
        List<CategorieArticle> categorieArticleList = new ArrayList<>();
        String query = "SELECT * FROM categorie";
        try (Connection connection = SingletonConnection.getInstance();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                CategorieArticle categorieArticle = new CategorieArticle(
                        resultSet.getInt("codeCategorie"),
                        resultSet.getString("nom")
                );
                categorieArticleList.add(categorieArticle);
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la récupération de toutes les catégories d'articles", ex);
        }
        return categorieArticleList;
    }

    @Override
    public CategorieArticle getById(int id) {
        CategorieArticle categorieArticle = null;
        String query = "SELECT * FROM categorie WHERE codeCategorie = ?";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    categorieArticle = new CategorieArticle(
                            resultSet.getInt("codeCategorie"),
                            resultSet.getString("nom")
                    );
                } else {
                    System.out.println("Aucune catégorie d'article avec le code " + id + " n'a été trouvée.");
                }
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la récupération de la catégorie d'article par ID", ex);
        }
        return categorieArticle;
    }
}
