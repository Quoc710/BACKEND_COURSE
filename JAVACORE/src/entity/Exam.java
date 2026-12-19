package entity;

import java.time.LocalDateTime;

public class Exam {
    public int id;
    public String code;
    public String title;
    public CategoryQuestion category;
    public int duration;
    public Account creator;
    public LocalDateTime createDate;
    public Question[] questions;

    public Exam() {
        this.questions = new Question[0];
    }

    public Exam(int id, String code, String title, CategoryQuestion category, int duration,Account creator, LocalDateTime createDate) {
        if (duration <= 0) {
            throw new IllegalArgumentException("Duration phải > 0 (check constraint từ SQL)");
        }
        this.id = id;
        this.code = code;
        this.title = title;
        this.category = category;
        this.duration = duration;
        this.creator = creator;
        this.createDate = createDate;
        this.questions = new Question[0];
    }

    @Override
    public String toString() {
        return "Exam{" +
                "id=" + id +
                ", code='" + code + '\'' +
                ", title='" + title + '\'' +
                ", category=" + (category != null ? category.name : "null") +
                ", duration=" + duration +
                ", creator=" + (creator != null ? creator.userName : "null") +
                ", createDate=" + createDate +
                '}';
    }
}
