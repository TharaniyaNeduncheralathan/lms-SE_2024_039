package lms.dao;

import lms.model.Member;
import java.sql.*;
import java.util.*;

public class MemberDAO {

    public void add(Member member) throws SQLException {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     """
                             INSERT INTO members(id,name) VALUES(?,?)""")) {
            ps.setString(1, member.getId());
            ps.setString(2, member.getName());
            ps.executeUpdate();
        }
    }

    public List<Member> getAll() throws SQLException {
        List<Member> members = new ArrayList<>();

        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT * FROM members ORDER BY id");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                members.add(new Member(
                        rs.getString("id"),
                        rs.getString("name")
                ) {
                    @Override
                    public String getType() {
                        String s = "";
                        return s;
                    }
                });
            }
        }
        return members;
    }

    public boolean exists(String id) throws SQLException {
        try (Connection c = Database.connect();
             PreparedStatement ps = c.prepareStatement(
                     "SELECT 1 FROM members WHERE id=?")) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}