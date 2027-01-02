package day04.frontend;

import day04.backend.Exercise5;

import java.util.Scanner;

public class Program5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Exercise5 ex5 = new Exercise5(scanner);

        while (true) {
            System.out.println("\n=== DAY 04 - EXERCISE 5: INHERITANCE ===");
            System.out.println("1. Question 1 & 2 - Quản lý cán bộ (QLCB)");
            System.out.println("2. Question 3     - Constructor Inheritance (HighSchoolStudent)");
            System.out.println("3. Question 4     - Quản lý thư viện (QuanLySach)");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");

            String line = scanner.nextLine().trim();
            switch (line) {
                case "1" -> ex5.question1And2();
                case "2" -> ex5.question3();
                case "3" -> ex5.question4();
                case "0" -> {
                    System.out.println("Đã thoát Program5.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}

