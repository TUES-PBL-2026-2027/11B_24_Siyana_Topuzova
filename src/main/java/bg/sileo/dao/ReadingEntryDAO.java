package bg.sileo.dao;

import bg.sileo.DatabaseConnection;
import bg.sileo.model.ReadingEntry;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class ReadingEntryDAO {

    public ReadingEntry addEntry(ReadingEntry entry)
            throws SQLException {

        String sql = "INSERT INTO reading_entry "
                   + "(user_id, book_id, status) "
                   + "VALUES (?, ?, ?) "
                   + "RETURNING entry_id";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, entry.getUserId());
            statement.setInt(2, entry.getBookId());
            statement.setString(3, entry.getStatus());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new ReadingEntry(
                            result.getInt("entry_id"),
                            entry.getUserId(),
                            entry.getBookId(),
                            entry.getStatus(),
                            null,
                            null,
                            null,
                            null
                    );
                }
            }
        }

        return null;
    }

    public List<ReadingEntry> findByUserId(int userId)
            throws SQLException {

        List<ReadingEntry> entries = new ArrayList<>();

        String sql = "SELECT * FROM reading_entry WHERE user_id = ? "
                   + "ORDER BY entry_id";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {

                    Date started = result.getDate("started_at");
                    Date finished = result.getDate("finished_at");

                    entries.add(new ReadingEntry(
                            result.getInt("entry_id"),
                            result.getInt("user_id"),
                            result.getInt("book_id"),
                            result.getString("status"),
                            (Integer) result.getObject("rating"),
                            result.getString("review"),
                            started != null ? started.toLocalDate() : null,
                            finished != null ? finished.toLocalDate() : null
                    ));
                }
            }
        }

        return entries;
    }

    public void updateEntry(ReadingEntry entry) throws SQLException {

        String sql = "UPDATE reading_entry "
                + "SET status = ?, rating = ?, review = ?, "
                + "started_at = ?, finished_at = ? "
                + "WHERE entry_id = ? AND user_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
            PreparedStatement statement =
                    connection.prepareStatement(sql)) {

            statement.setString(1, entry.getStatus());

            if (entry.getRating() != null) {
                statement.setInt(2, entry.getRating());
            } else {
                statement.setNull(2, java.sql.Types.INTEGER);
            }

            statement.setString(3, entry.getReview());

            if (entry.getStartedAt() != null) {
                statement.setDate(4, Date.valueOf(entry.getStartedAt()));
            } else {
                statement.setNull(4, java.sql.Types.DATE);
            }

            if (entry.getFinishedAt() != null) {
                statement.setDate(5, Date.valueOf(entry.getFinishedAt()));
            } else {
                statement.setNull(5, java.sql.Types.DATE);
            }

            statement.setInt(6, entry.getEntryId());
            statement.setInt(7, entry.getUserId());

            statement.executeUpdate();
        }
    }
}