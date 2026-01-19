package dao;
import metier.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClientDAOImp implements ClientDAO {

    @Override
    public void add(Client client) {
        try (Connection conn = SingletonConnection.getInstance()) {
            String query = "INSERT INTO Client (codeClient, nom, prenom, adresse, email, telephone) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, client.getCodeClient());
            statement.setString(2, client.getNom());
            statement.setString(3, client.getPrenom());
            statement.setString(4, client.getAdresse());
            statement.setString(5, client.getEmail());
            statement.setString(6, client.getTelephone());
            statement.executeUpdate();
            System.out.println("Client ajouté avec succès.");
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de l'ajout du client", e);
        }
    }

    @Override
    public void delete(Client client) {
        try (Connection conn = SingletonConnection.getInstance()) {
            String query = "DELETE FROM Client WHERE codeClient = ?";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, client.getCodeClient());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucun client avec le code " + client.getCodeClient() + " n'a été trouvé.");
            } else {
                System.out.println("Client supprimé avec succès.");
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la suppression du client", e);
        }
    }

    @Override
    public void update(Client client) {
        try (Connection conn = SingletonConnection.getInstance()) {
            String query = "UPDATE Client SET nom = ?, prenom = ?, adresse = ?, email = ?, telephone = ? WHERE codeClient = ?";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setString(1, client.getNom());
            statement.setString(2, client.getPrenom());
            statement.setString(3, client.getAdresse());
            statement.setString(4, client.getEmail());
            statement.setString(5, client.getTelephone());
            statement.setInt(6, client.getCodeClient());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucun client avec le code " + client.getCodeClient() + " n'a été trouvé.");
            } else {
                System.out.println("Client mis à jour avec succès.");
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la mise à jour du client", e);
        }
    }

    @Override
    public List<Client> getAll() {
        List<Client> clients = new ArrayList<>();
        try (Connection conn = SingletonConnection.getInstance()) {
            String query = "SELECT * FROM Client";
            PreparedStatement statement = conn.prepareStatement(query);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
                Client client = new Client();
                client.setCodeClient(rs.getInt("codeClient"));
                client.setNom(rs.getString("nom"));
                client.setPrenom(rs.getString("prenom"));
                client.setAdresse(rs.getString("adresse"));
                client.setEmail(rs.getString("email"));
                client.setTelephone(rs.getString("telephone"));
                clients.add(client);
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la récupération de tous les clients", e);
        }
        return clients;
    }

    @Override
    public Client getById(int id) {
        Client client = null;
        try (Connection conn = SingletonConnection.getInstance()) {
            String query = "SELECT * FROM Client WHERE codeClient = ?";
            PreparedStatement statement = conn.prepareStatement(query);
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            if (rs.next()) {
                client = new Client();
                client.setCodeClient(rs.getInt("codeClient"));
                client.setNom(rs.getString("nom"));
                client.setPrenom(rs.getString("prenom"));
                client.setAdresse(rs.getString("adresse"));
                client.setEmail(rs.getString("email"));
                client.setTelephone(rs.getString("telephone"));
            } else {
                System.out.println("Aucun client avec le code " + id + " n'a été trouvé.");
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la récupération du client par code", e);
        }
        return client;
    }
}

