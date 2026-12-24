package lms.dao;

import lms.model.Loan;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;

public class LoanDAO {

    public boolean isBorrowed(String itemId) throws SQLException {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT 1 FROM loans WHERE item_id=? AND returned_at IS NULL")) {
            ps.setString(1, itemId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public void borrow(String itemId, String memberId) throws SQLException {
        String sql = """
            INSERT INTO loans(item_id,member_id,borrowed_at)
            VALUES(?,?,?)
        """;

        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, itemId);
            ps.setString(2, memberId);
            ps.setString(3, LocalDate.now().toString());
            ps.executeUpdate();
        }
    }

    public void giveBack(String itemId) throws SQLException {
        String sql = """
            UPDATE loans SET returned_at=?
            WHERE item_id=? AND returned_at IS NULL
        """;

        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, LocalDate.now().toString());
            ps.setString(2, itemId);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("This item is not currently borrowed.");
            }
        }
    }

    public int countOverdue(int days) throws SQLException {
        String sql = """
            SELECT COUNT(*) FROM loans
            WHERE returned_at IS NULL
            AND borrowed_at < ?
        """;

        String cutoff = LocalDate.now().minusDays(days).plusDays(1).toString();

        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cutoff);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    public List<Loan> getAll() throws SQLException {
        List<Loan> loans = new ArrayList<>();

        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM loans ORDER BY id DESC");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                loans.add(new Loan(
                        rs.getInt("id"),
                        rs.getString("item_id"),
                        rs.getString("member_id"),
                        rs.getString("borrowed_at"),
                        rs.getString("returned_at")
                ));
            }
        }
        return loans;
    }
}