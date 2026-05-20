package com.ticketmanager.ui;

import com.ticketmanager.dao.UtilisateurDAO;
import com.ticketmanager.model.Utilisateur;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FenetreUtilisateurs extends JFrame {

    private JTable tableUtilisateurs;
    private DefaultTableModel modeleTable;
    private UtilisateurDAO utilisateurDAO = new UtilisateurDAO();

    public FenetreUtilisateurs() {
        setTitle("HelpDesk — Gestion des utilisateurs");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(creerTopBar(), BorderLayout.NORTH);
        add(creerTableau(), BorderLayout.CENTER);
        add(creerBoutons(), BorderLayout.SOUTH);
        chargerUtilisateurs();
        setVisible(true);
    }

    private JPanel creerTopBar() {
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(26, 29, 46));
        topBar.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel titre = new JLabel("Gestion des utilisateurs");
        titre.setForeground(Color.WHITE);
        titre.setFont(new Font("Arial", Font.BOLD, 18));
        topBar.add(titre, BorderLayout.WEST);
        return topBar;
    }

    private JPanel creerTableau() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(new Color(36, 39, 58));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        String[] colonnes = {"ID", "Nom complet", "Email", "Role"};
        modeleTable = new DefaultTableModel(colonnes, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };

        tableUtilisateurs = new JTable(modeleTable);
        tableUtilisateurs.setBackground(new Color(36, 39, 58));
        tableUtilisateurs.setForeground(Color.WHITE);
        tableUtilisateurs.setFont(new Font("Arial", Font.PLAIN, 13));
        tableUtilisateurs.setRowHeight(32);
        tableUtilisateurs.setGridColor(new Color(50, 53, 75));
        tableUtilisateurs.getTableHeader().setBackground(new Color(26, 29, 46));
        tableUtilisateurs.getTableHeader().setForeground(new Color(120, 120, 150));
        tableUtilisateurs.setSelectionBackground(new Color(99, 102, 241));
        tableUtilisateurs.setSelectionForeground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(tableUtilisateurs);
        scrollPane.getViewport().setBackground(new Color(36, 39, 58));
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    private JPanel creerBoutons() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));
        panel.setBackground(new Color(26, 29, 46));

        JButton boutonAjouter = new JButton("+ Ajouter utilisateur");
        boutonAjouter.setBackground(new Color(99, 102, 241));
        boutonAjouter.setForeground(Color.WHITE);
        boutonAjouter.setFont(new Font("Arial", Font.BOLD, 12));
        boutonAjouter.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        boutonAjouter.setFocusPainted(false);
        boutonAjouter.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boutonAjouter.addActionListener(e -> ajouterUtilisateur());
        panel.add(boutonAjouter);

        JButton boutonSupprimer = new JButton("Supprimer");
        boutonSupprimer.setBackground(new Color(60, 30, 30));
        boutonSupprimer.setForeground(new Color(243, 139, 168));
        boutonSupprimer.setFont(new Font("Arial", Font.BOLD, 12));
        boutonSupprimer.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        boutonSupprimer.setFocusPainted(false);
        boutonSupprimer.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        boutonSupprimer.addActionListener(e -> supprimerUtilisateur());
        panel.add(boutonSupprimer);

        return panel;
    }

    private void chargerUtilisateurs() {
        modeleTable.setRowCount(0);
        List<Utilisateur> utilisateurs = utilisateurDAO.getTousLesUtilisateurs();
        for (Utilisateur u : utilisateurs) {
            modeleTable.addRow(new Object[]{u.getId(), u.getNomComplet(), u.getEmail(), u.getRole()});
        }
    }

    private void ajouterUtilisateur() {
        JTextField champNom = new JTextField();
        JTextField champEmail = new JTextField();
        JPasswordField champMotDePasse = new JPasswordField();
        JComboBox<String> comboRole = new JComboBox<>(new String[]{"EMPLOYE", "TECHNICIEN", "ADMIN"});

        JPanel formPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        formPanel.add(new JLabel("Nom complet :"));
        formPanel.add(champNom);
        formPanel.add(new JLabel("Email :"));
        formPanel.add(champEmail);
        formPanel.add(new JLabel("Mot de passe :"));
        formPanel.add(champMotDePasse);
        formPanel.add(new JLabel("Role :"));
        formPanel.add(comboRole);

        int result = JOptionPane.showConfirmDialog(this, formPanel,
            "Ajouter un utilisateur", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            String nom = champNom.getText().trim();
            String email = champEmail.getText().trim();
            String motDePasse = new String(champMotDePasse.getPassword()).trim();
            String role = (String) comboRole.getSelectedItem();

            if (nom.isEmpty() || email.isEmpty() || motDePasse.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Veuillez remplir tous les champs !", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                JOptionPane.showMessageDialog(this, "Format email invalide !", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (utilisateurDAO.emailExiste(email)) {
                JOptionPane.showMessageDialog(this, "Cet email existe déjà !", "Erreur", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Utilisateur u = new Utilisateur();
            u.setNomComplet(nom);
            u.setEmail(email);
            u.setMotDePasse(motDePasse);
            u.setRole(role);

            utilisateurDAO.ajouterUtilisateur(u);
            JOptionPane.showMessageDialog(this, "Utilisateur ajoute avec succes !", "Succes", JOptionPane.INFORMATION_MESSAGE);
            chargerUtilisateurs();
        }
    }

    private void supprimerUtilisateur() {
        int ligneSelectionnee = tableUtilisateurs.getSelectedRow();
        if (ligneSelectionnee == -1) {
            JOptionPane.showMessageDialog(this, "Veuillez selectionner un utilisateur !", "Erreur", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int id = (int) modeleTable.getValueAt(ligneSelectionnee, 0);
        String nom = (String) modeleTable.getValueAt(ligneSelectionnee, 1);

        int confirmation = JOptionPane.showConfirmDialog(this,
            "Voulez-vous vraiment supprimer " + nom + " ?",
            "Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (confirmation == JOptionPane.YES_OPTION) {
            utilisateurDAO.supprimerUtilisateur(id);
            JOptionPane.showMessageDialog(this, "Utilisateur supprime !", "Succes", JOptionPane.INFORMATION_MESSAGE);
            chargerUtilisateurs();
        }
    }
}