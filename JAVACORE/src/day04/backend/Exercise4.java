package day04.backend;

import day04.entity.BankAccount;
import day04.entity.Circle;
import day04.entity.MyDate;
import day04.entity.Student;

import java.util.Locale;

public class Exercise4 {

    public void question1() {
        System.out.println("\n--- Exercise 4 - Question 1: Student Encapsulation ---");
        Student s1 = new Student("Nguyễn Văn An", "Hà Nội");
        Student s2 = new Student("Trần Thị Bình", "Đà Nẵng");
        Student s3 = new Student("Lê Minh Quân", "TP.HCM");

        s1.printInfo();

        s1.setScore(5.5);
        s1.printInfo();

        s1.addScore(2.0);
        s1.printInfo();

        s2.setScore(8.5);
        s2.printInfo();

        s3.setScore(3.5);
        s3.printInfo();
    }

    public void question2() {
        System.out.println("\n--- Exercise 4 - Question 2: Circle, BankAccount, MyDate ---");
        Circle circle = new Circle(2.5, "blue");
        System.out.printf(Locale.US, "%s -> Area = %.2f%n", circle, circle.getArea());

        BankAccount acc1 = new BankAccount("ACC01", "Nguyễn Văn A", 1_000_000);
        BankAccount acc2 = new BankAccount("ACC02", "Trần Thị B", 500_000);
        acc1.credit(200_000);
        acc1.debit(100_000);
        acc1.transferTo(acc2, 300_000);
        System.out.println(acc1);
        System.out.println(acc2);

        MyDate date = new MyDate(29, 2, 2024);
        System.out.println("Date: " + date + " -> Năm nhuận? " + date.isLeapYear());
    }
}

