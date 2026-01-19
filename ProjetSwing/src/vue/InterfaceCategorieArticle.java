package vue;
import dao.*;
import metier.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class InterfaceCategorieArticle extends JFrame {

    private JPanel jPanel1;
    private JLabel jLabel1, jLabel4, jLabel6;
    private JTextField jTextField1, jTextField2;
    private JButton jButton2, jButton3, jButton4, jButton5, jButton6, jButton8;
    private JTable jTable1;
    private JScrollPane jScrollPane1;
    private DefaultTableModel tableModel;
    private CategorieArticleDAOImp categoriearticleDAO = new CategorieArticleDAOImp();

    public InterfaceCategorieArticle() {
        initComponents();
        refreshTable();
    }

    private void initComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 600);
        getContentPane().setLayout(null);

        jPanel1 = new JPanel(null);
        jPanel1.setBounds(520, 77, 449, 453);
        jPanel1.setBorder(BorderFactory.createTitledBorder("Informations Catégorie"));
        getContentPane().add(jPanel1);

        jLabel1 = new JLabel("Code Catégorie:");
        jLabel1.setFont(new Font("Tahoma", Font.BOLD, 17));
        jLabel1.setBounds(92, 37, 150, 25);
        jPanel1.add(jLabel1);

        jTextField1 = new JTextField();
        jTextField1.setBounds(239, 40, 200, 25);
        jPanel1.add(jTextField1);

        jLabel4 = new JLabel("Nom:");
        jLabel4.setFont(new Font("Tahoma", Font.BOLD, 17));
        jLabel4.setBounds(92, 77, 150, 25);
        jPanel1.add(jLabel4);

        jTextField2 = new JTextField();
        jTextField2.setBounds(239, 83, 200, 25);
        jPanel1.add(jTextField2);

        jButton2 = new JButton("Ajouter");
        jButton2.setFont(new Font("Tahoma", Font.BOLD, 15));
        jButton2.setBounds(287, 160, 131, 40);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jPanel1.add(jButton2);

        jButton3 = new JButton("Modifier");
        jButton3.setFont(new Font("Tahoma", Font.BOLD, 15));
        jButton3.setBounds(92, 237, 150, 40);
        jButton3.addActionListener(this::jButton3ActionPerformed);
        jPanel1.add(jButton3);

        jButton4 = new JButton("Supprimer");
        jButton4.setFont(new Font("Tahoma", Font.BOLD, 15));
        jButton4.setBounds(287, 237, 131, 40);
        jButton4.addActionListener(this::jButton4ActionPerformed);
        jPanel1.add(jButton4);

        jButton5 = new JButton("Rechercher");
        jButton5.setFont(new Font("Tahoma", Font.BOLD, 15));
        jButton5.setBounds(90, 160, 152, 40);
        jButton5.addActionListener(this::jButton5ActionPerformed);
        jPanel1.add(jButton5);

        jButton6 = new JButton("Actualiser");
        jButton6.setFont(new Font("Tahoma", Font.BOLD, 15));
        jButton6.setBounds(92, 311, 150, 40);
        jButton6.addActionListener(this::jButton6ActionPerformed);
        jPanel1.add(jButton6);

        jButton8 = new JButton("deconnecter");
        jButton8.setFont(new Font("Tahoma", Font.BOLD, 15));
        jButton8.setBounds(287, 311, 131, 40);
        jButton8.addActionListener(this::jButton8ActionPerformed);
        jPanel1.add(jButton8);

        tableModel = new DefaultTableModel(new Object[][]{}, new String[]{"Code Catégorie", "Nom"});
        jTable1 = new JTable(tableModel);
        jTable1.setBackground(new Color(0, 0, 0, 80));
        jTable1.setForeground(Color.WHITE);
        jTable1.setFont(new Font("Times New Roman", Font.PLAIN, 11));
        jTable1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                jTable1MouseClicked(evt);
            }
        });

        jScrollPane1 = new JScrollPane(jTable1);
        jScrollPane1.setBounds(10, 77, 500, 453);
        getContentPane().add(jScrollPane1);
    }

    private void jButton2ActionPerformed(ActionEvent evt) {
        if (jTextField1.getText().isEmpty() || jTextField2.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.", "Champs requis", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            int codeCategorie = Integer.parseInt(jTextField1.getText());

            if (categoriearticleDAO.getById(codeCategorie) != null) {
                JOptionPane.showMessageDialog(this, "Une catégorie avec cet ID existe déjà.", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            CategorieArticle categorie = new CategorieArticle(codeCategorie, jTextField2.getText());
            categoriearticleDAO.add(categorie);
            refreshTable();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Code catégorie invalide.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButton3ActionPerformed(ActionEvent evt) {
        try {
            int codeCategorie = Integer.parseInt(jTextField1.getText());
            String nom = jTextField2.getText();

            CategorieArticle updatedCategorie = new CategorieArticle(codeCategorie, nom);
            categoriearticleDAO.update(updatedCategorie);
            refreshTable();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Code catégorie invalide.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButton4ActionPerformed(ActionEvent evt) {
        try {
            int codeCategorie = Integer.parseInt(jTextField1.getText());
            CategorieArticle cat = categoriearticleDAO.getById(codeCategorie);
            if (cat != null) {
                categoriearticleDAO.delete(cat);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Catégorie non trouvée.", "Erreur", JOptionPane.WARNING_MESSAGE);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur lors de la suppression.", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButton5ActionPerformed(ActionEvent evt) {
        try {
            int id = Integer.parseInt(jTextField1.getText());
            CategorieArticle cat = categoriearticleDAO.getById(id);
            if (cat != null) {
                tableModel.setRowCount(0);
                tableModel.addRow(new Object[]{cat.getCodeCategorie(), cat.getNom()});
            } else {
                JOptionPane.showMessageDialog(this, "Catégorie introuvable.", "Info", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID invalide.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButton6ActionPerformed(ActionEvent evt) {
        refreshTable();
    }

    private void jButton8ActionPerformed(ActionEvent evt) {
        dispose();
        new InterfaceResponsableAchat().setVisible(true);
    }

    private void jTable1MouseClicked(MouseEvent evt) {
        int i = jTable1.getSelectedRow();
        jTextField1.setText(tableModel.getValueAt(i, 0).toString());
        jTextField2.setText(tableModel.getValueAt(i, 1).toString());
    }

    private void refreshTable() {
        List<CategorieArticle> liste = categoriearticleDAO.getAll();
        tableModel.setRowCount(0);
        for (CategorieArticle cat : liste) {
            tableModel.addRow(new Object[]{cat.getCodeCategorie(), cat.getNom()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfaceCategorieArticle().setVisible(true));
    }
}
