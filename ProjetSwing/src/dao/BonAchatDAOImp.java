package dao;


import metier.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class BonAchatDAOImp implements BonAchatDAO {

    @Override
    public void add(BonAchat bonAchat) {
        if (bonAchatExists(bonAchat.getCodeBonAchat())) {
            System.out.println("Le bon d'achat avec le code " + bonAchat.getCodeBonAchat() + " existe déjà.");
            return;
        }
        
        String query = "INSERT INTO BonAchat (codeBonAchat, dateAchat, codeFournisseur) VALUES (?, ?, ?)";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, bonAchat.getCodeBonAchat());
            statement.setDate(2, new java.sql.Date(bonAchat.getDateAchat().getTime()));
            statement.setInt(3, bonAchat.getCodeFournisseur());
            statement.executeUpdate();
            System.out.println("Bon d'achat ajouté avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(BonAchat bonAchat) {
        if (!bonAchatExists(bonAchat.getCodeBonAchat())) {
            System.out.println("Le bon d'achat avec le code " + bonAchat.getCodeBonAchat() + " n'existe pas.");
            return;
        }
        
        String query = "DELETE FROM BonAchat WHERE codeBonAchat = ?";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, bonAchat.getCodeBonAchat());
            statement.executeUpdate();
            System.out.println("Bon d'achat supprimé avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(BonAchat bonAchat) {
        if (!bonAchatExists(bonAchat.getCodeBonAchat())) {
            System.out.println("Le bon d'achat avec le code " + bonAchat.getCodeBonAchat() + " n'existe pas.");
            return;
        }
        
        String query = "UPDATE BonAchat SET dateAchat = ?, codeFournisseur = ? WHERE codeBonAchat = ?";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setDate(1, new java.sql.Date(bonAchat.getDateAchat().getTime()));
            statement.setInt(2, bonAchat.getCodeFournisseur());
            statement.setInt(3, bonAchat.getCodeBonAchat());
            statement.executeUpdate();
            System.out.println("Bon d'achat mis à jour avec succès.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<BonAchat> getAll() {
        List<BonAchat> bonsAchat = new ArrayList<>();
        String query = "SELECT * FROM BonAchat";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query);
             ResultSet rs = statement.executeQuery()) {
            while (rs.next()) {
                BonAchat bonAchat = new BonAchat();
                bonAchat.setCodeBonAchat(rs.getInt("codeBonAchat"));
                bonAchat.setDateAchat(rs.getDate("dateAchat"));
                bonAchat.setCodeFournisseur(rs.getInt("codeFournisseur"));
                bonsAchat.add(bonAchat);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bonsAchat;
    }

    @Override
    public BonAchat getById(int id) {
        BonAchat bonAchat = null;
        String query = "SELECT * FROM BonAchat WHERE codeBonAchat = ?";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    bonAchat = new BonAchat();
                    bonAchat.setCodeBonAchat(rs.getInt("codeBonAchat"));
                    bonAchat.setDateAchat(rs.getDate("dateAchat"));
                    bonAchat.setCodeFournisseur(rs.getInt("codeFournisseur"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return bonAchat;
    }
    
    // Méthode pour vérifier si un bon d'achat existe déjà dans la base de données
    public boolean bonAchatExists(int codeBonAchat) {
        String query = "SELECT * FROM BonAchat WHERE codeBonAchat = ?";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, codeBonAchat);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next(); // Si rs.next() retourne true, le bon d'achat existe déjà
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false; // En cas d'erreur, considérons par défaut que le bon d'achat n'existe pas
        }
    }
    
}


