package vue;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import dao.FournisseurDAOImp;
import metier.Fournisseur;
import java.util.List;

public class InterfaceFournisseur extends JFrame {
    private JFrame frame;
    private JTable table;
    private JTextField chercher;
    private JTextField codeFournisseur;
    private JTextField nom;
    private JTextField adresse;
    private JTextField telephone;
    private DefaultTableModel tableModel;
    private FournisseurDAOImp fournisseurDAO;

    public InterfaceFournisseur() {
        initialize();
        fournisseurDAO = new FournisseurDAOImp();
        tableModel = (DefaultTableModel) table.getModel();
        refreshTable();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Fournisseur> fournisseurs = fournisseurDAO.getAll();
        for (Fournisseur f : fournisseurs) {
            Object[] rowData = {
                f.getCodeFournisseur(),
                f.getNom(),
                f.getAdresse(),
                f.getTelephone()
            };
            tableModel.addRow(rowData);
        }
    }

    private void clearForm() {
        codeFournisseur.setText("");
        nom.setText("");
        adresse.setText("");
        telephone.setText("");
    }

    private void initialize() {
        frame = new JFrame("Gestion des Fournisseurs");
        frame.setBounds(100, 100, 850, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().setLayout(null);

        JPanel panel = new JPanel();
        panel.setBounds(10, 11, 270, 430);
        frame.getContentPane().add(panel);
        panel.setLayout(null);

        JLabel lblSearch = new JLabel("Chercher Code Fournisseur");
        lblSearch.setFont(new Font("Tahoma", Font.BOLD, 15));
        lblSearch.setBounds(10, 11, 250, 25);
        panel.add(lblSearch);

        chercher = new JTextField();
        chercher.setBounds(10, 40, 250, 25);
        panel.add(chercher);

        JLabel lblCode = new JLabel("Code Fournisseur");
        lblCode.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblCode.setBounds(10, 138, 126, 14);
        panel.add(lblCode);

        codeFournisseur = new JTextField();
        codeFournisseur.setBounds(134, 136, 96, 20);
        panel.add(codeFournisseur);

        JLabel lblNom = new JLabel("Nom");
        lblNom.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNom.setBounds(10, 188, 95, 14);
        panel.add(lblNom);

        nom = new JTextField();
        nom.setBounds(134, 186, 96, 20);
        panel.add(nom);

        JLabel lblTel = new JLabel("Téléphone");
        lblTel.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblTel.setBounds(10, 236, 95, 14);
        panel.add(lblTel);

        telephone = new JTextField();
        telephone.setBounds(134, 234, 96, 20);
        panel.add(telephone);

        JLabel lblAdresse = new JLabel("Adresse");
        lblAdresse.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblAdresse.setBounds(10, 281, 95, 14);
        panel.add(lblAdresse);

        adresse = new JTextField();
        adresse.setBounds(134, 279, 96, 20);
        panel.add(adresse);

        chercher.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) {
                String input = chercher.getText().trim();
                if (!input.matches("\\d+")) {
                    clearForm();
                    return;
                }
                int code = Integer.parseInt(input);
                Fournisseur f = fournisseurDAO.getById(code);
                if (f != null) {
                    codeFournisseur.setText(String.valueOf(f.getCodeFournisseur()));
                    nom.setText(f.getNom());
                    adresse.setText(f.getAdresse());
                    telephone.setText(f.getTelephone());
                } else {
                    clearForm();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(290, 11, 530, 300);
        frame.getContentPane().add(scrollPane);

        table = new JTable();
        table.setModel(new DefaultTableModel(new Object[][] {}, new String[] {
            "Code", "Nom", "Adresse", "Téléphone"
        }));
        scrollPane.setViewportView(table);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                codeFournisseur.setText(table.getValueAt(row, 0).toString());
                nom.setText(table.getValueAt(row, 1).toString());
                adresse.setText(table.getValueAt(row, 2).toString());
                telephone.setText(table.getValueAt(row, 3).toString());
            }
        });

        JPanel btnPanel = new JPanel();
        btnPanel.setBounds(290, 330, 546, 100);
        frame.getContentPane().add(btnPanel);
        btnPanel.setLayout(null);

        JButton btnAdd = new JButton("Ajouter");
        btnAdd.setBounds(0, 30, 100, 30);
        btnPanel.add(btnAdd);
        btnAdd.addActionListener(e -> {
            try {
                int code = Integer.parseInt(codeFournisseur.getText());
                if (nom.getText().trim().isEmpty() || adresse.getText().trim().isEmpty() || telephone.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.");
                    return;
                }
                if (fournisseurDAO.getById(code) != null) {
                    JOptionPane.showMessageDialog(frame, "Un fournisseur avec ce code existe déjà.");
                    return;
                }
                Fournisseur f = new Fournisseur(code, nom.getText(), adresse.getText(), telephone.getText());
                fournisseurDAO.add(f);
                refreshTable();
                clearForm();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Code invalide.");
            }
        });

        JButton btnUpdate = new JButton("Modifier");
        btnUpdate.setBounds(110, 30, 100, 30);
        btnPanel.add(btnUpdate);
        btnUpdate.addActionListener(e -> {
            try {
                int code = Integer.parseInt(codeFournisseur.getText());
                if (nom.getText().trim().isEmpty() || adresse.getText().trim().isEmpty() || telephone.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Veuillez remplir tous les champs.");
                    return;
                }
                Fournisseur f = new Fournisseur(code, nom.getText(), adresse.getText(), telephone.getText());
                fournisseurDAO.update(f);
                refreshTable();
                clearForm();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Code invalide.");
            }
        });

        JButton btnDelete = new JButton("Supprimer");
        btnDelete.setBounds(220, 30, 100, 30);
        btnPanel.add(btnDelete);
        btnDelete.addActionListener(e -> {
            try {
                int code = Integer.parseInt(codeFournisseur.getText());
                String nomText = nom.getText();
                String adresseText = adresse.getText();
                String telephoneText = telephone.getText();

                if (nomText.isEmpty() || adresseText.isEmpty() || telephoneText.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Veuillez sélectionner un fournisseur à supprimer.");
                    return;
                }

                Fournisseur f = new Fournisseur(code, nomText, adresseText, telephoneText);
                int confirmation = JOptionPane.showConfirmDialog(frame, "Confirmer la suppression ?", "Supprimer", JOptionPane.YES_NO_OPTION);
                if (confirmation == JOptionPane.YES_OPTION) {
                    fournisseurDAO.delete(f);
                    refreshTable();
                    clearForm();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame, "Code invalide.");
            }
        });

        JButton btnClear = new JButton("Vider");
        btnClear.setBounds(330, 30, 79, 30);
        btnPanel.add(btnClear);
        btnClear.addActionListener(e -> clearForm());

        JButton btnDeconnecter = new JButton("Déconnecter");
        btnDeconnecter.setBounds(429, 30, 100, 30);
        btnPanel.add(btnDeconnecter);
        btnDeconnecter.addActionListener(e -> {
            new InterfaceResponsableAchat().setVisible(true);
            frame.dispose();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new InterfaceFournisseur());
    }
}
