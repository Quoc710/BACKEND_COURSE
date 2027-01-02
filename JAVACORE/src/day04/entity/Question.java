package day04.entity;

import java.time.LocalDateTime;

public class Question {
    private int id;
    private String content;
    private CategoryQuestion category;
    private TypeQuestion type;
    private Account creator;
    private LocalDateTime createDate;
    private Exam[] exams;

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

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public CategoryQuestion getCategory() {
        return category;
    }

    public void setCategory(CategoryQuestion category) {
        this.category = category;
    }

    public TypeQuestion getType() {
        return type;
    }

    public void setType(TypeQuestion type) {
        this.type = type;
    }

    public Account getCreator() {
        return creator;
    }

    public void setCreator(Account creator) {
        this.creator = creator;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    public Exam[] getExams() {
        return exams;
    }

    public void setExams(Exam[] exams) {
        this.exams = exams;
    }

    @Override
    public String toString() {
        return "Question{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", category=" + (category != null ? category.getName() : "null") +
                ", type=" + (type != null ? type.getName() : "null") +
                ", creator=" + (creator != null ? creator.getUserName() : "null") +
                ", createDate=" + createDate +
                '}';
    }
}

