package entity;

import java.time.LocalDateTime;

public class Question {
    public int id;
    public String content;
    public CategoryQuestion category;
    public TypeQuestion type;
    public Account creator;
    public LocalDateTime createDate;
    public Exam[] exams;

    public Question() {
        this.exams = new Exam[0];
    }

    public Question(int id, String content, CategoryQuestion category, TypeQuestion type,
                    Account creator, LocalDateTime createDate) {
        this.id = id;
        this.content = content;
        this.category = category;
        this.type = type;
        this.creator = creator;
        this.createDate = createDate;
        this.exams = new Exam[0];
    }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", category=" + (category != null ? category.name : "null") +
                ", type=" + (type != null ? type.name : "null") +
                ", creator=" + (creator != null ? creator.userName : "null") +
                ", createDate=" + createDate +
                '}';
    }
}
