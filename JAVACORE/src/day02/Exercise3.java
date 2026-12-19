package day02;

import entity.Exam;
import entity.SampleData;

import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class Exercise3 {

    public static void main(String[] args) {
        SampleData data = SampleData.create();
        Exam exam1 = data.exams[0];

        System.out.println("=== EXERCISE 3: DATE FORMAT ===");
        question1(exam1);
        question2(exam1);
        question3(exam1);
        question4(exam1);
        question5(exam1);
    }

    // Question 1: In thông tin Exam thứ 1 với createDate format kiểu Vietnamese
    public static void question1(Exam exam1) {
        System.out.println("\n--- Question 1 ---");
        Locale vnLocale = Locale.forLanguageTag("vi-VN");
        DateTimeFormatter vnFormatter = DateTimeFormatter.ofLocalizedDate(FormatStyle.FULL).withLocale(vnLocale);
        System.out.println("Exam ID: " + exam1.id);
        System.out.println("Code: " + exam1.code);
        System.out.println("Title: " + exam1.title);
        System.out.println("Category: " + (exam1.category != null ? exam1.category.name : "null"));
        System.out.println("Duration: " + exam1.duration + " phút");
        System.out.println("Create Date (Vietnamese): " + exam1.createDate.format(vnFormatter));
    }

    // Question 2: Format Năm - tháng - ngày - giờ - phút - giây
    public static void question2(Exam exam1) {
        System.out.println("\n--- Question 2 ---");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd-HH-mm-ss");
        System.out.println("Exam đã tạo vào: " + exam1.createDate.format(formatter));
    }

    // Question 3: Chỉ in ra năm của createDate trong Question 2
    public static void question3(Exam exam1) {
        System.out.println("\n--- Question 3 ---");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy");
        System.out.println("Năm tạo Exam: " + exam1.createDate.format(formatter));
    }

    // Question 4: Chỉ in ra tháng và năm của createDate trong Question 2
    public static void question4(Exam exam1) {
        System.out.println("\n--- Question 4 ---");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-yyyy");
        System.out.println("Tháng và năm tạo Exam: " + exam1.createDate.format(formatter));
    }

    // Question 5: Chỉ in ra "MM-DD" của createDate trong Question 2
    public static void question5(Exam exam1) {
        System.out.println("\n--- Question 5 ---");
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd");
        System.out.println("MM-DD của Exam: " + exam1.createDate.format(formatter));
    }
}
