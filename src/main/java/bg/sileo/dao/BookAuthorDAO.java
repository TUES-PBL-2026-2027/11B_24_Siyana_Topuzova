package bg.sileo.dao;

import bg.sileo.DatabaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class BookAuthorDAO {

    public void addAuthorToBook(int bookId, int authorId)
            throws SQLException {

        String sql = "INSERT INTO book_author (book_id, author_id) "
                   + "VALUES (?, ?)";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, bookId);
            statement.setInt(2, authorId);

            statement.executeUpdate();
        }
    }
}