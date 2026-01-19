package vue;

import dao.*;
import metier.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.List;

public class InterfaceSortieStock extends JFrame {

    private JTextField codecommande, idarticle, quantite;
    private JButton jButton1, jButton3, jButton4, jButton6;
    private JTable jTable1, jTable2;
    private DefaultTableModel tableModel1, tableModel2;
    private ArticleDAO articleDAO = new ArticleDAOImp();

    public InterfaceSortieStock() {
        setTitle("Sortie de Stock");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1050, 600);
        setLayout(null);

        // === PANEL DE SAISIE ===
        JPanel jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        jPanel1.setBounds(580, 70, 420, 450);
        jPanel1.setBorder(BorderFactory.createTitledBorder("Gestion Sortie de Stock"));
        add(jPanel1);

        JLabel jLabel3 = new JLabel("Code Commande:");
        jLabel3.setBounds(20, 30, 120, 25);
        jPanel1.add(jLabel3);

        codecommande = new JTextField();
        codecommande.setBounds(160, 30, 200, 30);
        jPanel1.add(codecommande);

        JLabel jLabel2 = new JLabel("Code Article:");
        jLabel2.setBounds(20, 80, 120, 25);
        jPanel1.add(jLabel2);

        idarticle = new JTextField();
        idarticle.setBounds(160, 80, 200, 30);
        jPanel1.add(idarticle);

        JLabel jLabel4 = new JLabel("Quantité:");
        jLabel4.setBounds(20, 130, 120, 25);
        jPanel1.add(jLabel4);

        quantite = new JTextField();
        quantite.setBounds(160, 130, 200, 30);
        jPanel1.add(quantite);

        jButton1 = new JButton("Valider Sortie");
        jButton1.setBounds(110, 180, 180, 40);
        jPanel1.add(jButton1);

        jButton6 = new JButton("Afficher Commandes");
        jButton6.setBounds(110, 230, 180, 40);
        jPanel1.add(jButton6);

        jButton3 = new JButton("Afficher Articles");
        jButton3.setBounds(110, 280, 180, 40);
        jPanel1.add(jButton3);

        jButton4 = new JButton("Retour");
        jButton4.setBounds(110, 330, 180, 40);
        jPanel1.add(jButton4);

        // === TABLE 1 : LIGNES DE COMMANDE ===
        tableModel1 = new DefaultTableModel(new String[]{"CodeCommande", "CodeArticle", "Quantité", "Date"}, 0);
        jTable1 = new JTable(tableModel1);
        JScrollPane scrollPane1 = new JScrollPane(jTable1);
        scrollPane1.setBounds(20, 30, 530, 200);
        add(scrollPane1);

        // === TABLE 2 : ARTICLES ===
        tableModel2 = new DefaultTableModel(new String[]{"CodeArticle", "Nom", "CodeCatégorie", "Quantité"}, 0);
        jTable2 = new JTable(tableModel2);
        JScrollPane scrollPane2 = new JScrollPane(jTable2);
        scrollPane2.setBounds(20, 250, 530, 250);
        add(scrollPane2);

        // === LISTENERS ===
        jTable1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int selectedRow = jTable1.getSelectedRow();
                codecommande.setText(jTable1.getValueAt(selectedRow, 0).toString());
                idarticle.setText(jTable1.getValueAt(selectedRow, 1).toString());
                quantite.setText(jTable1.getValueAt(selectedRow, 2).toString());
            }
        });

        jButton1.addActionListener(e -> validerSortieStock());
        jButton6.addActionListener(e -> afficherLignesCommande());
        jButton3.addActionListener(e -> afficherArticles());
        jButton4.addActionListener(e -> {
            new InterfaceMagasinier().setVisible(true);
            dispose();
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void validerSortieStock() {
        try {
            int codeSortieStock = Integer.parseInt(codecommande.getText().trim());
            int codeArticle = Integer.parseInt(idarticle.getText().trim());
            int quantiteSortie = Integer.parseInt(quantite.getText().trim());

            Article article = articleDAO.getById(codeArticle);
            if (article != null) {
                int nouvelleQuantite = article.getQuantite() - quantiteSortie;

                if (nouvelleQuantite < 0) {
                    int result = JOptionPane.showConfirmDialog(this, "Stock insuffisant. Continuer ?", "Alerte", JOptionPane.YES_NO_OPTION);
                    if (result != JOptionPane.YES_OPTION) return;
                }

                article.setQuantite(nouvelleQuantite);
                articleDAO.update(article);
                refreshTableArticles();

                try (Connection conn = SingletonConnection.getInstance()) {
                    PreparedStatement deleteStmt = conn.prepareStatement("DELETE FROM lignecommande WHERE codeCommande = ? AND codeArticle = ?");
                    deleteStmt.setInt(1, codeSortieStock);
                    deleteStmt.setInt(2, codeArticle);
                    int rowsAffected = deleteStmt.executeUpdate();

                    if (rowsAffected > 0) {
                        JOptionPane.showMessageDialog(this, "Sortie validée. Ligne supprimée.");
                        afficherLignesCommande();
                    } else {
                        JOptionPane.showMessageDialog(this, "Aucune ligne trouvée à supprimer.");
                    }
                }

            } else {
                JOptionPane.showMessageDialog(this, "Article introuvable.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }

    private void afficherLignesCommande() {
        try {
            LigneCommandeDAO ligneCommandeDAO = new LigneCommandeDAOImp();
            List<LigneCommande> lignes = ligneCommandeDAO.getAll();
            tableModel1.setRowCount(0);
            for (LigneCommande l : lignes) {
                tableModel1.addRow(new Object[]{l.getCodeCommande(), l.getCodeArticle(), l.getQte(), l.getDate()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur de récupération : " + ex.getMessage());
        }
    }

    private void afficherArticles() {
        try {
            List<Article> articles = articleDAO.getAll();
            tableModel2.setRowCount(0);
            for (Article a : articles) {
                tableModel2.addRow(new Object[]{a.getCodeArticle(), a.getNom(), a.getCodeCategorie(), a.getQuantite()});
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur d'affichage des articles.");
        }
    }

    private void refreshTableArticles() {
        afficherArticles();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InterfaceSortieStock::new);
    }
}
