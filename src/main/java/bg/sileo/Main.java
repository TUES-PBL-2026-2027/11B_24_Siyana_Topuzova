package bg.sileo;

import bg.sileo.model.User;
import bg.sileo.service.UserService;

import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        UserService userService = new UserService();

        try {
            User user = userService.register(
                    "testuser",
                    "test@sileo.bg",
                    "TestPassword123"
            );

            System.out.println("Registration successful!");
            System.out.println("User ID: " + user.getUserId());
            System.out.println("Username: " + user.getUsername());

        } catch (SQLException | IllegalArgumentException e) {
            System.out.println("Registration failed: " + e.getMessage());
        }
    }
}