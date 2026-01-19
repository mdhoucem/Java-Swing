package vue;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import dao.*;
import metier.Client;

import java.sql.*;
import java.util.List;

public class InterfaceClient extends JFrame {

    private JTable table;
    private JTextField chercher;
    private JTextField codeC;
    private JTextField nomC;
    private JTextField prenomC;
    private JTextField adresseC;
    private JTextField emailC;
    private JTextField telephoneC;
    private DefaultTableModel tableModel;
    private ClientDAOImp clientDAO;

    public InterfaceClient() {
        setTitle("Interface Client");
        setBounds(100, 100, 920, 530);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        clientDAO = new ClientDAOImp();

        JPanel panel = new JPanel();
        panel.setBackground(new Color(192, 192, 192));
        panel.setBounds(10, 11, 290, 470);
        getContentPane().add(panel);
        panel.setLayout(null);

        JLabel lblSearch = new JLabel("Chercher Client ID");
        lblSearch.setFont(new Font("Tahoma", Font.BOLD, 17));
        lblSearch.setForeground(new Color(64, 0, 0));
        lblSearch.setBounds(10, 11, 186, 30);
        panel.add(lblSearch);

        chercher = new JTextField();
        chercher.setBounds(10, 45, 260, 25);
        panel.add(chercher);

        JLabel lblCode = new JLabel("Code Client");
        lblCode.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblCode.setBounds(10, 138, 95, 14);
        panel.add(lblCode);

        codeC = new JTextField();
        codeC.setBounds(134, 136, 96, 20);
        panel.add(codeC);
        codeC.setColumns(10);

        JLabel lblNom = new JLabel("Nom");
        lblNom.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblNom.setBounds(10, 188, 95, 14);
        panel.add(lblNom);

        nomC = new JTextField();
        nomC.setBounds(134, 186, 96, 20);
        panel.add(nomC);

        JLabel lblPrenom = new JLabel("Prenom");
        lblPrenom.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblPrenom.setBounds(10, 236, 95, 14);
        panel.add(lblPrenom);

        prenomC = new JTextField();
        prenomC.setBounds(134, 234, 96, 20);
        panel.add(prenomC);

        JLabel lblAdresse = new JLabel("Adresse");
        lblAdresse.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblAdresse.setBounds(10, 281, 95, 14);
        panel.add(lblAdresse);

        adresseC = new JTextField();
        adresseC.setBounds(134, 279, 96, 20);
        panel.add(adresseC);

        JLabel lblEmail = new JLabel("Email");
        lblEmail.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblEmail.setBounds(10, 329, 95, 14);
        panel.add(lblEmail);

        emailC = new JTextField();
        emailC.setBounds(134, 323, 96, 20);
        panel.add(emailC);

        JLabel lblTelephone = new JLabel("Téléphone");
        lblTelephone.setFont(new Font("Tahoma", Font.BOLD, 13));
        lblTelephone.setBounds(10, 381, 95, 14);
        panel.add(lblTelephone);

        telephoneC = new JTextField();
        telephoneC.setBounds(134, 379, 96, 20);
        panel.add(telephoneC);

        chercher.addKeyListener(new KeyAdapter() {
            void clearForm() {
                clearFormFields();
            }

            public void keyReleased(KeyEvent e) {
                String input = chercher.getText().trim();
                if (!input.matches("\\d+")) {
                    clearForm();
                    return;
                }

                int code = Integer.parseInt(input);
                Client client = clientDAO.getById(code);

                if (client != null) {
                    codeC.setText(String.valueOf(client.getCodeClient()));
                    nomC.setText(client.getNom());
                    prenomC.setText(client.getPrenom());
                    adresseC.setText(client.getAdresse());
                    emailC.setText(client.getEmail());
                    telephoneC.setText(client.getTelephone());
                } else {
                    clearForm();
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(310, 11, 584, 390);
        getContentPane().add(scrollPane);

        table = new JTable();
        table.setModel(new DefaultTableModel(
                new Object[][] {},
                new String[] { "Code", "Nom", "Prénom", "Adresse", "Email", "Téléphone" }
        ));
        scrollPane.setViewportView(table);

        tableModel = (DefaultTableModel) table.getModel();
        refreshTable();

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    codeC.setText(table.getValueAt(row, 0).toString());
                    nomC.setText(table.getValueAt(row, 1).toString());
                    prenomC.setText(table.getValueAt(row, 2).toString());
                    adresseC.setText(table.getValueAt(row, 3).toString());
                    emailC.setText(table.getValueAt(row, 4).toString());
                    telephoneC.setText(table.getValueAt(row, 5).toString());
                }
            }
        });

        JPanel panelBtns = new JPanel();
        panelBtns.setBackground(new Color(192, 192, 192));
        panelBtns.setBounds(310, 410, 584, 71);
        getContentPane().add(panelBtns);
        panelBtns.setLayout(null);

        JButton btnAdd = new JButton("Ajouter");
        btnAdd.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnAdd.setBounds(10, 20, 120, 30);
        panelBtns.add(btnAdd);

        btnAdd.addActionListener(e -> {
            if (codeC.getText().isEmpty() || nomC.getText().isEmpty() || prenomC.getText().isEmpty()
                    || adresseC.getText().isEmpty() || emailC.getText().isEmpty() || telephoneC.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs.", "Champs requis", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int code = Integer.parseInt(codeC.getText());

                if (clientExists(code)) {
                    JOptionPane.showMessageDialog(this, "Un client avec ce code existe déjà.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Client client = new Client(code, nomC.getText(), prenomC.getText(), adresseC.getText(), emailC.getText(), telephoneC.getText());
                clientDAO.add(client);
                refreshTable();
                clearFormFields();
                JOptionPane.showMessageDialog(this, "Client ajouté avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Veuillez saisir un code valide.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnUpdate = new JButton("Modifier");
        btnUpdate.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnUpdate.setBounds(150, 20, 120, 30);
        panelBtns.add(btnUpdate);

        btnUpdate.addActionListener(e -> {
            try {
                if (codeC.getText().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Veuillez d'abord sélectionner un client.", "Erreur", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int code = Integer.parseInt(codeC.getText());
                Client client = new Client(code, nomC.getText(), prenomC.getText(), adresseC.getText(), emailC.getText(), telephoneC.getText());
                clientDAO.update(client);
                refreshTable();
                clearFormFields();
                JOptionPane.showMessageDialog(this, "Client mis à jour.", "Succès", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Code client invalide.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
            }
        });

        JButton btnDelete = new JButton("Supprimer");
        btnDelete.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnDelete.setBounds(290, 20, 120, 30);
        panelBtns.add(btnDelete);

        btnDelete.addActionListener(e -> {
            String codeText = codeC.getText().trim();

            if (codeText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez sélectionner un client à supprimer.", "Avertissement", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                int code = Integer.parseInt(codeText);

                if (!clientExists(code)) {
                    JOptionPane.showMessageDialog(this, "Ce client n'existe pas dans la base.", "Erreur", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(this,
                        "Voulez-vous vraiment supprimer ce client ?", "Confirmation", JOptionPane.YES_NO_OPTION);

                if (confirm == JOptionPane.YES_OPTION) {
                    clientDAO.delete(new Client(code, "", "", "", "", ""));
                    refreshTable();
                    clearFormFields();
                    JOptionPane.showMessageDialog(this, "Client supprimé avec succès.", "Succès", JOptionPane.INFORMATION_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Code client invalide.", "Erreur de format", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Erreur lors de la suppression : " + ex.getMessage(), "Erreur", JOptionPane.ERROR_MESSAGE);
                ex.printStackTrace();
            }
        });

        JButton btnHome = new JButton("Déconnecter");
        btnHome.setFont(new Font("Tahoma", Font.BOLD, 15));
        btnHome.setBounds(430, 20, 144, 30);
        panelBtns.add(btnHome);

        btnHome.addActionListener(e -> {
            try {
                new InterfaceResponsableVente().setVisible(true);
            } catch (SQLException e1) {
                e1.printStackTrace();
            }
            dispose();
        });

        setVisible(true); // Afficher la fenêtre
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        List<Client> clients = clientDAO.getAll();
        for (Client client : clients) {
            Object[] rowData = {
                    client.getCodeClient(),
                    client.getNom(),
                    client.getPrenom(),
                    client.getAdresse(),
                    client.getEmail(),
                    client.getTelephone()
            };
            tableModel.addRow(rowData);
        }
    }

    private boolean clientExists(int codeClient) {
        String query = "SELECT 1 FROM Client WHERE codeClient = ?";
        try (Connection conn = SingletonConnection.getInstance();
             PreparedStatement statement = conn.prepareStatement(query)) {
            statement.setInt(1, codeClient);
            try (ResultSet rs = statement.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private void clearFormFields() {
        codeC.setText("");
        nomC.setText("");
        prenomC.setText("");
        adresseC.setText("");
        emailC.setText("");
        telephoneC.setText("");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(InterfaceClient::new);
    }
}
