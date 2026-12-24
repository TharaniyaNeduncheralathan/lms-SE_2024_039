package lms.dao;

import lms.exception.DataAccessException;
import lms.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ItemDAO {

    public void insert(LibraryItem item) {

        String sql = """
                INSERT INTO items(id, type, title, detail)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setString(1, item.getId());
            ps.setString(2, item.getClass().getSimpleName());
            ps.setString(3, item.getTitle());

            String detail;

            if (item instanceof Book book) {
                detail = book.getAuthor();

            } else if (item instanceof DVD dvd) {
                detail = String.valueOf(dvd.getMinutes());

            } else if (item instanceof Magazine magazine) {
                detail = magazine.getIssue();

            } else {
                throw new IllegalArgumentException(
                        "Unknown item type"
                );
            }

            ps.setString(4, detail);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Could not insert item " + item.getId(), e
            );
        }
    }

    public List<LibraryItem> findAll() {

        List<LibraryItem> items = new ArrayList<>();

        String sql = "SELECT * FROM items";

        try (Connection connection = Database.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String id = rs.getString("id");
                String type = rs.getString("type");
                String title = rs.getString("title");
                String detail = rs.getString("detail");

                LibraryItem item = switch (type) {

                    case "Book" ->
                            new Book(id, title, detail);

                    case "DVD" ->
                            new DVD(
                                    id,
                                    title,
                                    Integer.parseInt(detail)
                            );

                    case "Magazine" ->
                            new Magazine(id, title, detail);

                    default ->
                            throw new IllegalArgumentException(
                                    "Unknown item type: " + type
                            );
                };

                items.add(item);
            }

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Could not load items", e
            );
        }

        return items;
    }
}