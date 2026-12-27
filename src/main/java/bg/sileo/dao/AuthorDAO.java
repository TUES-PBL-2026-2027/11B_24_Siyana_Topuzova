package bg.sileo.dao;

import bg.sileo.DatabaseConnection;
import bg.sileo.model.Author;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AuthorDAO {

    public Author addAuthor(Author author) throws SQLException {

        String sql = "INSERT INTO author (name) VALUES (?) "
                   + "RETURNING author_id";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, author.getName());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Author(
                            result.getInt("author_id"),
                            author.getName()
                    );
                }
            }
        }

        return null;
    }

    public Author findById(int authorId) throws SQLException {

        String sql = "SELECT * FROM author WHERE author_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, authorId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Author(
                            result.getInt("author_id"),
                            result.getString("name")
                    );
                }
            }
        }

        return null;
    }

    public List<Author> findAll() throws SQLException {

        List<Author> authors = new ArrayList<>();

        String sql = "SELECT * FROM author ORDER BY name";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                authors.add(new Author(
                        result.getInt("author_id"),
                        result.getString("name")
                ));
            }
        }

        return authors;
    }
}