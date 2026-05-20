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

public class TableauDeBordEmploye extends JFrame {

    private Utilisateur utilisateurConnecte;
    private JTable tableTickets;
    private DefaultTableModel modeleTable;
    private JLabel labelTotal, labelOuverts, labelEnCours, labelResolus;
    private TicketDAO ticketDAO = new TicketDAO();

    public TableauDeBordEmploye(Utilisateur utilisateur) {
        this.utilisateurConnecte = utilisateur;
        setTitle("HelpDesk — Tableau de bord Employé");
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
        sidebar.add(logo);

        JLabel sousTitre = new JLabel("Portail Employé");
        sousTitre.setForeground(new Color(120, 120, 150));
        sousTitre.setFont(new Font("Arial", Font.PLAIN, 11));
        sidebar.add(sousTitre);

        sidebar.add(Box.createVerticalStrut(30));
        sidebar.add(creerBoutonSidebar("Mes tickets", true));
        sidebar.add(Box.createVerticalGlue());

        JLabel labelUser = new JLabel(utilisateurConnecte.getNomComplet());
        labelUser.setForeground(Color.WHITE);
        labelUser.setFont(new Font("Arial", Font.BOLD, 12));
        sidebar.add(labelUser);

        JLabel labelRole = new JLabel("Employé");
        labelRole.setForeground(new Color(120, 120, 150));
        sidebar.add(labelRole);

        sidebar.add(Box.createVerticalStrut(10));

        JButton boutonDeconnexion = new JButton("Se déconnecter");
        boutonDeconnexion.setBackground(new Color(60, 30, 30));
        boutonDeconnexion.setForeground(new Color(243, 139, 168));
        boutonDeconnexion.setFocusPainted(false);
        boutonDeconnexion.addActionListener(e -> { dispose(); new FenetreConnexion(); });
        sidebar.add(boutonDeconnexion);

        return sidebar;
    }

    private JButton creerBoutonSidebar(String texte, boolean actif) {
        JButton bouton = new JButton(texte);
        bouton.setMaximumSize(new Dimension(190, 38));
        bouton.setHorizontalAlignment(SwingConstants.LEFT);
        bouton.setBackground(actif ? new Color(99, 102, 241) : new Color(19, 21, 42));
        bouton.setForeground(Color.WHITE);
        bouton.setFocusPainted(false);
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

        JLabel titre = new JLabel("Mes tickets");
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        topBar.add(titre, BorderLayout.WEST);

        JButton boutonNouveauTicket = new JButton("+ Nouveau ticket");
        boutonNouveauTicket.setBackground(new Color(99, 102, 241));
        boutonNouveauTicket.setForeground(Color.WHITE);
        boutonNouveauTicket.addActionListener(e -> new FenetreNouveauTicketEmploye(utilisateurConnecte, this));
        topBar.add(boutonNouveauTicket, BorderLayout.EAST);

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
        JPanel panelStats = new JPanel(new GridLayout(1, 4, 12, 0));
        panelStats.setBackground(new Color(26, 29, 46));
        panelStats.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        labelTotal = creerCarte(panelStats, "Total", "0", new Color(99, 102, 241));
        labelOuverts = creerCarte(panelStats, "Ouverts", "0", new Color(165, 180, 252));
        labelEnCours = creerCarte(panelStats, "En cours", "0", new Color(253, 224, 71));
        labelResolus = creerCarte(panelStats, "Résolus", "0", new Color(134, 239, 172));
        return panelStats;
    }

    private JLabel creerCarte(JPanel parent, String titre, String valeur, Color couleur) {
        JPanel carte = new JPanel();
        carte.setLayout(new BoxLayout(carte, BoxLayout.Y_AXIS));
        carte.setBackground(new Color(36, 39, 58));
        carte.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel labelTitre = new JLabel(titre);
        labelTitre.setForeground(new Color(120, 120, 150));
        carte.add(labelTitre);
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

        String[] colonnes = {"ID", "Titre", "Categorie", "Priorite", "Statut", "Assigné à"};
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
                        Ticket ticket = ticketDAO.getTicketsParEmploye(utilisateurConnecte.getId())
                            .stream().filter(t -> t.getId() == id).findFirst().orElse(null);
                        if (ticket != null) new FenetreDetailTicket(ticket, utilisateurConnecte);
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(tableTickets);
        scrollPane.getViewport().setBackground(new Color(36, 39, 58));
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    public void chargerTickets() {
        modeleTable.setRowCount(0);
        List<Ticket> tickets = ticketDAO.getTicketsParEmploye(utilisateurConnecte.getId());
        int total = tickets.size(), ouverts = 0, enCours = 0, resolus = 0;
        for (Ticket t : tickets) {
            modeleTable.addRow(new Object[]{
                t.getId(), t.getTitre(), t.getCategorie(), t.getPriorite(),
                t.getStatut(), t.getAssigneA() != null ? t.getAssigneA() : "Non assigné"
            });
            if (t.getStatut().equals("OUVERT")) ouverts++;
            else if (t.getStatut().equals("EN_COURS")) enCours++;
            else if (t.getStatut().equals("RESOLU")) resolus++;
        }
        labelTotal.setText(String.valueOf(total));
        labelOuverts.setText(String.valueOf(ouverts));
        labelEnCours.setText(String.valueOf(enCours));
        labelResolus.setText(String.valueOf(resolus));
    }
}