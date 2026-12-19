package day02;

import entity.Account;
import entity.SampleData;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class Exercise2 {

    public static void main(String[] args) {
        SampleData data = SampleData.create();

        System.out.println("EXERCISE 2");
        question1();
        question2();
        question3();
        question4();
        question5();
        question6(data.accounts);
    }

    // Question 1: Khai báo 1 số nguyên = 5 và dùng printf để in ra
    public static void question1() {
        System.out.println("\n--- Question 1 ---");
        int a = 5;
        System.out.printf("Số nguyên là: ", a);
    }

    // Question 2: Khai báo 1 số nguyên = 100 000 000 và in ra dạng 100,000,000
    public static void question2() {
        System.out.println("\n--- Question 2 ---");
        int b = 100000000;
        System.out.printf(Locale.US, "%,d%n", b);
    }

    // Question 3: Khai báo 1 số thực = 5.567098 và in ra 4 chữ số thập phân
    public static void question3() {
        System.out.println("\n--- Question 3 ---");
        double c = 5.567098;
        System.out.printf(Locale.US, "%.4f%n", c);
    }

    // Question 4: Khai báo Họ và tên và in theo định dạng yêu cầu
    public static void question4() {
        System.out.println("\n--- Question 4 ---");
        String fullName = "Nguyễn Văn A";
        System.out.printf("Tên tôi là \"%s\" và tôi đang độc thân.%n", fullName);
    }

    // Question 5: Lấy thời gian hiện tại và in ra dạng 24/04/2020 11h:16p:20s
    public static void question5() {
        System.out.println("\n--- Question 5 ---");
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH'h':mm'p':ss's'");
        System.out.printf("%s%n", now.format(formatter));
    }

    // Question 6: In thông tin account theo định dạng bảng (giống Database)
    public static void question6(Account[] accounts) {
        System.out.println("\n--- Question 6 ---");
        String line = "+--------------------------+---------------------+----------------------+";
        System.out.println(line);
        System.out.printf("| %-24s | %-20s | %-20s |%n", "Email", "Full Name", "Department");
        System.out.println(line);
        for (Account acc : accounts) {
            String depName = (acc.department != null) ? acc.department.name : "Chưa có phòng ban";
            System.out.printf("| %-24s | %-20s | %-20s |%n", acc.email, acc.fullName, depName);
        }
        System.out.println(line);
    }
}
