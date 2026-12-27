package bg.sileo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = System.getenv()
            .getOrDefault("SILEO_DB_URL", "jdbc:postgresql://localhost:5432/sileo2");

    private static final String USER = "sileo_app";

    private static final String PASSWORD = System.getenv("SILEO_DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        if (PASSWORD == null || PASSWORD.isEmpty()) {
            throw new SQLException("Database password is not configured.");
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}