package vue;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class InterfaceResponsableAchat extends JFrame {

    private JButton jButton1;
    private JButton jButton2;
    private JButton jButton3;
    private JButton jButton4;
    private JButton jButton5;
    private JLabel jLabel2;
    private JPanel jPanel1;

    public InterfaceResponsableAchat() {
        setTitle("Interface Responsable Achat");
        getContentPane().setBackground(new Color(255, 255, 255));
        initComponents();
        setLocationRelativeTo(null);
    }

    private void initComponents() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1110, 567);
        getContentPane().setLayout(null); // null layout

        // Panel central
        jPanel1 = new JPanel();
        jPanel1.setLayout(null);
        jPanel1.setBackground(new Color(192, 192, 192));
        jPanel1.setBounds(370, 60, 420, 420);
        getContentPane().add(jPanel1);

        // Boutons
        jButton1 = new JButton("Fournisseurs");
        jButton2 = new JButton("Bon dachats");
        jButton3 = new JButton("Articles");
        jButton4 = new JButton("Categorie Article");
        jButton5 = new JButton("Deconnexion");

        configButton(jButton1, 10, 10, 400, 60);
        configButton(jButton2, 10, 80, 400, 60);
        configButton(jButton4, 10, 150, 400, 60);
        configButton(jButton3, 10, 220, 400, 60);
        configButton(jButton5, 10, 290, 400, 60);

        jPanel1.add(jButton1);
        jPanel1.add(jButton2);
        jPanel1.add(jButton3);
        jPanel1.add(jButton4);
        jPanel1.add(jButton5);

        // Label de bienvenue
        jLabel2 = new JLabel("Bienvenue Responsable Achat", SwingConstants.CENTER);
        jLabel2.setFont(new Font("Times New Roman", Font.BOLD, 32));
        jLabel2.setForeground(new Color(0, 64, 64));
        jLabel2.setBounds(325, 9, 500, 40);
        getContentPane().add(jLabel2);

        // Actions
        jButton1.addActionListener(e -> {
            new InterfaceFournisseur().setVisible(true);
            dispose();
        });

        jButton2.addActionListener(e -> {
            try {
                new InterfaceBonAchat().setVisible(true);
            } catch (SQLException ex) {
                Logger.getLogger(InterfaceResponsableAchat.class.getName()).log(Level.SEVERE, null, ex);
            }
            dispose();
        });

        jButton3.addActionListener(e -> {
            new InterfaceArticle().setVisible(true);
            dispose();
        });

        jButton4.addActionListener(e -> {
            new InterfaceCategorieArticle().setVisible(true);
            dispose();
        });

        jButton5.addActionListener(e -> {
            new Authentification().setVisible(true);
            dispose(); // ferme cette fenêtre
        });

    }

    private void configButton(JButton button, int x, int y, int width, int height) {
        button.setBounds(x, y, width, height);
        button.setBackground(new Color(255, 255, 255, 200));
        button.setFont(new Font("Tahoma", Font.BOLD, 18));
        button.setForeground(Color.BLACK);
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception e) {
            Logger.getLogger(InterfaceResponsableAchat.class.getName()).log(Level.SEVERE, null, e);
        }

        EventQueue.invokeLater(() -> {
            new InterfaceResponsableAchat().setVisible(true);
        });
    }
}
