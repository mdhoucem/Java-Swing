
package vue;
import dao.*;
import metier.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class InterfaceLigneCommande extends JFrame {

    private JTextField codeCo = new JTextField();
    private JTextField jTextField5 = new JTextField();
    private JTextField jTextField6 = new JTextField();
    private JTextField jTextField7 = new JTextField();
    private JTable jTable1 = new JTable();
    private DefaultTableModel tableModel;
    private LigneCommandeDAO lignecommandeDAO = new LigneCommandeDAOImp();

    public InterfaceLigneCommande() {
        setTitle("Gestion des Lignes de Commande");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        JPanel jPanel2 = new JPanel(null);
        jPanel2.setBackground(new Color(192, 192, 192));
        jPanel2.setBorder(BorderFactory.createTitledBorder("Informations Ligne Commande"));
        jPanel2.setBounds(30, 30, 400, 250);

        JLabel jLabel6 = new JLabel("Code Commande :");
        jLabel6.setBounds(20, 30, 120, 25);
        jPanel2.add(jLabel6);
        codeCo.setBounds(150, 30, 200, 25);
        jPanel2.add(codeCo);

        JLabel jLabel7 = new JLabel("Code Article :");
        jLabel7.setBounds(20, 70, 120, 25);
        jPanel2.add(jLabel7);
        jTextField5.setBounds(150, 70, 200, 25);
        jPanel2.add(jTextField5);

        JLabel jLabel8 = new JLabel("Date (dd/MM/yyyy) :");
        jLabel8.setBounds(20, 110, 120, 25);
        jPanel2.add(jLabel8);
        jTextField7.setBounds(150, 110, 200, 25);
        jPanel2.add(jTextField7);

        JLabel jLabel9 = new JLabel("Quantité :");
        jLabel9.setBounds(20, 150, 120, 25);
        jPanel2.add(jLabel9);
        jTextField6.setBounds(150, 150, 200, 25);
        jPanel2.add(jTextField6);

        getContentPane().add(jPanel2);

        JButton jButton3 = new JButton("Modifier");
        jButton3.setBounds(450, 30, 126, 30);
        jButton3.addActionListener(e -> jButton3ActionPerformed());
        getContentPane().add(jButton3);

        JButton jButton4 = new JButton("Supprimer");
        jButton4.setBounds(450, 70, 126, 30);
        jButton4.addActionListener(e -> jButton4ActionPerformed());
        getContentPane().add(jButton4);

        JButton rechercher = new JButton("Rechercher");
        rechercher.setBounds(450, 110, 126, 30);
        rechercher.addActionListener(e -> jButton5ActionPerformed());
        getContentPane().add(rechercher);

        JButton actualiser = new JButton("Actualiser");
        actualiser.setBounds(450, 150, 126, 30);
        actualiser.addActionListener(e -> jButton6ActionPerformed());
        getContentPane().add(actualiser);

        JButton jButton7 = new JButton("Retour");
        jButton7.setBounds(450, 190, 126, 30);
        jButton7.addActionListener(e -> jButton7ActionPerformed());
        getContentPane().add(jButton7);

        tableModel = new DefaultTableModel(new Object[][]{}, new String[]{"CodeCommande", "CodeArticle", "Qte", "Date"});
        jTable1.setModel(tableModel);
        jTable1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int i = jTable1.getSelectedRow();
                codeCo.setText(tableModel.getValueAt(i, 0).toString());
                jTextField5.setText(tableModel.getValueAt(i, 1).toString());
                jTextField6.setText(tableModel.getValueAt(i, 2).toString());
                jTextField7.setText(tableModel.getValueAt(i, 3).toString());
            }
        });
        JScrollPane jScrollPane1 = new JScrollPane(jTable1);
        jScrollPane1.setBounds(30, 300, 800, 200);
        getContentPane().add(jScrollPane1);
    }

    private void jButton3ActionPerformed() {
        if (codeCo.getText().isEmpty() || jTextField5.getText().isEmpty() || jTextField6.getText().isEmpty() || jTextField7.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.", "Champs requis", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            int codeCommande = Integer.parseInt(codeCo.getText());
            int codeArticle = Integer.parseInt(jTextField5.getText());
            int qte = Integer.parseInt(jTextField6.getText());
            Date date = dateFormat.parse(jTextField7.getText());
            LigneCommande ligne = new LigneCommande(codeCommande, codeArticle, qte, date);
            lignecommandeDAO.update(ligne);
            JOptionPane.showMessageDialog(this, "Ligne de commande mise à jour.");
            refreshTable();
        } catch (NumberFormatException | ParseException ex) {
            JOptionPane.showMessageDialog(this, "Erreur de format : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButton4ActionPerformed() {
        try {
            int codeCommande = Integer.parseInt(codeCo.getText());
            
            LigneCommande ligne = lignecommandeDAO.getById(codeCommande);
            if (ligne != null) {
                lignecommandeDAO.delete(ligne);
                JOptionPane.showMessageDialog(this, "Ligne supprimée.");
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(this, "Ligne introuvable.");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButton5ActionPerformed() {
        try {
            int codeCommande = Integer.parseInt(codeCo.getText());
            LigneCommande lignes = lignecommandeDAO.getById(codeCommande);
            tableModel.setRowCount(0);
            tableModel.addRow(new Object[]{lignes.getCodeCommande(), lignes.getCodeArticle(), lignes.getQte(), lignes.getDate()});
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void jButton6ActionPerformed() {
        refreshTable();
    }

    private void jButton7ActionPerformed() {
        dispose();
        new InterfaceCommandeClient().setVisible(true);
    }

    private void refreshTable() {
        try {
            List<LigneCommande> lignes = lignecommandeDAO.getAll();
            tableModel.setRowCount(0);
            for (LigneCommande ligne : lignes) {
                tableModel.addRow(new Object[]{ligne.getCodeCommande(), ligne.getCodeArticle(), ligne.getQte(), ligne.getDate()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur : " + e.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfaceLigneCommande().setVisible(true));
    }
}
