package vue;

import java.awt.Color;
import java.awt.Font;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.swing.*;

public class InterfaceResponsableVente extends JFrame {

    private JButton jButton1;
    private JButton jButton2;
    private JButton jButton3;
    private JButton jButton4;
    private JLabel jLabel1;
    private JLabel jLabel2;
    private JPanel jPanel2;

    public InterfaceResponsableVente() throws SQLException {
        initComponents();
        setSize(1200, 600);
        
        setLocationRelativeTo(null);
    }

    private void initComponents() throws SQLException {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1200, 600));
        getContentPane().setLayout(null);

        // Label de bienvenue
        jLabel2 = new JLabel("Bienvenue");
        jLabel2.setBounds(20, 10, 200, 40);
        getContentPane().add(jLabel2);

        // Panneau de boutons
        jPanel2 = new JPanel(null);
        jPanel2.setBounds(390, 110, 440, 350);
        jPanel2.setBackground(new Color(192, 192, 192)); // Transparent blanc

        jButton1 = new JButton("Client");
        jButton1.setFont(new Font("Tahoma", Font.BOLD, 24));
        jButton1.setBounds(20, 20, 400, 50);
        jButton1.addActionListener(e -> {
            InterfaceClient gestionClients = new InterfaceClient();
            gestionClients.setVisible(true);
            dispose();
        });

        jButton2 = new JButton("CommandeClient");
        jButton2.setFont(new Font("Tahoma", Font.BOLD, 24));
        jButton2.setBounds(20, 90, 400, 50);
        jButton2.addActionListener(e -> {
            InterfaceCommandeClient gestionCommandeClients = new InterfaceCommandeClient();
            gestionCommandeClients.setVisible(true);
            dispose();
        });

        jButton3 = new JButton("RechercheArticle");
        jButton3.setFont(new Font("Tahoma", Font.BOLD, 24));
        jButton3.setBounds(20, 160, 400, 50);
        jButton3.addActionListener(e -> {
            InterfaceVisualisationArticles visualisationarticles = new InterfaceVisualisationArticles();
            visualisationarticles.setVisible(true);
            dispose();
        });

        jButton4 = new JButton("Déconnexion");
        jButton4.setFont(new Font("Tahoma", Font.BOLD, 24));
        jButton4.setBounds(20, 230, 400, 50);
        jButton4.addActionListener(e -> {
            Authentification a = new Authentification();
			a.setVisible(true);
			dispose();
        });

        jPanel2.add(jButton1);
        jPanel2.add(jButton2);
        jPanel2.add(jButton3);
        jPanel2.add(jButton4);
        getContentPane().add(jPanel2);
        
        JLabel lblNewLabel = new JLabel("Responsable Vente");
        lblNewLabel.setForeground(new Color(0, 64, 64));
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 40));
        lblNewLabel.setBounds(418, 44, 440, 32);
        getContentPane().add(lblNewLabel);

       
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
				new InterfaceResponsableVente().setVisible(true);
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        });
    }
}
