package sn.isi.biblio.dao;
import java.sql.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import sn.isi.biblio.config.DatabaseConnection;
import sn.isi.biblio.exception.DaoException;
import sn.isi.biblio.model.Category;

public class CategoryDaoImpl implements CategoryDao{
    @Override
    public Category save(Category category) {
        String sql = "INSERT INTO category (label) VALUES (?)";  // 1 colonne = 1 trou, pas d'id bon
        try (Connection cnx = DatabaseConnection.getConnection();  // ouvre la connexion
             PreparedStatement ps = cnx.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {  // prepareStatement + virgule
            ps.setString(1, category.getLabel());  // trou n°1 = le label
            ps.executeUpdate();  // crée la ligne
            try (ResultSet keys = ps.getGeneratedKeys()) {  // lit l'id créé
                if (keys.next()) {
                    category.setId(keys.getInt(1));  // met l'id dans l'objet
                }
            }
            return category;  // renvoie l'objet avec son id
        } catch (SQLException e) {
            throw new DaoException("Enregistrement impossible", e);  // erreur JDBC -> notre exception
        }
    }
    @Override
    public  Optional<Category> findById(Integer id){
        return null;
    }

    @Override
    public List<Category> findAll() {
        return List.of();
    }

    @Override
    public boolean update(Category item) {
        return false;
    }

    @Override
    public boolean deleteById(Integer integer) {
        return false;
    }


    @Override
    public int countBooks(int categoryId) {
        return 0;
    }

    @Override
    public Map<Category, Integer> findAllWithBookCount() {
        return Map.of();
    }
}
