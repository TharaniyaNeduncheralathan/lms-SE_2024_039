package lms.dao;

import java.sql.*;

public class Database {

    private static final String URL = "jdbc:sqlite:library.db";

    public static Connection connect() throws SQLException {

        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "SQLite JDBC driver not found. Check JAR dependency.",
                    e
            );
        }

        Connection connection = DriverManager.getConnection(URL);

        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
            statement.execute("PRAGMA busy_timeout = 5000");
        } catch (SQLException e) {
            connection.close();
            throw e;
        }

        return connection;
    }

    public static void init() throws SQLException {

        try (Connection connection = connect();
             Statement statement = connection.createStatement()) {

            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS items (
                    id TEXT PRIMARY KEY,
                    title TEXT NOT NULL,
                    type TEXT NOT NULL,
                    detail TEXT NOT NULL
                )
            """);

            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS members (
                    id TEXT PRIMARY KEY,
                    name TEXT NOT NULL
                )
            """);

            statement.executeUpdate("""
                CREATE TABLE IF NOT EXISTS loans (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    item_id TEXT NOT NULL,
                    member_id TEXT NOT NULL,
                    borrowed_at TEXT NOT NULL,
                    returned_at TEXT,
                    FOREIGN KEY(item_id) REFERENCES items(id),
                    FOREIGN KEY(member_id) REFERENCES members(id)
                )
            """);

            statement.executeUpdate("""
                CREATE UNIQUE INDEX IF NOT EXISTS one_open_loan_per_item
                ON loans(item_id)
                WHERE returned_at IS NULL
            """);
        }
    }
}