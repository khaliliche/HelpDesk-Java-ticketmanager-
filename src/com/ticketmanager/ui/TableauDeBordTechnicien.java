package com.ticketmanager.ui;

import com.ticketmanager.dao.TicketDAO;
import com.ticketmanager.model.Ticket;
import com.ticketmanager.model.Utilisateur;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class TableauDeBordTechnicien extends JFrame {

    private Utilisateur utilisateurConnecte;
    private JTable tableTickets;
    private DefaultTableModel modeleTable;
    private JLabel labelAssignes, labelEnCours, labelResolus;
    private TicketDAO ticketDAO = new TicketDAO();

    public TableauDeBordTechnicien(Utilisateur utilisateur) {
        this.utilisateurConnecte = utilisateur;
        setTitle("HelpDesk — Tableau de bord Technicien");
        setSize(1100, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(creerSidebar(), BorderLayout.WEST);
        add(creerContenuPrincipal(), BorderLayout.CENTER);
        chargerTickets();
        setVisible(true);
    }

    private JPanel creerSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(new Color(19, 21, 42));
        sidebar.setPreferredSize(new Dimension(220, 650));
        sidebar.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));

        JLabel logo = new JLabel("HelpDesk");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 16));
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(logo);

        JLabel sousTitre = new JLabel("Gestion des tickets IT");
        sousTitre.setForeground(new Color(120, 120, 150));
        sousTitre.setFont(new Font("Arial", Font.PLAIN, 11));
        sousTitre.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(sousTitre);

        sidebar.add(Box.createVerticalStrut(30));
        sidebar.add(creerBoutonSidebar("Tableau de bord", true));
        sidebar.add(Box.createVerticalStrut(5));
        sidebar.add(creerBoutonSidebar("Mes tickets", false));
        sidebar.add(Box.createVerticalGlue());

        JLabel labelUser = new JLabel(utilisateurConnecte.getNomComplet());
        labelUser.setForeground(Color.WHITE);
        labelUser.setFont(new Font("Arial", Font.BOLD, 12));
        labelUser.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(labelUser);

        JLabel labelRole = new JLabel("Technicien");
        labelRole.setForeground(new Color(120, 120, 150));
        labelRole.setFont(new Font("Arial", Font.PLAIN, 11));
        labelRole.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(labelRole);

        sidebar.add(Box.createVerticalStrut(10));

        JButton boutonDeconnexion = new JButton("Se deconnecter");
        boutonDeconnexion.setBackground(new Color(60, 30, 30));
        boutonDeconnexion.setForeground(new Color(243, 139, 168));
        boutonDeconnexion.setFont(new Font("Arial", Font.PLAIN, 12));
        boutonDeconnexion.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        boutonDeconnexion.setFocusPainted(false);
        boutonDeconnexion.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boutonDeconnexion.setAlignmentX(Component.LEFT_ALIGNMENT);
        boutonDeconnexion.setMaximumSize(new Dimension(190, 35));
        boutonDeconnexion.addActionListener(e -> { dispose(); new FenetreConnexion(); });
        sidebar.add(boutonDeconnexion);

        return sidebar;
    }

    private JButton creerBoutonSidebar(String texte, boolean actif) {
        JButton bouton = new JButton(texte);
        bouton.setMaximumSize(new Dimension(190, 38));
        bouton.setAlignmentX(Component.LEFT_ALIGNMENT);
        bouton.setHorizontalAlignment(SwingConstants.LEFT);
        bouton.setFont(new Font("Arial", Font.PLAIN, 13));
        bouton.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        bouton.setFocusPainted(false);
        bouton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        bouton.setBackground(actif ? new Color(99, 102, 241) : new Color(19, 21, 42));
        bouton.setForeground(actif ? Color.WHITE : new Color(120, 120, 150));
        return bouton;
    }

    private JPanel creerContenuPrincipal() {
        JPanel contenu = new JPanel(new BorderLayout());
        contenu.setBackground(new Color(26, 29, 46));
        contenu.add(creerTopBar(), BorderLayout.NORTH);
        contenu.add(creerZonePrincipale(), BorderLayout.CENTER);
        return contenu;
    }

    private JPanel creerTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(26, 29, 46));
        topBar.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        JLabel titre = new JLabel("Mes tickets assignes");
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        topBar.add(titre, BorderLayout.WEST);

        JButton boutonMettreAJour = new JButton("Mettre a jour le statut");
        boutonMettreAJour.setBackground(new Color(99, 102, 241));
        boutonMettreAJour.setForeground(Color.WHITE);
        boutonMettreAJour.setFont(new Font("Arial", Font.BOLD, 12));
        boutonMettreAJour.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        boutonMettreAJour.setFocusPainted(false);
        boutonMettreAJour.addActionListener(e -> mettreAJourStatut());
        topBar.add(boutonMettreAJour, BorderLayout.EAST);

        return topBar;
    }

    private JPanel creerZonePrincipale() {
        JPanel zone = new JPanel(new BorderLayout());
        zone.setBackground(new Color(26, 29, 46));
        zone.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        zone.add(creerCarteStats(), BorderLayout.NORTH);
        zone.add(creerTableauTickets(), BorderLayout.CENTER);
        return zone;
    }

    private JPanel creerCarteStats() {
        JPanel panelStats = new JPanel(new GridLayout(1, 3, 12, 0));
        panelStats.setBackground(new Color(26, 29, 46));
        panelStats.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        labelAssignes = creerCarte(panelStats, "Mes tickets", "0", new Color(99, 102, 241));
        labelEnCours = creerCarte(panelStats, "En cours", "0", new Color(253, 224, 71));
        labelResolus = creerCarte(panelStats, "Resolus", "0", new Color(134, 239, 172));
        return panelStats;
    }

    private JLabel creerCarte(JPanel parent, String titre, String valeur, Color couleur) {
        JPanel carte = new JPanel();
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
        carte.setBackground(new Color(36, 39, 58));
        carte.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel labelTitre = new JLabel(titre);
        labelTitre.setForeground(new Color(120, 120, 150));
        labelTitre.setFont(new Font("Arial", Font.PLAIN, 12));
        carte.add(labelTitre);
        carte.add(Box.createVerticalStrut(8));
        JLabel labelValeur = new JLabel(valeur);
        labelValeur.setForeground(couleur);
        labelValeur.setFont(new Font("Arial", Font.BOLD, 26));
        carte.add(labelValeur);
        parent.add(carte);
        return labelValeur;
    }

    private JPanel creerTableauTickets() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(36, 39, 58));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titreTableau = new JLabel("Tickets qui me sont assignes");
        titreTableau.setForeground(Color.WHITE);
        titreTableau.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(titreTableau, BorderLayout.NORTH);

        String[] colonnes = {"ID", "Titre", "Categorie", "Priorite", "Statut", "Cree par"};
        modeleTable = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };

        tableTickets = new JTable(modeleTable);
        tableTickets.setBackground(new Color(36, 39, 58));
        tableTickets.setForeground(Color.WHITE);
        tableTickets.setFont(new Font("Arial", Font.PLAIN, 13));
        tableTickets.setRowHeight(32);
        tableTickets.setGridColor(new Color(50, 53, 75));
        tableTickets.getTableHeader().setBackground(new Color(26, 29, 46));
        tableTickets.getTableHeader().setForeground(new Color(120, 120, 150));
        tableTickets.setSelectionBackground(new Color(99, 102, 241));
        tableTickets.setSelectionForeground(Color.WHITE);

        tableTickets.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int ligne = tableTickets.getSelectedRow();
                    if (ligne != -1) {
                        int id = (int) modeleTable.getValueAt(ligne, 0);
                        Ticket t = ticketDAO.getTousLesTickets().stream()
                            .filter(tk -> tk.getId() == id)
                            .findFirst().orElse(null);
                        if (t != null) new FenetreDetailTicket(t, utilisateurConnecte);
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tableTickets);
        scrollPane.setBackground(new Color(36, 39, 58));
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        scrollPane.getViewport().setBackground(new Color(36, 39, 58));
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private void chargerTickets() {
        modeleTable.setRowCount(0);
        List<Ticket> tickets = ticketDAO.getTicketsParTechnicien(utilisateurConnecte.getId());
        int assignes = tickets.size(), enCours = 0, resolus = 0;
        for (Ticket t : tickets) {
            modeleTable.addRow(new Object[]{
                t.getId(), t.getTitre(), t.getCategorie(),
                t.getPriorite(), t.getStatut(), t.getCreePar()
            });
            if (t.getStatut().equals("EN_COURS")) enCours++;
            else if (t.getStatut().equals("RESOLU")) resolus++;
        }
        labelAssignes.setText(String.valueOf(assignes));
        labelEnCours.setText(String.valueOf(enCours));
        labelResolus.setText(String.valueOf(resolus));
    }

    private void mettreAJourStatut() {
        int ligne = tableTickets.getSelectedRow();
        if (ligne == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez selectionner un ticket !", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }
        int ticketId = (int) modeleTable.getValueAt(ligne, 0);
        String[] statuts = {"OUVERT", "EN_COURS", "RESOLU", "FERME"};
        String nouveauStatut = (String) JOptionPane.showInputDialog(this,
            "Choisir le nouveau statut :", "Mettre a jour le statut",
            JOptionPane.QUESTION_MESSAGE, null, statuts, statuts[0]);
        if (nouveauStatut != null) {
            ticketDAO.mettreAJourStatut(ticketId, nouveauStatut);
            JOptionPane.showMessageDialog(this, "Statut mis a jour !", "Succes", JOptionPane.INFORMATION_MESSAGE);
            chargerTickets();
        }
    }
}