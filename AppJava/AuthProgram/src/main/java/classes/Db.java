package classes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Db {
    private final String url;

    public Db(String dbPath) {
        this.url = "jdbc:sqlite:" + dbPath;
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite JDBC driver not found: " + e.getMessage());
        }
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url);
    }

    public void ensureSchema() {
        try (Connection conn = getConnection();
             Statement st = conn.createStatement()) {
            st.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "login TEXT PRIMARY KEY, " +
                    "password TEXT NOT NULL" +
                    ")");

            st.executeUpdate("CREATE TABLE IF NOT EXISTS rooms (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "number TEXT NOT NULL, " +
                    "area REAL NOT NULL, " +
                    "guests INTEGER NOT NULL, " +
                    "photo BLOB" +
                    ")");
        } catch (SQLException e) {
            System.out.println("DB schema init error: " + e.getMessage());
        }
    }
}

