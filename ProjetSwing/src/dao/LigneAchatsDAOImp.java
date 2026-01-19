package dao;


import metier.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LigneAchatsDAOImp implements LigneAchatsDAO {

    // Méthode pour ajouter une ligne d'achat
    @Override
    public void add(LigneAchats ligneAchats) {
        String query = "INSERT INTO LigneAchats (codeBonAchat, codeArticle, qte, date) VALUES (?, ?, ?, ?)";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, ligneAchats.getCodeBonAchat());
            preparedStatement.setInt(2, ligneAchats.getCodeArticle());
            preparedStatement.setInt(3, ligneAchats.getQte());
            preparedStatement.setDate(4, new java.sql.Date(ligneAchats.getDate().getTime()));
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune ligne d'achat n'a été ajoutée.");
            } else {
                System.out.println("Ligne d'achat ajoutée avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de l'ajout de la ligne d'achat", ex);
        }
    }

    // Méthode pour supprimer une ligne d'achat
    @Override
public void delete(LigneAchats ligneAchats) {
        String query = "DELETE FROM LigneAchats WHERE codeBonAchat = ? AND codeArticle = ?";
        try (Connection connection =  SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, ligneAchats.getCodeBonAchat());
            preparedStatement.setInt(2, ligneAchats.getCodeArticle());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune ligne d'achat avec le code bon achat " + ligneAchats.getCodeBonAchat() +
                                   " et le code article " + ligneAchats.getCodeArticle() + " n'a été trouvée.");
            } else {
                System.out.println("Ligne d'achat supprimée avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la suppression de la ligne d'achat", ex);
        }
    }

    // Méthode pour mettre à jour une ligne d'achat
    @Override
    public void update(LigneAchats ligneAchats) {
        String query = "UPDATE LigneAchats SET qte = ?, date = ? WHERE codeBonAchat = ? AND codeArticle = ?";
        try (Connection connection =  SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, ligneAchats.getQte());
            preparedStatement.setDate(2, new java.sql.Date(ligneAchats.getDate().getTime()));
            preparedStatement.setInt(3, ligneAchats.getCodeBonAchat());
            preparedStatement.setInt(4, ligneAchats.getCodeArticle());
            int rowsAffected = preparedStatement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucune ligne d'achat avec le code bon achat " + ligneAchats.getCodeBonAchat() +
                                   " et le code article " + ligneAchats.getCodeArticle() + " n'a été trouvée.");
            } else {
                System.out.println("Ligne d'achat mise à jour avec succès.");
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la mise à jour de la ligne d'achat", ex);
        }
    }

    // Méthode pour récupérer toutes les lignes d'achat
    @Override
    public List<LigneAchats> getAll() {
        List<LigneAchats> ligneAchatsList = new ArrayList<>();
        String query = "SELECT * FROM LigneAchats ";
        try (Connection connection = SingletonConnection.getInstance();
             Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            while (resultSet.next()) {
                LigneAchats ligneAchats = new LigneAchats(
                        resultSet.getInt("codeBonAchat"),
                        resultSet.getInt("codeArticle"),
                        resultSet.getInt("qte"),
                        resultSet.getDate("date")
                );
                ligneAchatsList.add(ligneAchats);
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la récupération de toutes les lignes d'achat", ex);
        }
        return ligneAchatsList;
    }


    // Méthode pour récupérer une ligne d'achat par son identifiant
    @Override
    public LigneAchats getById(int id) {
        LigneAchats ligneAchats = null;
        String query = "SELECT * FROM LigneAchats WHERE codeBonAchat = ?";
        try (Connection connection = SingletonConnection.getInstance();
             PreparedStatement preparedStatement = connection.prepareStatement(query)) {
            preparedStatement.setInt(1, id);
            try (ResultSet resultSet = preparedStatement.executeQuery()) {
                if (resultSet.next()) {
                    ligneAchats = new LigneAchats(
                            resultSet.getInt("codeBonAchat"),
                            resultSet.getInt("codeArticle"),
                            resultSet.getInt("qte"),
                            resultSet.getDate("date")
                    );
                } else {
                    System.out.println("Aucune ligne d'achat avec le code bon achat " + id + " n'a été trouvée.");
                }
            }
        } catch (SQLException ex) {
            throw new DAOException("Erreur lors de la récupération de la ligne d'achat par ID", ex);
        }
        return ligneAchats;
    }
    @Override
public List<LigneAchats> getAllById(int codeBonAchat) {
    List<LigneAchats> ligneAchatsList = new ArrayList<>();
    String query = "SELECT * FROM LigneAchats WHERE codeBonAchat = ?";
    try (Connection connection =  SingletonConnection.getInstance();
         PreparedStatement preparedStatement = connection.prepareStatement(query)) {
        preparedStatement.setInt(1, codeBonAchat);
        try (ResultSet resultSet = preparedStatement.executeQuery()) {
            while (resultSet.next()) {
                LigneAchats ligneAchats = new LigneAchats(
                        resultSet.getInt("codeBonAchat"),
                        resultSet.getInt("codeArticle"),
                        resultSet.getInt("qte"),
                        resultSet.getDate("date")
                );
                ligneAchatsList.add(ligneAchats);
            }
        }
    } catch (SQLException ex) {
        throw new DAOException("Erreur lors de la récupération des lignes d'achat par code de bon d'achat", ex);
    }
    return ligneAchatsList;
}

    @Override
public LigneAchats getById(int codeBonAchat, int codeArticle) {
    LigneAchats ligneAchats = null;
    String query = "SELECT * FROM LigneAchats WHERE codeBonAchat = ? AND codeArticle = ?";
    try (Connection connection =  SingletonConnection.getInstance();
         PreparedStatement preparedStatement = connection.prepareStatement(query)) {
        preparedStatement.setInt(1, codeBonAchat);
        preparedStatement.setInt(2, codeArticle);
        try (ResultSet resultSet = preparedStatement.executeQuery()) {
            if (resultSet.next()) {
                ligneAchats = new LigneAchats(
                        resultSet.getInt("codeBonAchat"),
                        resultSet.getInt("codeArticle"),
                        resultSet.getInt("qte"),
                        resultSet.getDate("date")
                );
            } else {
                System.out.println("Aucune ligne d'achat avec le code bon achat " + codeBonAchat + " et le code article " + codeArticle + " n'a été trouvée.");
            }
        }
    } catch (SQLException ex) {
        throw new DAOException("Erreur lors de la récupération de la ligne d'achat par code bon d'achat et code article", ex);
    }
    return ligneAchats;
}
}
