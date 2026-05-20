package com.ticketmanager.ui;

import com.ticketmanager.dao.TicketDAO;
import com.ticketmanager.model.Ticket;
import com.ticketmanager.model.Utilisateur;
import javax.swing.*;
import java.awt.*;

public class FenetreNouveauTicketEmploye extends JDialog {

    private JTextField champTitre;
    private JTextArea champDescription;
    private JComboBox<String> comboPriorite;
    private JComboBox<String> comboCategorie;
    private TableauDeBordEmploye dashboard;
    private Utilisateur utilisateur;

    public FenetreNouveauTicketEmploye(Utilisateur utilisateur, TableauDeBordEmploye dashboard) {
        this.utilisateur = utilisateur;
        this.dashboard = dashboard;

        setTitle("Nouveau ticket");
        setSize(500, 450);
        setModal(true);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(26, 29, 46));

        JLabel labelTitre = new JLabel("Titre du ticket :");
        labelTitre.setForeground(Color.LIGHT_GRAY);
        labelTitre.setBounds(30, 20, 200, 25);
        panel.add(labelTitre);

        champTitre = new JTextField();
        champTitre.setBounds(30, 45, 430, 35);
        champTitre.setBackground(new Color(36, 39, 58));
        champTitre.setForeground(Color.WHITE);
        champTitre.setCaretColor(Color.WHITE);
        champTitre.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        panel.add(champTitre);

        JLabel labelDesc = new JLabel("Description :");
        labelDesc.setForeground(Color.LIGHT_GRAY);
        labelDesc.setBounds(30, 90, 200, 25);
        panel.add(labelDesc);

        champDescription = new JTextArea();
        champDescription.setBackground(new Color(36, 39, 58));
        champDescription.setForeground(Color.WHITE);
        champDescription.setCaretColor(Color.WHITE);
        champDescription.setLineWrap(true);
        JScrollPane scrollDesc = new JScrollPane(champDescription);
        scrollDesc.setBounds(30, 115, 430, 100);
        panel.add(scrollDesc);

        JLabel labelPriorite = new JLabel("Priorité :");
        labelPriorite.setForeground(Color.LIGHT_GRAY);
        labelPriorite.setBounds(30, 225, 200, 25);
        panel.add(labelPriorite);

        comboPriorite = new JComboBox<>(new String[]{"FAIBLE", "MOYEN", "ELEVE", "CRITIQUE"});
        comboPriorite.setBounds(30, 250, 200, 35);
        comboPriorite.setBackground(new Color(36, 39, 58));
        comboPriorite.setForeground(Color.WHITE);
        panel.add(comboPriorite);

        JLabel labelCategorie = new JLabel("Catégorie :");
        labelCategorie.setForeground(Color.LIGHT_GRAY);
        labelCategorie.setBounds(260, 225, 200, 25);
        panel.add(labelCategorie);

        comboCategorie = new JComboBox<>(new String[]{"Réseau", "Matériel", "Logiciel", "Accès", "Autre"});
        comboCategorie.setBounds(260, 250, 200, 35);
        comboCategorie.setBackground(new Color(36, 39, 58));
        comboCategorie.setForeground(Color.WHITE);
        panel.add(comboCategorie);

        JButton boutonAnnuler = new JButton("Annuler");
        boutonAnnuler.setBounds(30, 340, 200, 40);
        boutonAnnuler.setBackground(new Color(36, 39, 58));
        boutonAnnuler.setForeground(Color.LIGHT_GRAY);
        boutonAnnuler.setFocusPainted(false);
        boutonAnnuler.addActionListener(e -> dispose());
        panel.add(boutonAnnuler);

        JButton boutonSauvegarder = new JButton("Enregistrer");
        boutonSauvegarder.setBounds(260, 340, 200, 40);
        boutonSauvegarder.setBackground(new Color(99, 102, 241));
        boutonSauvegarder.setForeground(Color.WHITE);
        boutonSauvegarder.setFont(new Font("Arial", Font.BOLD, 13));
        boutonSauvegarder.setFocusPainted(false);
        boutonSauvegarder.addActionListener(e -> sauvegarderTicket());
        panel.add(boutonSauvegarder);

        add(panel);
        setVisible(true);
    }

    private void sauvegarderTicket() {
        String titre = champTitre.getText().trim();
        String description = champDescription.getText().trim();

        if (titre.isEmpty() || description.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs !", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Ticket ticket = new Ticket();
        ticket.setTitre(titre);
        ticket.setDescription(description);
        ticket.setPriorite((String) comboPriorite.getSelectedItem());
        ticket.setCategorie((String) comboCategorie.getSelectedItem());

        TicketDAO dao = new TicketDAO();
        dao.ajouterTicket(ticket, utilisateur.getId());

        JOptionPane.showMessageDialog(this, "Ticket créé avec succès !", "Succès", JOptionPane.INFORMATION_MESSAGE);
        dashboard.chargerTickets();
        dispose();
    }
}