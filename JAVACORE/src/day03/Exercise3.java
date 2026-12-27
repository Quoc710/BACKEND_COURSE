package day03;

import java.util.Locale;

public class Exercise3 {

    public static void main(String[] args) {
        question1();
        question2();
        question3();
    }

    // Question 1: Integer = 5000 -> convert ra float và in với 2 số sau dấu thập phân
    public static void question1() {
        System.out.println("\n--- Question 1 ---");
        Integer salary = 5000;
        float salaryFloat = salary.floatValue();
        System.out.printf(Locale.US, "Lương (float): %.2f%n", salaryFloat);
    }

    // Question 2: Khai báo String = "1234567" -> convert sang int
    public static void question2() {
        System.out.println("\n--- Question 2 ---");
        String str = "1234567";
        int number = Integer.parseInt(str);
        System.out.println("Giá trị int sau khi convert: " + number);
    }

    // Question 3: Khởi tạo Integer có value là "1234567" -> convert thành int (unboxing)
    public static void question3() {
        System.out.println("\n--- Question 3 ---");
        Integer boxedNumber = 1234567;
        int unboxedNumber = boxedNumber;
        System.out.println("Giá trị int sau khi unboxing: " + unboxedNumber);
    }
}
