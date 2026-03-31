package hei.school.td5springboot.repository;

import hei.school.td5springboot.config.DatabaseConnection;
import hei.school.td5springboot.model.Dish;
import hei.school.td5springboot.model.Ingredient;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DishRepository {

    public List<Dish> findAll() {
        List<Dish> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "SELECT * FROM dish";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                Dish d = new Dish();
                d.setId(rs.getLong("id"));
                d.setName(rs.getString("name"));
                d.setPrice(rs.getDouble("price"));
                list.add(d);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public List<Ingredient> findIngredientsByDish(
            Long dishId,
            String name,
            Double price) {

        List<Ingredient> list = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection()) {


            StringBuilder sql = new StringBuilder(
                    "SELECT i.* FROM ingredient i " +
                            "JOIN dish_ingredient di ON i.id = di.ingredient_id " +
                            "WHERE di.dish_id = ?"
            );

            if (name != null) {
                sql.append(" AND i.name ILIKE ?");
            }

            if (price != null) {
                sql.append(" AND i.price BETWEEN ? AND ?");
            }

            PreparedStatement ps = conn.prepareStatement(sql.toString());

            int index = 1;
            ps.setLong(index++, dishId);

            if (name != null) {
                ps.setString(index++, "%" + name + "%");
            }

            if (price != null) {
                ps.setDouble(index++, price - 50);
                ps.setDouble(index++, price + 50);
            }

            ResultSet rs = ps.executeQuery();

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

    public boolean existsDish(Long id) {

        try (Connection conn = DatabaseConnection.getConnection()) {

            String sql = "SELECT 1 FROM dish WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setLong(1, id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
}
