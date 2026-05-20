package com.ticketmanager.ui;

import com.ticketmanager.dao.UtilisateurDAO;
import com.ticketmanager.model.Utilisateur;
import javax.swing.*;
import java.awt.*;

public class FenetreConnexion extends JFrame {

    private JTextField champEmail;
    private JPasswordField champMotDePasse;
    private JButton boutonConnexion;
    private JLabel labelErreur;

    public FenetreConnexion() {
        setTitle("HelpDesk — Connexion");
        setSize(420, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(30, 30, 46));

        JLabel labelTitre = new JLabel("Bienvenue sur HelpDesk");
        labelTitre.setForeground(Color.WHITE);
        labelTitre.setFont(new Font("Arial", Font.BOLD, 16));
        labelTitre.setBounds(100, 20, 250, 30);
        panel.add(labelTitre);

        JLabel labelEmail = new JLabel("Email :");
        labelEmail.setForeground(Color.LIGHT_GRAY);
        labelEmail.setBounds(50, 70, 100, 25);
        panel.add(labelEmail);

        champEmail = new JTextField();
        champEmail.setBounds(50, 95, 310, 35);
        champEmail.setBackground(new Color(49, 50, 68));
        champEmail.setForeground(Color.WHITE);
        champEmail.setCaretColor(Color.WHITE);
        champEmail.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        panel.add(champEmail);

        JLabel labelMdp = new JLabel("Mot de passe :");
        labelMdp.setForeground(Color.LIGHT_GRAY);
        labelMdp.setBounds(50, 140, 150, 25);
        panel.add(labelMdp);

        champMotDePasse = new JPasswordField();
        champMotDePasse.setBounds(50, 165, 310, 35);
        champMotDePasse.setBackground(new Color(49, 50, 68));
        champMotDePasse.setForeground(Color.WHITE);
        champMotDePasse.setCaretColor(Color.WHITE);
        champMotDePasse.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        panel.add(champMotDePasse);

        boutonConnexion = new JButton("Se connecter");
        boutonConnexion.setBounds(50, 215, 310, 38);
        boutonConnexion.setBackground(new Color(99, 102, 241));
        boutonConnexion.setForeground(Color.WHITE);
        boutonConnexion.setFont(new Font("Arial", Font.BOLD, 13));
        boutonConnexion.setBorder(BorderFactory.createEmptyBorder());
        boutonConnexion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boutonConnexion.setFocusPainted(false);
        panel.add(boutonConnexion);

        labelErreur = new JLabel("");
        labelErreur.setForeground(new Color(243, 139, 168));
        labelErreur.setBounds(50, 258, 310, 25);
        labelErreur.setHorizontalAlignment(SwingConstants.CENTER);
        panel.add(labelErreur);

        boutonConnexion.addActionListener(e -> seConnecter());

        add(panel);
        setVisible(true);
    }

    private void seConnecter() {
        String email = champEmail.getText().trim();
        String motDePasse = new String(champMotDePasse.getPassword()).trim();

        if (email.isEmpty() || motDePasse.isEmpty()) {
            labelErreur.setText("Veuillez remplir tous les champs !");
            return;
        }

        UtilisateurDAO dao = new UtilisateurDAO();
        Utilisateur utilisateur = dao.seConnecter(email, motDePasse);

        if (utilisateur == null) {
            labelErreur.setText("Email ou mot de passe incorrect !");
            return;
        }

        dispose();

        switch (utilisateur.getRole()) {
            case "ADMIN":
                new TableauDeBordAdmin(utilisateur);
                break;
            case "TECHNICIEN":
                new TableauDeBordTechnicien(utilisateur);
                break;
            case "EMPLOYE":
                new TableauDeBordEmploye(utilisateur);
                break;
        }
    }
}