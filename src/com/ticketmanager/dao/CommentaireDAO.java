package com.ticketmanager.dao;

import com.ticketmanager.model.Commentaire;
import com.ticketmanager.utils.ConnexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CommentaireDAO {

    public List<Commentaire> getCommentairesParTicket(int ticketId) {
        List<Commentaire> commentaires = new ArrayList<>();
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "SELECT c.*, u.nom_complet as auteur FROM commentaires c " +
                         "LEFT JOIN utilisateurs u ON c.auteur_id = u.id " +
                         "WHERE c.ticket_id = ? ORDER BY c.date_creation ASC";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setInt(1, ticketId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Commentaire c = new Commentaire();
                c.setId(rs.getInt("id"));
                c.setContenu(rs.getString("contenu"));
                c.setDateCreation(rs.getString("date_creation"));
                c.setTicketId(rs.getInt("ticket_id"));
                c.setAuteur(rs.getString("auteur"));
                commentaires.add(c);
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return commentaires;
    }

    public void ajouterCommentaire(int ticketId, int auteurId, String contenu) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "INSERT INTO commentaires (contenu, date_creation, ticket_id, auteur_id) VALUES (?, NOW(), ?, ?)";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setString(1, contenu);
            stmt.setInt(2, ticketId);
            stmt.setInt(3, auteurId);
            stmt.executeUpdate();
            System.out.println("Commentaire ajoute !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}