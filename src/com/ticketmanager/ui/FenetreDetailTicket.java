package com.ticketmanager.ui;

import com.ticketmanager.dao.CommentaireDAO;
import com.ticketmanager.model.Commentaire;
import com.ticketmanager.model.Ticket;
import com.ticketmanager.model.Utilisateur;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class FenetreDetailTicket extends JDialog {

    private Ticket ticket;
    private Utilisateur utilisateur;
    private JTextArea champCommentaire;
    private JPanel panelCommentaires;
    private CommentaireDAO commentaireDAO = new CommentaireDAO();

    public FenetreDetailTicket(Ticket ticket, Utilisateur utilisateur) {
        this.ticket = ticket;
        this.utilisateur = utilisateur;

        setTitle("Detail du ticket #" + ticket.getId());
        setSize(600, 600);
        setModal(true);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        getContentPane().setBackground(new Color(26, 29, 46));

        add(creerPanelInfo(), BorderLayout.NORTH);
        add(creerPanelCommentaires(), BorderLayout.CENTER);
        add(creerPanelNouveauCommentaire(), BorderLayout.SOUTH);

        chargerCommentaires();
        setVisible(true);
    }

    private JPanel creerPanelInfo() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(36, 39, 58));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel labelTitre = new JLabel(ticket.getTitre());
        labelTitre.setForeground(Color.WHITE);
        labelTitre.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(labelTitre);

        panel.add(Box.createVerticalStrut(10));

        JLabel labelDesc = new JLabel("<html><body style='width:500px'>" + ticket.getDescription() + "</body></html>");
        labelDesc.setForeground(new Color(180, 180, 200));
        labelDesc.setFont(new Font("Arial", Font.PLAIN, 13));
        panel.add(labelDesc);

        panel.add(Box.createVerticalStrut(10));

        JPanel panelBadges = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panelBadges.setBackground(new Color(36, 39, 58));
        panelBadges.add(creerBadge("Statut: " + ticket.getStatut(), new Color(99, 102, 241)));
        panelBadges.add(creerBadge("Priorite: " + ticket.getPriorite(), new Color(253, 224, 71)));
        panelBadges.add(creerBadge("Categorie: " + ticket.getCategorie(), new Color(134, 239, 172)));
        panel.add(panelBadges);

        return panel;
    }

    private JLabel creerBadge(String texte, Color couleur) {
        JLabel badge = new JLabel(texte);
        badge.setForeground(couleur);
        badge.setFont(new Font("Arial", Font.BOLD, 11));
        badge.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(couleur, 1),
            BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));
        return badge;
    }

    private JPanel creerPanelCommentaires() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(26, 29, 46));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel titre = new JLabel("Commentaires");
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titre, BorderLayout.NORTH);

        panelCommentaires = new JPanel();
        panelCommentaires.setLayout(new BoxLayout(panelCommentaires, BoxLayout.Y_AXIS));
        panelCommentaires.setBackground(new Color(26, 29, 46));

        JScrollPane scroll = new JScrollPane(panelCommentaires);
        scroll.setBackground(new Color(26, 29, 46));
        scroll.getViewport().setBackground(new Color(26, 29, 46));
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    private JPanel creerPanelNouveauCommentaire() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(36, 39, 58));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        champCommentaire = new JTextArea(3, 40);
        champCommentaire.setBackground(new Color(26, 29, 46));
        champCommentaire.setForeground(Color.WHITE);
        champCommentaire.setCaretColor(Color.WHITE);
        champCommentaire.setLineWrap(true);
        champCommentaire.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

        JScrollPane scrollCommentaire = new JScrollPane(champCommentaire);
        scrollCommentaire.setBorder(BorderFactory.createLineBorder(new Color(50, 53, 75)));
        panel.add(scrollCommentaire, BorderLayout.CENTER);

        JButton boutonEnvoyer = new JButton("Envoyer");
        boutonEnvoyer.setBackground(new Color(99, 102, 241));
        boutonEnvoyer.setForeground(Color.WHITE);
        boutonEnvoyer.setFont(new Font("Arial", Font.BOLD, 12));
        boutonEnvoyer.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        boutonEnvoyer.setFocusPainted(false);
        boutonEnvoyer.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boutonEnvoyer.addActionListener(e -> ajouterCommentaire());
        panel.add(boutonEnvoyer, BorderLayout.EAST);

        return panel;
    }

    private void chargerCommentaires() {
        panelCommentaires.removeAll();
        List<Commentaire> commentaires = commentaireDAO.getCommentairesParTicket(ticket.getId());

        if (commentaires.isEmpty()) {
            JLabel aucun = new JLabel("Aucun commentaire pour le moment.");
            aucun.setForeground(new Color(120, 120, 150));
            aucun.setFont(new Font("Arial", Font.ITALIC, 12));
            aucun.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
            panelCommentaires.add(aucun);
        } else {
            for (Commentaire c : commentaires) {
                panelCommentaires.add(creerCarteCommentaire(c));
                panelCommentaires.add(Box.createVerticalStrut(8));
            }
        }

        panelCommentaires.revalidate();
        panelCommentaires.repaint();
    }

    private JPanel creerCarteCommentaire(Commentaire c) {
        JPanel carte = new JPanel();
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
        carte.setBackground(new Color(36, 39, 58));
        carte.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        carte.setMaximumSize(new Dimension(Integer.MAX_VALUE, Integer.MAX_VALUE));

        JLabel auteur = new JLabel(c.getAuteur() + " — " + c.getDateCreation());
        auteur.setForeground(new Color(99, 102, 241));
        auteur.setFont(new Font("Arial", Font.BOLD, 12));
        carte.add(auteur);

        carte.add(Box.createVerticalStrut(5));

        JLabel contenu = new JLabel("<html><body style='width:480px'>" + c.getContenu() + "</body></html>");
        contenu.setForeground(new Color(180, 180, 200));
        contenu.setFont(new Font("Arial", Font.PLAIN, 13));
        carte.add(contenu);

        return carte;
    }

    private void ajouterCommentaire() {
        String contenu = champCommentaire.getText().trim();
        if (contenu.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Veuillez ecrire un commentaire !", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        commentaireDAO.ajouterCommentaire(ticket.getId(), utilisateur.getId(), contenu);
        champCommentaire.setText("");
        chargerCommentaires();
    }
}