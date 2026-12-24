package lms.dao;

import lms.model.Item;
import java.sql.*;
import java.util.*;

public class ItemDAO {

    public boolean exists(String id) throws SQLException {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT 1 FROM items WHERE id=?")) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void add(Item item) throws SQLException {
        String sql = "INSERT INTO items(id,title,type,detail) VALUES(?,?,?,?)";

        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, item.getId());
            ps.setString(2, item.getTitle());
            ps.setString(3, item.getType());
            ps.setString(4, item.getDetail());
            ps.executeUpdate();
        }
    }

    public List<Item> getAll() throws SQLException {
        List<Item> items = new ArrayList<>();

        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM items ORDER BY id");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                items.add(new Item(
                        rs.getString("id"),
                        rs.getString("title"),
                        rs.getString("type"),
                        rs.getString("detail")
                ));
            }
        }
        return items;
    }
}