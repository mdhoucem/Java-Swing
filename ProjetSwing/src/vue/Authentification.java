package vue;

import dao.SingletonConnection;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class Authentification extends JFrame {

    private JTextField user;
    private JTextField password;
    private JTextField metier;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                Authentification window = new Authentification();
                window.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public Authentification() {
        initialize();
    }

    private void initialize() {
        setTitle("Authentification");
        setBounds(100, 100, 438, 381);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setLayout(null);

        JLabel lblNewLabel = new JLabel("Login");
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 25));
        lblNewLabel.setBounds(78, 0, 91, 44);
        getContentPane().add(lblNewLabel);

        JPanel panel = new JPanel();
        panel.setBounds(26, 51, 377, 260);
        getContentPane().add(panel);
        panel.setLayout(null);

        JLabel lblUser = new JLabel("Nom Utilisateur");
        lblUser.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblUser.setBounds(10, 29, 147, 14);
        panel.add(lblUser);

        user = new JTextField();
        user.setBounds(167, 28, 178, 20);
        panel.add(user);
        user.setColumns(10);

        JLabel lblPassword = new JLabel("Mot de Passe");
        lblPassword.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblPassword.setBounds(10, 95, 147, 14);
        panel.add(lblPassword);

        password = new JTextField(); // Option : utiliser JPasswordField
        password.setBounds(167, 94, 178, 20);
        panel.add(password);
        password.setColumns(10);

        JLabel lblMetier = new JLabel("Metier");
        lblMetier.setFont(new Font("Tahoma", Font.BOLD, 16));
        lblMetier.setBounds(10, 159, 147, 14);
        panel.add(lblMetier);

        metier = new JTextField();
        metier.setBounds(167, 158, 178, 20);
        panel.add(metier);
        metier.setColumns(10);

        JButton valider = new JButton("Valider");
        valider.setBounds(142, 209, 89, 23);
        panel.add(valider);

        valider.addActionListener(e -> {
            try {
                Connection con = SingletonConnection.getInstance();
                String sql = "SELECT * FROM utilisateur WHERE username=? AND password=?";
                PreparedStatement pst = con.prepareStatement(sql);
                pst.setString(1, user.getText());
                pst.setString(2, password.getText());
               

                ResultSet rs = pst.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(this, "Nom d'utilisateur et mot de passe corrects.");

                    switch (metier.getText().toLowerCase()) {
                        case "responsable vente":
                            new InterfaceResponsableVente().setVisible(true);
                            break;
                        case "responsable achat":
                            new InterfaceResponsableAchat().setVisible(true);
                            break;
                        case "magasinier":
                            new InterfaceMagasinier().setVisible(true);
                            break;
                        default:
                            JOptionPane.showMessageDialog(this, "Métier non reconnu.");
                            return;
                    }

                    dispose(); // Fermer la fenêtre de login
                } else {
                    JOptionPane.showMessageDialog(this, "Nom d'utilisateur ou mot de passe incorrect.");
                    user.setText("");
                    password.setText("");
                }

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage());
            }
        });
    }
}
