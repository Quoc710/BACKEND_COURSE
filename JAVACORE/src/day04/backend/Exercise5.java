package day04.backend;

import day04.entity.school.HighSchoolStudent;

import java.util.Scanner;

public class Exercise5 {
    private final Scanner scanner;

    public Exercise5() {
        this.scanner = new Scanner(System.in);
    }

    public Exercise5(Scanner scanner) {
        this.scanner = scanner;
    }

    public void question1And2() {
        QLCB qlcb = new QLCB(scanner);
        qlcb.runMenu();
    }

    public void question3() {
        System.out.println("\n--- Exercise 5 - Question 3: Constructor Inheritance ---");
        HighSchoolStudent student = new HighSchoolStudent(
                1,
                "Nam",
                "Chuyên Văn",
                "Đại học công nghệ"
        );
        System.out.println(student);
    }

    public void question4() {
        QuanLySach quanLySach = new QuanLySach(scanner);
        quanLySach.runMenu();
    }
}

