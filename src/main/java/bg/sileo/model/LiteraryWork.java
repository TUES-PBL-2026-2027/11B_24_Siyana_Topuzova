package bg.sileo.model;

import java.time.LocalDateTime;

public class LiteraryWork {

    private int workId;
    private int userId;
    private String title;
    private String content;
    private String genre;
    private String visibility;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public LiteraryWork(int workId, int userId, String title,
                        String content, String genre, String visibility,
                        LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.workId = workId;
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.genre = genre;
        this.visibility = visibility;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public LiteraryWork(int userId, String title, String content,
                        String genre, String visibility) {
        this.userId = userId;
        this.title = title;
        this.content = content;
        this.genre = genre;
        this.visibility = visibility;
    }

    public int getWorkId() {
        return workId;
    }

    public int getUserId() {
        return userId;
    }

    public String getTitle() {
        return title;
    }

    public String getContent() {
        return content;
    }

    public String getGenre() {
        return genre;
    }

    public String getVisibility() {
        return visibility;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
}