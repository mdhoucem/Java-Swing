package vue;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.sql.*;
import java.util.List;
import dao.*;
import metier.*;

public class InterfaceEntreeStock extends JFrame {

    private ArticleDAO articleDAO = new ArticleDAOImp();
    private LigneAchatsDAO ligneAchatsDAO = new LigneAchatsDAOImp();

    private DefaultTableModel tableModelArticles;
    private DefaultTableModel tableModelLigneAchats;

    public InterfaceEntreeStock() {
        initComponents();
        tableModelLigneAchats = (DefaultTableModel) jTable1.getModel();
        tableModelArticles = (DefaultTableModel) jTable2.getModel();
        refreshArticlesTable();
        refreshLignesAchatsTable();
    }

    private void refreshArticlesTable() {
        try {
            List<Article> articles = articleDAO.getAll();
            tableModelArticles.setRowCount(0);
            for (Article a : articles) {
                tableModelArticles.addRow(new Object[]{
                        a.getCodeArticle(),
                        a.getNom(),
                        a.getPrix(),
                        a.getQuantite()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur chargement articles : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void refreshLignesAchatsTable() {
        try {
            List<LigneAchats> lignes = ligneAchatsDAO.getAll();
            tableModelLigneAchats.setRowCount(0);
            for (LigneAchats l : lignes) {
                tableModelLigneAchats.addRow(new Object[]{
                        l.getCodeBonAchat(),
                        l.getCodeArticle(),
                        l.getQte(),
                        l.getDate()
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur chargement lignes achat : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void initComponents() {
        setTitle("Entrée de Stock");
        setSize(600, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        jPanel1 = new JPanel(null);

        jLabel1 = new JLabel("Code Bon Achat:");
        jLabel2 = new JLabel("ID Article:");
        jLabel3 = new JLabel("Quantité:");

        codebonachat = new JTextField();
        idarticle = new JTextField();
        quantite = new JTextField();

        jButton1 = new JButton("Valider l'entrée");
        jButton6 = new JButton("Afficher Lignes Achat");
        jButtonRetour = new JButton("Déconnecter");

        jScrollPane1 = new JScrollPane();
        jTable1 = new JTable(new DefaultTableModel(
                new Object[][]{},
                new String[]{"Code Bon Achat", "Code Article", "Quantité", "Date"}
        ));
        jScrollPane1.setViewportView(jTable1);

        jScrollPane2 = new JScrollPane();
        jTable2 = new JTable(new DefaultTableModel(
                new Object[][]{},
                new String[]{"Code", "Nom", "Prix", "Quantité"}
        ));
        jScrollPane2.setViewportView(jTable2);

        // Positionnement
        jLabel1.setBounds(20, 30, 120, 30);
        jLabel2.setBounds(20, 70, 120, 30);
        jLabel3.setBounds(20, 110, 120, 30);
        codebonachat.setBounds(150, 30, 150, 30);
        idarticle.setBounds(150, 70, 150, 30);
        quantite.setBounds(150, 110, 150, 30);
        jButton1.setBounds(20, 160, 140, 30);
        jButton6.setBounds(180, 160, 170, 30);
        jButtonRetour.setBounds(400, 160, 150, 30);
        jScrollPane1.setBounds(20, 210, 530, 120);
        jScrollPane2.setBounds(20, 340, 530, 120);

        // Écouteurs
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jButton6.addActionListener(e -> refreshLignesAchatsTable());
        jButtonRetour.addActionListener(e -> {
            dispose();
            new InterfaceMagasinier().setVisible(true);
        });
        jTable1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int row = jTable1.getSelectedRow();
                if (row >= 0) {
                    codebonachat.setText(jTable1.getValueAt(row, 0).toString());
                    idarticle.setText(jTable1.getValueAt(row, 1).toString());
                    quantite.setText(jTable1.getValueAt(row, 2).toString());
                }
            }
        });

        // Ajout composants
        jPanel1.add(jLabel1);
        jPanel1.add(jLabel2);
        jPanel1.add(jLabel3);
        jPanel1.add(codebonachat);
        jPanel1.add(idarticle);
        jPanel1.add(quantite);
        jPanel1.add(jButton1);
        jPanel1.add(jButton6);
        jPanel1.add(jButtonRetour);
        jPanel1.add(jScrollPane1);
        jPanel1.add(jScrollPane2);

        add(jPanel1);
    }

    private void jButton1ActionPerformed(ActionEvent evt) {
        try {
            int codeBonAchat = Integer.parseInt(codebonachat.getText().trim());
            int codeArticle = Integer.parseInt(idarticle.getText().trim());
            int quantiteEntree = Integer.parseInt(quantite.getText().trim());

            Article article = articleDAO.getById(codeArticle);

            if (article != null) {
                // Mise à jour de la quantité de l’article existant
                int nouvelleQuantite = article.getQuantite() + quantiteEntree;
                article.setQuantite(nouvelleQuantite);
                articleDAO.update(article);
            } else {
                // Création d’un nouvel article avec code catégorie par défaut = 1
                String nomParDefaut = "Article" + codeArticle;
                int codeCategorieParDefaut = 1; // à adapter selon ton système
                double prixParDefaut = 0.0;

                Article nouveau = new Article(codeArticle, nomParDefaut, codeCategorieParDefaut, quantiteEntree, prixParDefaut);
                articleDAO.add(nouveau);
            }

            // Suppression de la ligne d’achat traitée
            try (Connection conn = SingletonConnection.getInstance()) {
                PreparedStatement deleteStmt = conn.prepareStatement(
                    "DELETE FROM LigneAchats WHERE codeBonAchat = ? AND codeArticle = ?");
                deleteStmt.setInt(1, codeBonAchat);
                deleteStmt.setInt(2, codeArticle);
                int rows = deleteStmt.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Entrée validée et ligne supprimée.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Ligne introuvable à supprimer.", "Information", JOptionPane.WARNING_MESSAGE);
                }

                refreshLignesAchatsTable();
                refreshArticlesTable();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Champs numériques invalides.", "Erreur", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur en base : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfaceEntreeStock().setVisible(true));
    }

    private JPanel jPanel1;
    private JLabel jLabel1, jLabel2, jLabel3;
    private JTextField codebonachat, idarticle, quantite;
    private JButton jButton1, jButton6, jButtonRetour;
    private JScrollPane jScrollPane1, jScrollPane2;
    private JTable jTable1, jTable2;
}
