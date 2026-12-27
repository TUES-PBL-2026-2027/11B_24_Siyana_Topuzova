package bg.sileo.model;

import java.time.LocalDate;

public class ReadingEntry {

    private int entryId;
    private int userId;
    private int bookId;
    private String status;
    private Integer rating;
    private String review;
    private LocalDate startedAt;
    private LocalDate finishedAt;

    public ReadingEntry(int entryId, int userId, int bookId,
                        String status, Integer rating, String review,
                        LocalDate startedAt, LocalDate finishedAt) {
        this.entryId = entryId;
        this.userId = userId;
        this.bookId = bookId;
        this.status = status;
        this.rating = rating;
        this.review = review;
        this.startedAt = startedAt;
        this.finishedAt = finishedAt;
    }

    public ReadingEntry(int userId, int bookId, String status) {
        this.userId = userId;
        this.bookId = bookId;
        this.status = status;
    }

    public int getEntryId() {
        return entryId;
    }

    public int getUserId() {
        return userId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getStatus() {
        return status;
    }

    public Integer getRating() {
        return rating;
    }

    public String getReview() {
        return review;
    }

    public LocalDate getStartedAt() {
        return startedAt;
    }

    public LocalDate getFinishedAt() {
        return finishedAt;
    }
}