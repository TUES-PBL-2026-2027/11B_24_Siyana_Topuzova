package bg.sileo;

import java.sql.Connection;
import java.sql.SQLException;
import java.io.IOException;

public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Sileo.2!");
        System.out.println("Personal library and literary archive.");

        try (Connection connection = DatabaseConnection.getConnection()) {

            if (connection.isValid(2)) {
                System.out.println("Database connection successful!");
            }

        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
            return;
        }

        try {
            HealthServer.start();
        } catch (IOException e) {
            System.out.println("HTTP server failed to start: " + e.getMessage());
        }
    }
}