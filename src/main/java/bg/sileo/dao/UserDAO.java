package bg.sileo.dao;

import bg.sileo.DatabaseConnection;
import bg.sileo.model.User;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class UserDAO {

    public User createUser(User user) throws SQLException {

        String sql = "INSERT INTO users (username, email, password_hash) "
                   + "VALUES (?, ?, ?) RETURNING user_id, created_at";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, user.getUsername());
            statement.setString(2, user.getEmail());
            statement.setString(3, user.getPasswordHash());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new User(
                            result.getInt("user_id"),
                            user.getUsername(),
                            user.getEmail(),
                            user.getPasswordHash(),
                            result.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }

    public User findByUsername(String username) throws SQLException {

        String sql = "SELECT * FROM users WHERE username = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, username);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new User(
                            result.getInt("user_id"),
                            result.getString("username"),
                            result.getString("email"),
                            result.getString("password_hash"),
                            result.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }
}