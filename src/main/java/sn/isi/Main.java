package sn.isi;

import sn.isi.biblio.config.DatabaseConnection;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try (Connection cnx = DatabaseConnection.getConnection()) {
            System.out.println("Connexion reussie : " + cnx.getMetaData().getURL());
        } catch (SQLException e) {
            System.out.println("Erreur de connexion:" + e.getMessage());
        }
    }


  }
