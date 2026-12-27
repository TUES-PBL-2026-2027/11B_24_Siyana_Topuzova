package bg.sileo.dao;

import bg.sileo.DatabaseConnection;
import bg.sileo.model.LiteraryWork;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class LiteraryWorkDAO {

    public LiteraryWork addWork(LiteraryWork work)
            throws SQLException {

        String sql = "INSERT INTO literary_work "
                   + "(user_id, title, content, genre, visibility) "
                   + "VALUES (?, ?, ?, ?, ?) "
                   + "RETURNING work_id, created_at, updated_at";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, work.getUserId());
            statement.setString(2, work.getTitle());
            statement.setString(3, work.getContent());
            statement.setString(4, work.getGenre());
            statement.setString(5, work.getVisibility());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new LiteraryWork(
                            result.getInt("work_id"),
                            work.getUserId(),
                            work.getTitle(),
                            work.getContent(),
                            work.getGenre(),
                            work.getVisibility(),
                            result.getTimestamp("created_at").toLocalDateTime(),
                            result.getTimestamp("updated_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }

    public LiteraryWork findById(int workId) throws SQLException {

        String sql = "SELECT * FROM literary_work WHERE work_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, workId);

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new LiteraryWork(
                            result.getInt("work_id"),
                            result.getInt("user_id"),
                            result.getString("title"),
                            result.getString("content"),
                            result.getString("genre"),
                            result.getString("visibility"),
                            result.getTimestamp("created_at").toLocalDateTime(),
                            result.getTimestamp("updated_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }

    public List<LiteraryWork> findByUserId(int userId)
            throws SQLException {

        List<LiteraryWork> works = new ArrayList<>();

        String sql = "SELECT * FROM literary_work "
                   + "WHERE user_id = ? ORDER BY created_at DESC";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, userId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    works.add(new LiteraryWork(
                            result.getInt("work_id"),
                            result.getInt("user_id"),
                            result.getString("title"),
                            result.getString("content"),
                            result.getString("genre"),
                            result.getString("visibility"),
                            result.getTimestamp("created_at").toLocalDateTime(),
                            result.getTimestamp("updated_at").toLocalDateTime()
                    ));
                }
            }
        }

        return works;
    }

    public void updateWork(LiteraryWork work) throws SQLException {

        String sql = "UPDATE literary_work "
                   + "SET title = ?, content = ?, genre = ?, "
                   + "visibility = ?, updated_at = CURRENT_TIMESTAMP "
                   + "WHERE work_id = ? AND user_id = ?";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setString(1, work.getTitle());
            statement.setString(2, work.getContent());
            statement.setString(3, work.getGenre());
            statement.setString(4, work.getVisibility());
            statement.setInt(5, work.getWorkId());
            statement.setInt(6, work.getUserId());

            statement.executeUpdate();
        }
    }

    public List<LiteraryWork> findPublicWorks() throws SQLException {

        List<LiteraryWork> works = new ArrayList<>();

        String sql = "SELECT * FROM literary_work "
                   + "WHERE visibility = 'public' "
                   + "ORDER BY created_at DESC";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql);
             ResultSet result = statement.executeQuery()) {

            while (result.next()) {
                works.add(new LiteraryWork(
                        result.getInt("work_id"),
                        result.getInt("user_id"),
                        result.getString("title"),
                        result.getString("content"),
                        result.getString("genre"),
                        result.getString("visibility"),
                        result.getTimestamp("created_at").toLocalDateTime(),
                        result.getTimestamp("updated_at").toLocalDateTime()
                ));
            }
        }

        return works;
    }
}