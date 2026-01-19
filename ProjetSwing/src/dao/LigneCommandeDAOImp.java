package dao;

import metier.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LigneCommandeDAOImp implements LigneCommandeDAO {

    // Méthode pour ajouter une ligne de commande
    @Override
    public void add(LigneCommande ligneCommande) {
        String query = "INSERT INTO LigneCommande (codeCommande, codeArticle, qte, date) VALUES (?, ?, ?, ?)";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, ligneCommande.getCodeCommande());
            preparedStatement.setInt(2, ligneCommande.getCodeArticle());
            preparedStatement.setInt(3, ligneCommande.getQte());
            preparedStatement.setDate(4, new java.sql.Date(ligneCommande.getDate().getTime()));
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune ligne de commande n'a été ajoutée.");
            } else {
                System.out.println("Ligne de commande ajoutée avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de l'ajout de la ligne de commande", ex);
        }
    }

    // Méthode pour supprimer une ligne de commande
    @Override
    public void delete(LigneCommande ligneCommande) {
        String query = "DELETE FROM LigneCommande WHERE codeCommande = ? AND codeArticle = ?";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, ligneCommande.getCodeCommande());
            preparedStatement.setInt(2, ligneCommande.getCodeArticle());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune ligne de commande avec le code commande " + ligneCommande.getCodeCommande() +
                                   " et le code article " + ligneCommande.getCodeArticle() + " n'a été trouvée.");
            } else {
                System.out.println("Ligne de commande supprimée avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la suppression de la ligne de commande", ex);
        }
    }

    // Méthode pour mettre à jour une ligne de commande
    @Override
    public void update(LigneCommande ligneCommande) {
        String query = "UPDATE LigneCommande SET qte = ?, date = ? WHERE codeCommande = ? AND codeArticle = ?";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, ligneCommande.getQte());
            preparedStatement.setDate(2, new java.sql.Date(ligneCommande.getDate().getTime()));
            preparedStatement.setInt(3, ligneCommande.getCodeCommande());
            preparedStatement.setInt(4, ligneCommande.getCodeArticle());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune ligne de commande avec le code commande " + ligneCommande.getCodeCommande() +
                                   " et le code article " + ligneCommande.getCodeArticle() + " n'a été trouvée.");
            } else {
                System.out.println("Ligne de commande mise à jour avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la mise à jour de la ligne de commande", ex);
        }
    }

    // Méthode pour récupérer toutes les lignes de commande
    @Override
    public List<LigneCommande> getAll() {
        List<LigneCommande> ligneCommandeList = new ArrayList<>();
        String query = "SELECT * FROM LigneCommande";
        try (Connection connection = SingletonConnection.getInstance();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                LigneCommande ligneCommande = new LigneCommande(
                        resultSet.getInt("codeCommande"),
                        resultSet.getInt("codeArticle"),
                        resultSet.getInt("qte"),
                        resultSet.getDate("date")
                );
                ligneCommandeList.add(ligneCommande);
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la récupération de toutes les lignes de commande", ex);
        }
        return ligneCommandeList;
    }

    // Méthode pour récupérer une ligne de commande par son identifiant
    @Override
    public LigneCommande getById(int id) {
        LigneCommande ligneCommande = null;
        String query = "SELECT * FROM LigneCommande WHERE codeCommande = ?";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    ligneCommande = new LigneCommande(
                            resultSet.getInt("codeCommande"),
                            resultSet.getInt("codeArticle"),
                            resultSet.getInt("qte"),
                            resultSet.getDate("date")
                    );
                } else {
                    System.out.println("Aucune ligne de commande avec le code commande " + id + " n'a été trouvée.");
                }
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la récupération de la ligne de commande par ID", ex);
        }
        return ligneCommande;
    }
 @Override
public List<LigneCommande> getAllById(int codeCommande) {
    List<LigneCommande> ligneCommandeList = new ArrayList<>();
    String query = "SELECT * FROM LigneCommande WHERE codeBonAchat = ?";
    try (Connection connection = SingletonConnection.getInstance();
         PreparedStatement preparedStatement = connection.prepareStatement(query)) {
        preparedStatement.setInt(1, codeCommande);
        try (ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                LigneCommande ligneCommande = new LigneCommande(
                        resultSet.getInt("codeCommande"),
                        resultSet.getInt("codeArticle"),
                        resultSet.getInt("qte"),
                        resultSet.getDate("date")
                );
                ligneCommandeList.add(ligneCommande);
            }
        }
    } catch (SQLException ex) {
        throw new DAOException("Erreur lors de la récupération des lignes d'achat par code de bon d'achat", ex);
    }
    return ligneCommandeList;
}

    @Override
public LigneCommande getById(int codeCommande, int codeArticle) {
    LigneCommande ligneCommande = null;
    String query = "SELECT * FROM LigneCommande WHERE codeBonAchat = ? AND codeArticle = ?";
    try (Connection connection = SingletonConnection.getInstance();
         PreparedStatement preparedStatement = connection.prepareStatement(query)) {
        preparedStatement.setInt(1, codeCommande);
        preparedStatement.setInt(2, codeArticle);
        try (ResultSet resultSet = preparedStatement.executeQuery()) {
            if (resultSet.next()) {
                ligneCommande = new LigneCommande(
                        resultSet.getInt("codeCommande"),
                        resultSet.getInt("codeArticle"),
                        resultSet.getInt("qte"),
                        resultSet.getDate("date")
                );
            } else {
                System.out.println("Aucune ligne de commande avec le code bon achat " + codeCommande + " et le code article " + codeArticle + " n'a été trouvée.");
            }
        }
    } catch (SQLException ex) {
        throw new DAOException("Erreur lors de la récupération de la ligne d'achat par code bon d'achat et code article", ex);
    }
    return ligneCommande;
}
    
    
}


