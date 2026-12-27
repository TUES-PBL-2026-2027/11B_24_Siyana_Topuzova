package bg.sileo;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.sql.Connection;
import java.sql.SQLException;

public class HealthServer {

    public static void start() throws IOException {

        HttpServer server = HttpServer.create(
                new InetSocketAddress(8080), 0);

        server.createContext("/health", exchange -> {
            sendResponse(exchange, 200, "Sileo.2 is running!");
        });

        server.createContext("/db-health", exchange -> {

            try (Connection connection = DatabaseConnection.getConnection()) {

                if (connection.isValid(2)) {
                    sendResponse(exchange, 200, "Database connection successful!");
                } else {
                    sendResponse(exchange, 503, "Database connection failed!");
                }

            } catch (SQLException e) {
                sendResponse(exchange, 503, "Database connection failed!");
            }
        });

        server.setExecutor(null);
        server.start();

        System.out.println("HTTP server started on port 8080.");
    }

    private static void sendResponse(
            HttpExchange exchange, int statusCode, String response)
            throws IOException {

        byte[] responseBytes = response.getBytes("UTF-8");

        exchange.getResponseHeaders().set(
                "Content-Type", "text/plain; charset=UTF-8");

        exchange.sendResponseHeaders(statusCode, responseBytes.length);

        try (OutputStream output = exchange.getResponseBody()) {
            output.write(responseBytes);
        }
    }
}