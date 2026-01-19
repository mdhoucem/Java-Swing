package dao;

import metier.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CommandeClientDAOImp implements CommandeClientDAO {

    @Override
public void add(CommandeClient commande) {
    try (Connection conn = SingletonConnection.getInstance()) {
        String query = "INSERT INTO CommandeClient (codeCommande, dateCommande, codeClient, montant) VALUES (?, ?, ?, ?)";
        PreparedStatement statement = conn.prepareStatement(query);
        statement.setInt(1, commande.getCodeCommande());
        statement.setDate(2, new java.sql.Date(commande.getDateCommande().getTime()));
        statement.setInt(3, commande.getCodeClient());
        statement.setDouble(4, commande.getMontant());
        statement.executeUpdate();
        System.out.println("Commande client ajoutée avec succès.");
    } catch (SQLException e) {
        throw new DAOException("Erreur lors de l'ajout de la commande client", e);
    }
}

@Override
public void delete(CommandeClient commande) {
    try (Connection conn = SingletonConnection.getInstance()) {
        String query = "DELETE FROM CommandeClient WHERE codeCommande = ?";
        PreparedStatement statement = conn.prepareStatement(query);
        statement.setInt(1, commande.getCodeCommande());
        int rowsAffected = statement.executeUpdate();
        if (rowsAffected == 0) {
            System.out.println("Aucune commande client avec l'ID " + commande.getCodeCommande() + " n'a été trouvée.");
        } else {
            System.out.println("Commande client supprimée avec succès.");
        }
    } catch (SQLException e) {
        throw new DAOException("Erreur lors de la suppression de la commande client", e);
    }
}

@Override
public void update(CommandeClient commande) {
    try (Connection conn =SingletonConnection.getInstance()) {
        String query = "UPDATE CommandeClient SET dateCommande = ?, codeClient = ?, montant = ? WHERE codeCommande = ?";
        PreparedStatement statement = conn.prepareStatement(query);
        statement.setDate(1, new java.sql.Date(commande.getDateCommande().getTime()));
        statement.setInt(2, commande.getCodeClient());
        statement.setDouble(3, commande.getMontant());
        statement.setInt(4, commande.getCodeCommande());
        int rowsAffected = statement.executeUpdate();
        if (rowsAffected == 0) {
            System.out.println("Aucune commande client avec l'ID " + commande.getCodeCommande() + " n'a été trouvée.");
        } else {
            System.out.println("Commande client mise à jour avec succès.");
        }
    } catch (SQLException e) {
        throw new DAOException("Erreur lors de la mise à jour de la commande client", e);
    }
}

@Override
public List<CommandeClient> getAll() {
    List<CommandeClient> commandes = new ArrayList<>();
    try (Connection conn = SingletonConnection.getInstance()) {
        String query = "SELECT * FROM CommandeClient";
        PreparedStatement statement = conn.prepareStatement(query);
        ResultSet rs = statement.executeQuery();
        while (rs.next()) {
            CommandeClient commande = new CommandeClient();
            commande.setCodeCommande(rs.getInt("codeCommande"));
            commande.setDateCommande(rs.getDate("dateCommande"));
            commande.setCodeClient(rs.getInt("codeClient"));
            commande.setMontant(rs.getDouble("montant"));
            commandes.add(commande);
        }
    } catch (SQLException e) {
        throw new DAOException("Erreur lors de la récupération de toutes les commandes clients", e);
    }
    return commandes;
}

@Override
public CommandeClient getById(int id) {
    CommandeClient commande = null;
    try (Connection conn = SingletonConnection.getInstance()) {
        String query = "SELECT * FROM CommandeClient WHERE codeCommande = ?";
        PreparedStatement statement = conn.prepareStatement(query);
        statement.setInt(1, id);
        ResultSet rs = statement.executeQuery();
        if (rs.next()) {
            commande = new CommandeClient();
            commande.setCodeCommande(rs.getInt("codeCommande"));
            commande.setDateCommande(rs.getDate("dateCommande"));
            commande.setCodeClient(rs.getInt("codeClient"));
            commande.setMontant(rs.getDouble("montant"));
        } else {
            System.out.println("Aucune commande client avec l'ID " + id + " n'a été trouvée.");
        }
    } catch (SQLException e) {
        throw new DAOException("Erreur lors de la récupération de la commande client par ID", e);
    }
    return commande;
}
}

