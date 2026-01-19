package vue;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JButton;

import metier.*;
import dao.*;

public class InterfaceMagasinier extends javax.swing.JFrame {

    // Déclaration des composants
    private JPanel jPanel1;
    private JButton jButton1, jButton2, jButton3, jButton4;
    private JLabel jLabel1;
    private JLabel lblNewLabel;

    public InterfaceMagasinier() {
    	getContentPane().setBackground(new Color(255, 255, 255));
        initComponents();
        setLocationRelativeTo(null); // Centrer la fenêtre
    }

    // Méthode pour rafraîchir le tableau avec les articles
    public void refreshTable() {
        // Ajouter ici le code pour rafraîchir le tableau (si nécessaire)
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        // Initialisation des composants
        jPanel1 = new JPanel();
        jButton1 = new JButton();
        jButton2 = new JButton();
        jButton3 = new JButton();
        jButton4 = new JButton();

        // Configuration de la fenêtre principale
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Interface Magasinier");
        setSize(900, 600);
        getContentPane().setLayout(null); // null layout

        // Configuration du panneau semi-transparent
        jPanel1.setBackground(new Color(192, 192, 192));
        jPanel1.setBounds(205, 87, 483, 440);
        getContentPane().add(jPanel1);

        // Configuration du bouton "Produit entre au stock"
        jButton1.setBackground(new Color(255, 255, 255, 80));
        jButton1.setFont(new Font("Tahoma", Font.BOLD, 24)); // NOI18N
        jButton1.setForeground(Color.BLACK);
        jButton1.setText("Produit entre au stock");
        jButton1.setBounds(45, 68, 388, 57);
        jButton1.addActionListener(evt -> jButton1ActionPerformed(evt));
        jPanel1.setLayout(null);
        jPanel1.add(jButton1);

        // Configuration du bouton "Produit sorte de stock"
        jButton3.setBackground(new Color(255, 255, 255, 80));
        jButton3.setFont(new Font("Tahoma", Font.BOLD, 24)); // NOI18N
        jButton3.setForeground(Color.BLACK);
        jButton3.setText("Produit sorte de stock");
        jButton3.setBounds(45, 161, 388, 64);
        jButton3.addActionListener(evt -> jButton3ActionPerformed(evt));
        jPanel1.add(jButton3);

        // Configuration du bouton "Visualiser Le Stock"
        jButton2.setBackground(new Color(255, 255, 255, 80));
        jButton2.setFont(new Font("Tahoma", Font.BOLD, 24)); // NOI18N
        jButton2.setForeground(Color.BLACK);
        jButton2.setText("Visualiser Le Stock");
        jButton2.setBounds(45, 259, 388, 64);
        jButton2.addActionListener(evt -> jButton2ActionPerformed(evt));
        jPanel1.add(jButton2);

        // Configuration du bouton "Déconnection"
        jButton4.setBackground(new Color(128, 128, 128));
        jButton4.setFont(new Font("Tahoma", Font.BOLD, 24)); // NOI18N
        jButton4.setForeground(new Color(0, 0, 0));
        jButton4.setText("Déconnexion");
        jButton4.setBounds(45, 364, 388, 51);
        jButton4.addActionListener(evt -> jButton4ActionPerformed(evt));
        jPanel1.add(jButton4);
        
        lblNewLabel = new JLabel("Magasinier");
        lblNewLabel.setForeground(new Color(0, 64, 64));
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 36));
        lblNewLabel.setBounds(377, 16, 215, 60);
        getContentPane().add(lblNewLabel);
        jLabel1 = new JLabel();
        jLabel1.setBounds(275, 11, 601, 516);
        getContentPane().add(jLabel1);
        jLabel1.setBackground(new Color(192, 192, 192));
        
                // Configuration de l'image de fond
                jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\GIGABYTE\\Desktop\\Personnel\\Dirasa\\Java\\MiniProjet 2 Java\\Interface folder\\2.jpg"));

    }// </editor-fold>//GEN-END:initComponents

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {
        new Authentification().setVisible(true); // Ouvre la fenêtre de connexion
        setVisible(false); // Cache la fenêtre actuelle
    }

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {
        new InterfaceEntreeStock().setVisible(true); // Ouvre l'interface pour l'entrée des produits
        setVisible(false); // Cache la fenêtre actuelle
    }

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {
        new InterfaceVisualisationArticle2().setVisible(true); // Ouvre l'interface de visualisation du stock
        setVisible(false); // Cache la fenêtre actuelle
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
        new InterfaceSortieStock().setVisible(true); // Ouvre l'interface pour la sortie des produits
        setVisible(false); // Cache la fenêtre actuelle
    }

    // Méthode main pour lancer l'application
    public static void main(String args[]) {
        EventQueue.invokeLater(() -> {
            new InterfaceMagasinier().setVisible(true); // Ouvre l'interface magasinier
        });
    }
}
