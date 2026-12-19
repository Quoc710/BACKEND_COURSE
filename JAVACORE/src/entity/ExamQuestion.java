package entity;

public class ExamQuestion {
    public Exam exam;
    public Question question;

    public ExamQuestion() {
    }

    public ExamQuestion(Exam exam, Question question) {
        this.exam = exam;
        this.question = question;
    }

    @Override
    public String toString() {
        return "ExamQuestion{" +
                "exam=" + (exam != null ? exam.code : "null") +
                ", questionId=" + (question != null ? question.id : "null") +
                '}';
    }
}
