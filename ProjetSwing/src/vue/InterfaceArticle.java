package vue;

import dao.*;
import metier.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class InterfaceArticle extends JFrame {

    private JTable table;
    private JTextField chercher;
    private JTextField codeID;
    private JTextField nom;
    private JTextField quantite;
    private JTextField categorie;
    private JTextField prixField;
    private DefaultTableModel tableModel;
    private ArticleDAOImp articleDAO;

    public InterfaceArticle() {
        setTitle("Gestion des Articles");
        setBounds(100, 100, 902, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);
        articleDAO = new ArticleDAOImp();

        JPanel panel = new JPanel();
        panel.setBounds(10, 11, 290, 441);
        getContentPane().add(panel);
        panel.setLayout(null);

        JLabel lblChercher = new JLabel("Chercher Article ID");
        lblChercher.setForeground(new Color(64, 0, 0));
        lblChercher.setFont(new Font("Tahoma", Font.BOLD, 17));
        lblChercher.setBounds(0, 11, 186, 38);
        panel.add(lblChercher);

        chercher = new JTextField();
        chercher.setBounds(194, 23, 96, 20);
        panel.add(chercher);
        chercher.setColumns(10);

        JLabel lblCode = new JLabel("Code Article");
        lblCode.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblCode.setBounds(10, 113, 120, 14);
        panel.add(lblCode);

        codeID = new JTextField();
        codeID.setBounds(129, 112, 96, 20);
        panel.add(codeID);
        codeID.setColumns(10);

        JLabel lblNom = new JLabel("Nom Article");
        lblNom.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblNom.setBounds(10, 177, 120, 14);
        panel.add(lblNom);

        nom = new JTextField();
        nom.setBounds(129, 176, 96, 20);
        panel.add(nom);
        nom.setColumns(10);

        JLabel lblQuantite = new JLabel("Quantite");
        lblQuantite.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblQuantite.setBounds(10, 246, 96, 14);
        panel.add(lblQuantite);

        quantite = new JTextField();
        quantite.setBounds(129, 245, 96, 20);
        panel.add(quantite);
        quantite.setColumns(10);

        JLabel lblCategorie = new JLabel("Categorie ID");
        lblCategorie.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblCategorie.setBounds(10, 313, 120, 14);
        panel.add(lblCategorie);

        categorie = new JTextField();
        categorie.setBounds(129, 312, 96, 20);
        panel.add(categorie);
        categorie.setColumns(10);

        JLabel lblPrix = new JLabel("Prix");
        lblPrix.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblPrix.setBounds(10, 359, 120, 14);
        panel.add(lblPrix);

        prixField = new JTextField();
        prixField.setBounds(129, 358, 96, 20);
        panel.add(prixField);
        prixField.setColumns(10);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(310, 11, 568, 371);
        getContentPane().add(scrollPane);

        table = new JTable();
        table.setModel(new DefaultTableModel(
            new Object[][] {},
            new String[] { "Code", "Nom", "Categorie", "Quantite", "Prix" }
        ));
        scrollPane.setViewportView(table);

        JPanel panel_1 = new JPanel();
        panel_1.setBounds(309, 383, 569, 69);
        getContentPane().add(panel_1);
        panel_1.setLayout(null);

        JButton btnAdd = new JButton("ajouter");
        btnAdd.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnAdd.setBounds(0, 11, 123, 37);
        panel_1.add(btnAdd);

        JButton btnUpdate = new JButton("modifier");
        btnUpdate.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnUpdate.setBounds(142, 11, 123, 37);
        panel_1.add(btnUpdate);

        JButton btnDelete = new JButton("supprimer");
        btnDelete.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnDelete.setBounds(275, 11, 116, 37);
        panel_1.add(btnDelete);

        JButton btnHome = new JButton("deconnecter");
        btnHome.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnHome.setBounds(411, 11, 148, 37);
        panel_1.add(btnHome);

        chercher.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String input = chercher.getText().trim();
                if (!input.matches("\\d+")) {
                    clearForm();
                    return;
                }

                int code = Integer.parseInt(input);
                Article article = articleDAO.getById(code);

                if (article != null) {
                    codeID.setText(String.valueOf(article.getCodeArticle()));
                    nom.setText(article.getNom());
                    categorie.setText(String.valueOf(article.getCodeCategorie()));
                    quantite.setText(String.valueOf(article.getQuantite()));
                    prixField.setText(String.valueOf(article.getPrix()));
                } else {
                    clearForm();
                }
            }
        });

        btnAdd.addActionListener(e -> {
            if (codeID.getText().isEmpty() || nom.getText().isEmpty() || quantite.getText().isEmpty() ||
                prixField.getText().isEmpty() || categorie.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.", "Champs requis", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int codeArticle = Integer.parseInt(codeID.getText());

                if (articleExists(codeArticle)) {
                    JOptionPane.showMessageDialog(this, "Un article avec le code " + codeArticle + " existe déjà.", "Erreur d'ajout", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Article newArticle = new Article(codeArticle, nom.getText(),
                    Integer.parseInt(categorie.getText()), Integer.parseInt(quantite.getText()),
                    Double.parseDouble(prixField.getText()));

                articleDAO.add(newArticle);
                JOptionPane.showMessageDialog(this, "Ajout avec succès", "Succès", JOptionPane.INFORMATION_MESSAGE);
                refreshTable();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnUpdate.addActionListener(e -> {
            try {
                Article updatedArticle = new Article(
                    Integer.parseInt(codeID.getText()), nom.getText(),
                    Integer.parseInt(categorie.getText()), Integer.parseInt(quantite.getText()),
                    Double.parseDouble(prixField.getText())
                );

                articleDAO.update(updatedArticle);
                JOptionPane.showMessageDialog(this, "Mise à jour réussie.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur de mise à jour : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnDelete.addActionListener(e -> {
            try {
                int codeArticle = Integer.parseInt(codeID.getText());
                Article articleToDelete = articleDAO.getById(codeArticle);

                if (articleToDelete == null) {
                    JOptionPane.showMessageDialog(this, "L'article n'existe pas.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(this, "Voulez-vous supprimer cet article ?", "Confirmation", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    articleDAO.delete(articleToDelete);
                    JOptionPane.showMessageDialog(this, "Article supprimé.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                    refreshTable();
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur de suppression : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
            }
        });

        btnHome.addActionListener(e -> {
            this.dispose();
            new InterfaceResponsableAchat().setVisible(true);
        });

        tableModel = (DefaultTableModel) table.getModel();
        refreshTable();
        setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Article> articles = articleDAO.getAll();
        for (Article article : articles) {
            tableModel.addRow(new Object[] {
                article.getCodeArticle(),
                article.getNom(),
                article.getCodeCategorie(),
                article.getQuantite(),
                article.getPrix()
            });
        }
    }

    public boolean articleExists(int codeArticle) {
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement ps = conn.prepareStatement("SELECT * FROM Article WHERE codeArticle = ?")) {
            ps.setInt(1, codeArticle);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void clearForm() {
        codeID.setText("");
        nom.setText("");
        categorie.setText("");
        quantite.setText("");
        prixField.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InterfaceArticle::new);
    }
}
