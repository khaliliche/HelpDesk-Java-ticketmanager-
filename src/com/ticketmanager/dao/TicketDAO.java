package com.ticketmanager.dao;

import com.ticketmanager.model.Ticket;
import com.ticketmanager.utils.ConnexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    public List<Ticket> getTousLesTickets() {
        List<Ticket> tickets = new ArrayList<>();
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "SELECT t.id, t.titre, t.description, t.priorite, t.statut, " +
                         "t.categorie, t.date_creation, " +
                         "u1.nom_complet as cree_par, u2.nom_complet as assigne_a " +
                         "FROM tickets t " +
                         "LEFT JOIN utilisateurs u1 ON t.cree_par = u1.id " +
                         "LEFT JOIN utilisateurs u2 ON t.assigne_a = u2.id";
            Statement stmt = connexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Ticket t = new Ticket();
                t.setId(rs.getInt("id"));
                t.setTitre(rs.getString("titre"));
                t.setDescription(rs.getString("description"));
                t.setPriorite(rs.getString("priorite"));
                t.setStatut(rs.getString("statut"));
                t.setCategorie(rs.getString("categorie"));
                t.setDateCreation(rs.getString("date_creation"));
                t.setCreePar(rs.getString("cree_par"));
                t.setAssigneA(rs.getString("assigne_a"));
                tickets.add(t);
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return tickets;
    }

    public List<Ticket> getTicketsParTechnicien(int technicienId) {
        List<Ticket> tickets = new ArrayList<>();
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "SELECT t.id, t.titre, t.description, t.priorite, t.statut, " +
                         "t.categorie, t.date_creation, u1.nom_complet as cree_par " +
                         "FROM tickets t " +
                         "LEFT JOIN utilisateurs u1 ON t.cree_par = u1.id " +
                         "WHERE t.assigne_a = ?";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setInt(1, technicienId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Ticket t = new Ticket();
                t.setId(rs.getInt("id"));
                t.setTitre(rs.getString("titre"));
                t.setDescription(rs.getString("description"));
                t.setPriorite(rs.getString("priorite"));
                t.setStatut(rs.getString("statut"));
                t.setCategorie(rs.getString("categorie"));
                t.setDateCreation(rs.getString("date_creation"));
                t.setCreePar(rs.getString("cree_par"));
                tickets.add(t);
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return tickets;
    }

    public List<Ticket> getTicketsParEmploye(int employeId) {
        List<Ticket> tickets = new ArrayList<>();
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "SELECT t.id, t.titre, t.description, t.priorite, t.statut, " +
                         "t.categorie, t.date_creation, u2.nom_complet as assigne_a " +
                         "FROM tickets t " +
                         "LEFT JOIN utilisateurs u2 ON t.assigne_a = u2.id " +
                         "WHERE t.cree_par = ?";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setInt(1, employeId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                Ticket t = new Ticket();
                t.setId(rs.getInt("id"));
                t.setTitre(rs.getString("titre"));
                t.setDescription(rs.getString("description"));
                t.setPriorite(rs.getString("priorite"));
                t.setStatut(rs.getString("statut"));
                t.setCategorie(rs.getString("categorie"));
                t.setDateCreation(rs.getString("date_creation"));
                t.setAssigneA(rs.getString("assigne_a"));
                tickets.add(t);
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return tickets;
    }

    public void ajouterTicket(Ticket ticket, int utilisateurId) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "INSERT INTO tickets (titre, description, priorite, statut, categorie, date_creation, cree_par) " +
                         "VALUES (?, ?, ?, 'OUVERT', ?, NOW(), ?)";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setString(1, ticket.getTitre());
            stmt.setString(2, ticket.getDescription());
            stmt.setString(3, ticket.getPriorite());
            stmt.setString(4, ticket.getCategorie());
            stmt.setInt(5, utilisateurId);
            stmt.executeUpdate();
            System.out.println("Ticket ajoute !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public void mettreAJourStatut(int ticketId, String nouveauStatut) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "UPDATE tickets SET statut = ?, date_modification = NOW() WHERE id = ?";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setString(1, nouveauStatut);
            stmt.setInt(2, ticketId);
            stmt.executeUpdate();
            System.out.println("Statut mis a jour !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public void supprimerTicket(int ticketId) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "DELETE FROM tickets WHERE id = ?";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setInt(1, ticketId);
            stmt.executeUpdate();
            System.out.println("Ticket supprime !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public void assignerTicket(int ticketId, int technicienId) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "UPDATE tickets SET assigne_a = ?, statut = 'EN_COURS', date_modification = NOW() WHERE id = ?";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setInt(1, technicienId);
            stmt.setInt(2, ticketId);
            stmt.executeUpdate();
            System.out.println("Ticket assigne !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}