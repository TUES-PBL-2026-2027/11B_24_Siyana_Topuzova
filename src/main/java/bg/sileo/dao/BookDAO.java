package bg.sileo.dao;

import bg.sileo.DatabaseConnection;
import bg.sileo.model.Book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDAO {

    public Book addBook(Book book) throws SQLException {

        String sql = "INSERT INTO book (title, isbn, publication_year) "
                   + "VALUES (?, ?, ?) RETURNING book_id";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, book.getTitle());
            statement.setString(2, book.getIsbn());
            statement.setInt(3, book.getPublicationYear());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Book(
                            result.getInt("book_id"),
                            book.getTitle(),
                            book.getIsbn(),
                            book.getPublicationYear()
                    );
                }
            }
        }

        return null;
    }

    public Book findById(int bookId) throws SQLException {

        String sql = "SELECT * FROM book WHERE book_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, bookId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Book(
                            result.getInt("book_id"),
                            result.getString("title"),
                            result.getString("isbn"),
                            result.getInt("publication_year")
                    );
                }
            }
        }

        return null;
    }

    public List<Book> findAll() throws SQLException {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM book ORDER BY title";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                books.add(new Book(
                        result.getInt("book_id"),
                        result.getString("title"),
                        result.getString("isbn"),
                        result.getInt("publication_year")
                ));
            }
        }

        return books;
    }
}