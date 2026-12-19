package day02;

import entity.Account;
import entity.SampleData;

public class Exercise6 {

    public static void main(String[] args) {
        SampleData data = SampleData.create();

        System.out.println("=== EXERCISE 6: METHOD ===");
        System.out.println("\n--- Question 1: Các số chẵn nguyên dương nhỏ hơn 10 ---");
        printPositiveEvenNumbersLessThan10();

        System.out.println("\n--- Question 2: Thông tin các account ---");
        printAccounts(data.accounts);

        System.out.println("\n--- Question 3: Các số nguyên dương nhỏ hơn 10 ---");
        printPositiveIntegersLessThan10();
    }

    // Question 1: Tạo method in ra các số chẵn nguyên dương nhỏ hơn 10
    public static void printPositiveEvenNumbersLessThan10() {
        for (int i = 2; i < 10; i += 2) {
            System.out.print(i + (i < 8 ? " " : "\n"));
        }
    }

    // Question 2: Tạo method in thông tin các account
    public static void printAccounts(Account[] accounts) {
        for (Account acc : accounts) {
            System.out.println(acc);
        }
    }

    // Question 3: Tạo method in ra các số nguyên dương nhỏ hơn 10
    public static void printPositiveIntegersLessThan10() {
        for (int i = 1; i < 10; i++) {
            System.out.print(i + (i < 9 ? " " : "\n"));
        }
    }
}
