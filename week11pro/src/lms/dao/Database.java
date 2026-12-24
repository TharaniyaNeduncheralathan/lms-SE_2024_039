package lms.dao;

import lms.exception.DataAccessException;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {

    private static final String DEFAULT_URL = "jdbc:sqlite:lms.db";

    public static Connection getConnection() {

        try {
            // Load SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");

            // Get database URL
            String url = System.getProperty(
                    "lms.db.url",
                    DEFAULT_URL
            );

            // Create database connection
            Connection connection =
                    DriverManager.getConnection(url);

            // Enable foreign key constraints
            try (Statement statement =
                         connection.createStatement()) {

                statement.execute("PRAGMA foreign_keys = ON");

            } catch (SQLException e) {
                connection.close();
                throw e;
            }

            return connection;

        } catch (ClassNotFoundException | SQLException e) {

            throw new DataAccessException(
                    "Could not connect to database", e
            );
        }
    }

    public static void init() {

        String itemsSQL = """
                CREATE TABLE IF NOT EXISTS items (
                    id TEXT PRIMARY KEY,
                    type TEXT NOT NULL,
                    title TEXT NOT NULL,
                    detail TEXT NOT NULL
                )
                """;

        String membersSQL = """
                CREATE TABLE IF NOT EXISTS members (
                    id TEXT PRIMARY KEY,
                    name TEXT NOT NULL,
                    type TEXT NOT NULL
                )
                """;

        String loansSQL = """
                CREATE TABLE IF NOT EXISTS loans (
                    item_id TEXT NOT NULL,
                    member_id TEXT NOT NULL,
                    borrowed_at TEXT NOT NULL
                        DEFAULT CURRENT_TIMESTAMP,
                    returned_at TEXT,
                    PRIMARY KEY (item_id, borrowed_at),
                    FOREIGN KEY (item_id)
                        REFERENCES items(id),
                    FOREIGN KEY (member_id)
                        REFERENCES members(id)
                )
                """;

        try (Connection connection = getConnection();
             Statement statement = connection.createStatement()) {

            statement.execute(itemsSQL);
            statement.execute(membersSQL);
            boolean b = statement.execute(loansSQL);

        } catch (SQLException e) {

            throw new DataAccessException(
                    "Could not initialize database", e
            );
        }
    }
}