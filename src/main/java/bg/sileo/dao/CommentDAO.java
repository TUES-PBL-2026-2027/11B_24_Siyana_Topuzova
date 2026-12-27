package bg.sileo.dao;

import bg.sileo.DatabaseConnection;
import bg.sileo.model.Comment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CommentDAO {

    public Comment addComment(Comment comment) throws SQLException {

        String sql = "INSERT INTO comment (user_id, work_id, content) "
                   + "SELECT ?, ?, ? "
                   + "WHERE EXISTS ("
                   + "SELECT 1 FROM literary_work "
                   + "WHERE work_id = ? AND visibility = 'public'"
                   + ") RETURNING comment_id, created_at";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, comment.getUserId());
            statement.setInt(2, comment.getWorkId());
            statement.setString(3, comment.getContent());
            statement.setInt(4, comment.getWorkId());

            try (ResultSet result = statement.executeQuery()) {

                if (result.next()) {
                    return new Comment(
                            result.getInt("comment_id"),
                            comment.getUserId(),
                            comment.getWorkId(),
                            comment.getContent(),
                            result.getTimestamp("created_at").toLocalDateTime()
                    );
                }
            }
        }

        return null;
    }

    public List<Comment> findByWorkId(int workId) throws SQLException {

        List<Comment> comments = new ArrayList<>();

        String sql = "SELECT * FROM comment "
                   + "WHERE work_id = ? ORDER BY created_at";

        try (Connection connection = DatabaseConnection.getConnection();
             PreparedStatement statement =
                     connection.prepareStatement(sql)) {

            statement.setInt(1, workId);

            try (ResultSet result = statement.executeQuery()) {

                while (result.next()) {
                    comments.add(new Comment(
                            result.getInt("comment_id"),
                            result.getInt("user_id"),
                            result.getInt("work_id"),
                            result.getString("content"),
                            result.getTimestamp("created_at").toLocalDateTime()
                    ));
                }
            }
        }

        return comments;
    }
}