package entity;

public class Answer {
    public int id;
    public String content;
    public Question question;
    public boolean isCorrect;

    public Answer() {
    }

    public Answer(int id, String content, Question question, boolean isCorrect) {
        this.id = id;
        this.content = content;
        this.question = question;
        this.isCorrect = isCorrect;
    }

    @Override
    public String toString() {
        return "Answer{" +
                "id=" + id +
                ", content='" + content + '\'' +
                ", questionId=" + (question != null ? question.id : "null") +
                ", isCorrect=" + isCorrect +
                '}';
    }
}
