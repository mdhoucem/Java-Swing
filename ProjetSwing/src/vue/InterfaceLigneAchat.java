package vue;
import dao.*;
import metier.*;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InterfaceLigneAchat extends JFrame {

    private JTable jTable1;
    private JTextField jTextField4, jTextField5, jTextField6, jTextField7;
    private DefaultTableModel tableModel;

    public InterfaceLigneAchat() {
        initComponents();
        refreshTable();
    }

    private void initComponents() {
        setTitle("Gestion des Lignes d'Achat");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        JLabel jLabel1 = new JLabel("Code Bon Achat");
        jLabel1.setBounds(30, 20, 120, 25);
        getContentPane().add(jLabel1);

        jTextField4 = new JTextField();
        jTextField4.setBounds(160, 20, 150, 25);
        getContentPane().add(jTextField4);

        JLabel jLabel6 = new JLabel("Code Article");
        jLabel6.setBounds(30, 60, 120, 25);
        getContentPane().add(jLabel6);

        jTextField5 = new JTextField();
        jTextField5.setBounds(160, 60, 150, 25);
        getContentPane().add(jTextField5);

        JLabel jLabel7 = new JLabel("Quantité");
        jLabel7.setBounds(30, 100, 120, 25);
        getContentPane().add(jLabel7);

        jTextField6 = new JTextField();
        jTextField6.setBounds(160, 100, 150, 25);
        getContentPane().add(jTextField6);

        JLabel jLabel8 = new JLabel("Date Achat ");
        jLabel8.setBounds(30, 140, 180, 25);
        getContentPane().add(jLabel8);

        jTextField7 = new JTextField();
        jTextField7.setBounds(160, 140, 150, 25);
        getContentPane().add(jTextField7);

        JButton jButton3 = new JButton("add");
        jButton3.setBounds(30, 180, 120, 30);
        jButton3.addActionListener(this::modifierLigne);
        getContentPane().add(jButton3);

        JButton jButton4 = new JButton("delete");
        jButton4.setBounds(160, 180, 120, 30);
        jButton4.addActionListener(this::supprimerLigne);
        getContentPane().add(jButton4);

        JButton jButton5 = new JButton("Rechercher par ID");
        jButton5.setBounds(290, 180, 150, 30);
        jButton5.addActionListener(this::rechercherParId);
        getContentPane().add(jButton5);

        JButton jButton6 = new JButton("Afficher tout");
        jButton6.setBounds(450, 180, 120, 30);
        jButton6.addActionListener(this::afficherTout);
        getContentPane().add(jButton6);

        JButton jButton7 = new JButton("Retour");
        jButton7.setBounds(580, 180, 100, 30);
        jButton7.addActionListener(evt -> {
            dispose();
            try {
               new InterfaceBonAchat().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
        getContentPane().add(jButton7);

        tableModel = new DefaultTableModel(new String[]{"Code Bon Achat", "Code Article", "Quantité", "Date Achat"}, 0);
        jTable1 = new JTable(tableModel);
        jTable1.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int i = jTable1.getSelectedRow();
                jTextField4.setText(tableModel.getValueAt(i, 0).toString());
                jTextField5.setText(tableModel.getValueAt(i, 1).toString());
                jTextField6.setText(tableModel.getValueAt(i, 2).toString());
                jTextField7.setText(tableModel.getValueAt(i, 3).toString());
            }
        });

        JScrollPane jScrollPane1 = new JScrollPane(jTable1);
        jScrollPane1.setBounds(30, 230, 650, 200);
        getContentPane().add(jScrollPane1);

        setSize(730, 500);
        setLocationRelativeTo(null);
    }

    private void refreshTable() {
        try {
            LigneAchatsDAO dao = new LigneAchatsDAOImp();
            List<LigneAchats> list = dao.getAll();
            tableModel.setRowCount(0);
            for (LigneAchats ligne : list) {
                tableModel.addRow(new Object[]{
                        ligne.getCodeBonAchat(),
                        ligne.getCodeArticle(),
                        ligne.getQte(),
                        new SimpleDateFormat("dd/MM/yyyy").format(ligne.getDate())
                });
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void modifierLigne(ActionEvent evt) {
        if (jTextField5.getText().isEmpty() || jTextField6.getText().isEmpty()
                || jTextField4.getText().isEmpty() || jTextField7.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.", "Champs requis", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
            int codeBonAchat = Integer.parseInt(jTextField4.getText());
            int codeArticle = Integer.parseInt(jTextField5.getText());
            int qte = Integer.parseInt(jTextField6.getText());
            Date dateAchat = dateFormat.parse(jTextField7.getText());

            LigneAchats ligne = new LigneAchats(codeBonAchat, codeArticle, qte, dateAchat);
            new LigneAchatsDAOImp().update(ligne);
            JOptionPane.showMessageDialog(this, "Mise à jour réussie.");
            refreshTable();
        } catch (NumberFormatException | ParseException ex) {
            JOptionPane.showMessageDialog(this, "Erreur de format : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void supprimerLigne(ActionEvent evt) {
        try {
            if (jTextField4.getText().isEmpty() || jTextField5.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Saisir code bon d'achat et article.");
                return;
            }

            int codeBonAchat = Integer.parseInt(jTextField4.getText());
            int codeArticle = Integer.parseInt(jTextField5.getText());

            LigneAchatsDAO dao = new LigneAchatsDAOImp();
            LigneAchats ligne = dao.getById(codeBonAchat, codeArticle);
            if (ligne == null) {
                JOptionPane.showMessageDialog(this, "Ligne introuvable.");
                return;
            }

            dao.delete(ligne);
            JOptionPane.showMessageDialog(this, "Suppression réussie.");
            refreshTable();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void rechercherParId(ActionEvent evt) {
        try {
            if (jTextField4.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Saisir ID du bon d'achat.");
                return;
            }

            int id = Integer.parseInt(jTextField4.getText());
            List<LigneAchats> list = new LigneAchatsDAOImp().getAllById(id);
            tableModel.setRowCount(0);

            for (LigneAchats ligne : list) {
                tableModel.addRow(new Object[]{
                        ligne.getCodeBonAchat(),
                        ligne.getCodeArticle(),
                        ligne.getQte(),
                        new SimpleDateFormat("dd/MM/yyyy").format(ligne.getDate())
                });
            }

            if (list.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Aucune ligne trouvée.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erreur : " + ex.getMessage());
        }
    }

    private void afficherTout(ActionEvent evt) {
        refreshTable();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfaceLigneAchat().setVisible(true));
    }
}
















