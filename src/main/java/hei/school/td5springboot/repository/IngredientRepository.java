package hei.school.td5springboot.repository;


import hei.school.td5springboot.config.DatabaseConnection;
import hei.school.td5springboot.model.Ingredient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class IngredientRepository {

    public List<Ingredient> findAll() {
        List<Ingredient> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "SELECT * FROM ingredient";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Ingredient i = new Ingredient();
                i.setId(rs.getLong("id"));
                i.setName(rs.getString("name"));
                i.setCategory(rs.getString("category"));
                i.setPrice(rs.getDouble("price"));
                list.add(i);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public Ingredient findById(Long id) {
        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "SELECT * FROM ingredient WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Ingredient i = new Ingredient();
                i.setId(rs.getLong("id"));
                i.setName(rs.getString("name"));
                i.setCategory(rs.getString("category"));
                i.setPrice(rs.getDouble("price"));
                return i;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
}
