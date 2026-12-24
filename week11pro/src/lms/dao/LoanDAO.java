package lms.dao;

import lms.exception.DataAccessException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class LoanDAO {

    public record OpenLoan(
            String itemId,
            String memberId
    ) {}

    public record LoanHistory(
            String borrowedAt,
            String itemTitle,
            String memberName,
            String returnedAt
    ) {}

    public void recordLoan(String itemId, String memberId) {

        String sql = """
                INSERT INTO loans
                (item_id, member_id, borrowed_at)
                VALUES (?, ?, CURRENT_TIMESTAMP)
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setString(1, itemId);
            ps.setString(2, memberId);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Could not record the loan of " + itemId,
                    e
            );
        }
    }

    public void recordReturn(String itemId) {

        String sql = """
                UPDATE loans
                SET returned_at = CURRENT_TIMESTAMP
                WHERE item_id = ?
                AND returned_at IS NULL
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setString(1, itemId);

            int updated = ps.executeUpdate();

            if (updated == 0) {
                throw new DataAccessException(
                        "No open loan found for " + itemId,
                        new SQLException("No matching open loan")
                );
            }

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Could not return item " + itemId,
                    e
            );
        }
    }

    public List<OpenLoan> findOpenLoans() {

        List<OpenLoan> loans = new ArrayList<>();

        String sql = """
                SELECT item_id, member_id
                FROM loans
                WHERE returned_at IS NULL
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                loans.add(new OpenLoan(
                        rs.getString("item_id"),
                        rs.getString("member_id")
                ));
            }

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Could not load open loans", e
            );
        }

        return loans;
    }

    public List<LoanHistory> history() {

        List<LoanHistory> history = new ArrayList<>();

        String sql = """
                SELECT
                    l.borrowed_at,
                    i.title,
                    m.name,
                    l.returned_at
                FROM loans l
                JOIN items i ON l.item_id = i.id
                JOIN members m ON l.member_id = m.id
                ORDER BY l.borrowed_at DESC
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String returnedAt =
                        rs.getString("returned_at");

                if (returnedAt == null) {
                    returnedAt = "(on loan)";
                }

                history.add(new LoanHistory(
                        rs.getString("borrowed_at"),
                        rs.getString("title"),
                        rs.getString("name"),
                        returnedAt
                ));
            }

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Could not load loan history", e
            );
        }

        return history;
    }
}