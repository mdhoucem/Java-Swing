package vue;

import dao.ArticleDAOImp;
import dao.SingletonConnection;
import metier.Article;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.sql.*;
import java.util.List;

public class InterfaceVisualisationArticles extends JFrame {

    private ArticleDAOImp articleDAO;
    private JTable jTable2;
    private DefaultTableModel tableModel;
    private JTextField articleField;
    private JTextField categorieField;
    private JButton homeButton;

    public InterfaceVisualisationArticles() {
        setTitle("Visualisation des Articles");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        articleDAO = new ArticleDAOImp();

        initComponents();
        refreshTable();
    }

    private void initComponents() {
        JPanel topPanel = new JPanel(null);
        topPanel.setBounds(10, 20, 760, 65);
        topPanel.setBackground(new Color(255, 255, 255, 80));
        getContentPane().add(topPanel);

        JLabel labelNom = new JLabel("Nom Article : ");
        labelNom.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelNom.setBounds(10, 11, 130, 29);
        topPanel.add(labelNom);

        articleField = new JTextField();
        articleField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        articleField.setBounds(140, 13, 114, 29);
        topPanel.add(articleField);

        JLabel labelCategorie = new JLabel("Catégorie : ");
        labelCategorie.setFont(new Font("Times New Roman", Font.BOLD, 20));
        labelCategorie.setBounds(280, 11, 120, 29);
        topPanel.add(labelCategorie);

        categorieField = new JTextField();
        categorieField.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        categorieField.setBounds(400, 13, 114, 29);
        topPanel.add(categorieField);

        homeButton = new JButton("Home");
        homeButton.setFont(new Font("Times New Roman", Font.BOLD, 18));
        homeButton.setBounds(610, 13, 120, 35);
        topPanel.add(homeButton);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 90, 760, 350);
        getContentPane().add(scrollPane);

        jTable2 = new JTable();
        jTable2.setFont(new Font("Times New Roman", Font.PLAIN, 14));
        jTable2.setRowHeight(22);
        tableModel = new DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Nom", "Prix", "Catégorie", "Quantité"}
        );
        jTable2.setModel(tableModel);
        scrollPane.setViewportView(jTable2);

        KeyAdapter searchListener = new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                searchArticles();
               
            }
        };
        articleField.addKeyListener(searchListener);
        categorieField.addKeyListener(searchListener);
        
        homeButton.addActionListener(e -> {
            dispose();
            try {
				new InterfaceResponsableVente().setVisible(true);
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
        });
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Article> articles = articleDAO.getAll();
        for (Article article : articles) {
            tableModel.addRow(new Object[]{
                    article.getCodeArticle(),
                    article.getNom(),
                    article.getPrix(),
                    article.getCodeCategorie(),
                    article.getQuantite()
            });
        }
    }

    private void searchCategorie() {
        //String nomProduit = articleField.getText().trim();
        String id = categorieField.getText().trim();

        String sql = "SELECT codeArticle, nom, prix, codeCategorie, quantite FROM article " +
                "WHERE codeCategorie LIKE ? ";

        try (Connection con = SingletonConnection.getInstance();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, id);
            

            try (ResultSet rs = pst.executeQuery()) {
                DefaultTableModel model = new DefaultTableModel();
                model.setColumnIdentifiers(new Object[]{"ID", "Nom", "Prix", "Catégorie", "Quantité"});

                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("codeArticle"),
                            rs.getString("nom"),
                            rs.getDouble("prix"),
                            rs.getInt("codeCategorie"),
                            rs.getInt("quantite")
                    });
                }

                jTable2.setModel(model);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la recherche : " + e.getMessage(),
                    "Erreur SQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    
    
    
    private void searchArticles() {
        String nomProduit = articleField.getText().trim();
        String nomCategorie = categorieField.getText().trim();

        String sql = "SELECT codeArticle, nom, prix, codeCategorie, quantite FROM article " +
                     "WHERE nom LIKE ? ";

        try (Connection con = SingletonConnection.getInstance();
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, "%" + nomProduit + "%");
            //pst.setString(2, "%" + nomCategorie + "%");

            try (ResultSet rs = pst.executeQuery()) {
                DefaultTableModel model = new DefaultTableModel();
                model.setColumnIdentifiers(new Object[]{"ID", "Nom", "Prix", "Catégorie", "Quantité"});

                while (rs.next()) {
                    model.addRow(new Object[]{
                            rs.getInt("codeArticle"),
                            rs.getString("nom"),
                            rs.getDouble("prix"),
                            rs.getInt("codeCategorie"),
                            rs.getInt("quantite")
                    });
                }

                jTable2.setModel(model);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la recherche : " + e.getMessage(),
                    "Erreur SQL", JOptionPane.ERROR_MESSAGE);
        }
    }

    
    
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfaceVisualisationArticles().setVisible(true));
    }
}
