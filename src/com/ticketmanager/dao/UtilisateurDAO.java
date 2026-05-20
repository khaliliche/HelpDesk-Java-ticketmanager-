package com.ticketmanager.dao;

import com.ticketmanager.model.Utilisateur;
import com.ticketmanager.utils.ConnexionDB;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UtilisateurDAO {

    public Utilisateur seConnecter(String email, String motDePasse) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "SELECT * FROM utilisateurs WHERE email = ? AND mot_de_passe = ?";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setString(1, email);
            stmt.setString(2, motDePasse);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Utilisateur u = new Utilisateur();
                u.setId(rs.getInt("id"));
                u.setNomComplet(rs.getString("nom_complet"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                return u;
            }
        } catch (Exception e) {
            System.out.println("Erreur connexion : " + e.getMessage());
        }
        return null;
    }

    public boolean emailExiste(String email) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "SELECT id FROM utilisateurs WHERE email = ?";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return false;
    }

    public List<Utilisateur> getTousLesTechniciens() {
        List<Utilisateur> techniciens = new ArrayList<>();
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "SELECT * FROM utilisateurs WHERE role = 'TECHNICIEN'";
            Statement stmt = connexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Utilisateur u = new Utilisateur();
                u.setId(rs.getInt("id"));
                u.setNomComplet(rs.getString("nom_complet"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                techniciens.add(u);
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return techniciens;
    }

    public List<Utilisateur> getTousLesUtilisateurs() {
        List<Utilisateur> utilisateurs = new ArrayList<>();
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "SELECT * FROM utilisateurs";
            Statement stmt = connexion.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Utilisateur u = new Utilisateur();
                u.setId(rs.getInt("id"));
                u.setNomComplet(rs.getString("nom_complet"));
                u.setEmail(rs.getString("email"));
                u.setRole(rs.getString("role"));
                utilisateurs.add(u);
            }
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return utilisateurs;
    }

    public void ajouterUtilisateur(Utilisateur u) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "INSERT INTO utilisateurs (nom_complet, email, mot_de_passe, role) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setString(1, u.getNomComplet());
            stmt.setString(2, u.getEmail());
            stmt.setString(3, u.getMotDePasse());
            stmt.setString(4, u.getRole());
            stmt.executeUpdate();
            System.out.println("Utilisateur ajoute !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }

    public void supprimerUtilisateur(int id) {
        try {
            Connection connexion = ConnexionDB.getConnexion();
            String sql = "DELETE FROM utilisateurs WHERE id = ?";
            PreparedStatement stmt = connexion.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
            System.out.println("Utilisateur supprime !");
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
    }
}