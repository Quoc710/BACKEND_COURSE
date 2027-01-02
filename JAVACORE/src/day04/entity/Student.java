package day04.entity;

import java.util.Locale;

public class Student {
    private static int autoId = 1;

    private int id;
    private String name;
    private String hometown;
    private double score;

    public Student(String name, String hometown) {
        this.id = autoId++;
        this.name = name;
        this.hometown = hometown;
        this.score = 0.0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getHometown() {
        return hometown;
    }

    public void setHometown(String hometown) {
        this.hometown = hometown;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score < 0 || score > 10) {
            System.out.println("Điểm phải nằm trong khoảng 0.0 -> 10.0!");
            return;
        }
        this.score = score;
    }

    public void addScore(double bonus) {
        double next = this.score + bonus;
        this.score = Math.max(0.0, Math.min(10.0, next));
    }

    public void printInfo() {
        String rank;
        if (score < 4.0) {
            rank = "Yếu";
        } else if (score < 6.0) {
            rank = "Trung bình";
        } else if (score < 8.0) {
            rank = "Khá";
        } else {
            rank = "Giỏi";
        }
        System.out.printf(Locale.US, "Student[id=%d, tên='%s', quê='%s', điểm=%.2f, học lực=%s]%n",
                id, name, hometown, score, rank);
    }
}

