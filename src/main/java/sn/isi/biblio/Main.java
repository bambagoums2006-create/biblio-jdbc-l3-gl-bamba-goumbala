package sn.isi.biblio;
import sn.isi.biblio.*;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.model.Category;
import sn.isi.biblio.model.Author;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        Category c1=new Category("B-ice");
        System.out.println(c1);

        Author a1= new Author(1,"Goums","Bams","senegal");
        System.out.println(a1);


        try (Connection cnx = DatabaseConnection.getConnection()) {
            System.out.println("Connexion reussie : " + cnx.getMetaData().getURL());
        } catch (SQLException e) {
            System.out.println("Erreur de connexion:" + e.getMessage());
        }
    }




  }
