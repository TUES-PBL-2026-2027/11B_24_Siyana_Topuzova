package bg.sileo.model;

import java.time.LocalDateTime;

public class Comment {

    private int commentId;
    private int userId;
    private int workId;
    private String content;
    private LocalDateTime createdAt;

    public Comment(int commentId, int userId, int workId,
                   String content, LocalDateTime createdAt) {
        this.commentId = commentId;
        this.userId = userId;
        this.workId = workId;
        this.content = content;
        this.createdAt = createdAt;
    }

    public Comment(int userId, int workId, String content) {
        this.userId = userId;
        this.workId = workId;
        this.content = content;
    }

    public int getCommentId() {
        return commentId;
    }

    public int getUserId() {
        return userId;
    }

    public int getWorkId() {
        return workId;
    }

    public String getContent() {
        return content;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}