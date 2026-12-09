package sqlgateway.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Error loading the database driver.", e);
        }

        // Dùng DB_URL trên máy; các thông số riêng giúp cấu hình Render.
        String dbURL = System.getenv("DB_URL");
        if (dbURL == null || dbURL.isEmpty()) {
            String host = env("DB_HOST", "localhost");
            String port = env("DB_PORT", "5432");
            String database = env("DB_NAME", "btch12");
            dbURL = "jdbc:postgresql://" + host + ":" + port + "/" + database;
        }

        String username = env("DB_USER", "postgres");
        String password = env("DB_PASSWORD", "");
        return DriverManager.getConnection(dbURL, username, password);
    }

    private static String env(String name, String defaultValue) {
        String value = System.getenv(name);
        return value != null ? value : defaultValue;
    }
}
