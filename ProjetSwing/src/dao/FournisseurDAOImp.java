package dao;


import metier.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class FournisseurDAOImp implements FournisseurDAO {

    @Override
    public void add(Fournisseur fournisseur) {
        String query = "INSERT INTO Fournisseur (codeFournisseur, nom, adresse, telephone) VALUES (?, ?, ?, ?)";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, fournisseur.getCodeFournisseur());
            statement.setString(2, fournisseur.getNom());
            statement.setString(3, fournisseur.getAdresse());
            statement.setString(4, fournisseur.getTelephone());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucun fournisseur n'a été ajouté.");
            } else {
                System.out.println("Fournisseur ajouté avec succès.");
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de l'ajout du fournisseur", e);
        }
    }

    @Override
    public void delete(Fournisseur fournisseur) {
        String query = "DELETE FROM Fournisseur WHERE codeFournisseur = ?";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, fournisseur.getCodeFournisseur());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucun fournisseur avec le code " + fournisseur.getCodeFournisseur() + " n'a été trouvé.");
            } else {
                System.out.println("Fournisseur supprimé avec succès.");
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la suppression du fournisseur", e);
        }
    }

    @Override
    public void update(Fournisseur fournisseur) {
        String query = "UPDATE Fournisseur SET nom = ?, adresse = ?, telephone = ? WHERE codeFournisseur = ?";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setString(1, fournisseur.getNom());
            statement.setString(2, fournisseur.getAdresse());
            statement.setString(3, fournisseur.getTelephone());
            statement.setInt(4, fournisseur.getCodeFournisseur());
            int rowsAffected = statement.executeUpdate();
            if (rowsAffected == 0) {
                System.out.println("Aucun fournisseur avec le code " + fournisseur.getCodeFournisseur() + " n'a été trouvé.");
            } else {
                System.out.println("Fournisseur mis à jour avec succès.");
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la mise à jour du fournisseur", e);
        }
    }

    @Override
    public List<Fournisseur> getAll() {
        List<Fournisseur> fournisseurs = new ArrayList<>();
        String query = "select * from fournisseur";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                Fournisseur fournisseur = new Fournisseur();
                fournisseur.setCodeFournisseur(rs.getInt("codeFournisseur"));
                fournisseur.setNom(rs.getString("nom"));
                fournisseur.setAdresse(rs.getString("adresse"));
                fournisseur.setTelephone(rs.getString("telephone"));
                fournisseurs.add(fournisseur);
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la récupération de tous les fournisseurs", e);
        }
        return fournisseurs;
    }

    @Override
    public Fournisseur getById(int id) {
        Fournisseur fournisseur = null;
        String query = "SELECT * FROM Fournisseur WHERE codeFournisseur = ?";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    fournisseur = new Fournisseur();
                    fournisseur.setCodeFournisseur(rs.getInt("codeFournisseur"));
                    fournisseur.setNom(rs.getString("nom"));
                    fournisseur.setAdresse(rs.getString("adresse"));
                    fournisseur.setTelephone(rs.getString("telephone"));
                } else {
                    System.out.println("Aucun fournisseur avec le code " + id + " n'a été trouvé.");
                }
            }
        } catch (SQLException e) {
            throw new DAOException("Erreur lors de la récupération du fournisseur par ID", e);
        }
        return fournisseur;
    }

    public List<LigneAchats> getByBonAchat(int codeBonAchat) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
