package lms.dao;

import lms.exception.DataAccessException;
import lms.model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    public void insert(Member member) {

        String sql = """
                INSERT INTO members(id, name, type)
                VALUES (?, ?, ?)
                """;

        try (Connection connection = Database.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql)) {

            ps.setString(1, member.getId());
            ps.setString(2, member.getName());

            String type = member instanceof Student
                    ? "STUDENT"
                    : "STAFF";

            ps.setString(3, type);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Could not insert member " + member.getId(),
                    e
            );
        }
    }

    public List<Member> findAll() {

        List<Member> members = new ArrayList<>();

        String sql = "SELECT * FROM members";

        try (Connection connection = Database.getConnection();
             PreparedStatement ps =
                     connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                String id = rs.getString("id");
                String name = rs.getString("name");
                String type = rs.getString("type");

                Member member = switch (type) {

                    case "STUDENT" ->
                            new Student(id, name);

                    case "STAFF" ->
                            new Staff(id, name);

                    default ->
                            throw new IllegalArgumentException(
                                    "Unknown member type: " + type
                            );
                };

                members.add(member);
            }

        } catch (SQLException e) {
            throw new DataAccessException(
                    "Could not load members", e
            );
        }

        return members;
    }
}