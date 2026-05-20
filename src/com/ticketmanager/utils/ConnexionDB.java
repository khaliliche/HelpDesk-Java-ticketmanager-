package com.ticketmanager.utils;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/ticket_db";
    private static final String UTILISATEUR = "root";
    private static final String MOT_DE_PASSE = "";

    private static Connection connexion = null;

    public static Connection getConnexion() {
        try {
            if (connexion == null || connexion.isClosed()) {
                connexion = DriverManager.getConnection(URL, UTILISATEUR, MOT_DE_PASSE);
                System.out.println("Connexion réussie !");
            }
        } catch (Exception e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }
        return connexion;
    }
}