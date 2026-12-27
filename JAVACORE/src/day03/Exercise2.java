package day03;

import entity.Account;

import java.time.LocalDateTime;

public class Exercise2 {

    public static void main(String[] args) {
        question1();
    }

    // Question 1: Tạo mảng 5 Account mới bằng vòng for (không dùng dữ liệu cũ)
    public static void question1() {
        System.out.println("\n--- Question 1 ---");
        Account[] accounts = new Account[5];

        for (int i = 0; i < accounts.length; i++) {
            Account acc = new Account();
            acc.email = "Email " + (i + 1);
            acc.userName = "User name " + (i + 1);
            acc.fullName = "Full name " + (i + 1);
            acc.createDate = LocalDateTime.now();
            accounts[i] = acc;
        }

        // In ra để thấy cả các giá trị mặc định (id = 0, department = null, position = null)
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }
}
