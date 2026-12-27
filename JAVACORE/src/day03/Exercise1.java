package day03;

import java.util.Random;
import java.util.Scanner;

public class Exercise1 {

    public static void main(String[] args) {
        question1();
        int random5Digits = question2();
        question3(random5Digits);
        question4();
    }

    // Question 1: Khai báo 2 lương float, ép kiểu sang int để làm tròn và in ra
    public static void question1() {
        System.out.println("\n--- Question 1 ---");
        float salary1 = 5240.5f;
        float salary2 = 10970.055f;

        int roundSalary1 = (int) salary1;
        int roundSalary2 = (int) salary2;

        System.out.println("Lương 1: " + roundSalary1);
        System.out.println("Lương 2: " + roundSalary2);
    }

    // Question 2: Lấy ngẫu nhiên 1 số có 5 chữ số (thêm số 0 ở đầu nếu dưới 5 chữ số)
    public static int question2() {
        System.out.println("\n--- Question 2 ---");
        Random random = new Random();
        int num = random.nextInt(100_000);
        String formatted = String.format("%05d", num); // số 0 có ý nghĩa là ký tự thiếu bên trái được điền bằng , số 5 thì là chiếu rộng tối thiểu
        System.out.println("Số ngẫu nhiên 5 chữ số: " + formatted);
        return num;
    }

    // Question 3: Lấy 2 số cuối của số ở Question 2 theo 2 cách
    public static void question3(int num) {
        System.out.println("\n--- Question 3 ---");
        String formatted = String.format("%05d", num);

        // Cách 1: Convert sang String rồi cắt 2 ký tự cuối
        String lastTwoByString = formatted.substring(formatted.length() - 2);
        System.out.println("Cách 1 (String): " + lastTwoByString);

        // Cách 2: Chia lấy dư cho 100
        int lastTwoByMod = num % 100;
        System.out.printf("Cách 2 (chia lấy dư 100): %02d%n", lastTwoByMod);
    }

    // Question 4: Method nhận vào 2 số nguyên a, b và trả về thương của chúng
    public static double divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Không thể chia cho 0!");
        }
        return (double) a / b;
    }

    public static void question4() {
        System.out.println("\n--- Question 4 ---");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập số nguyên a: ");
        int a = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Nhập số nguyên b: ");
        int b = Integer.parseInt(scanner.nextLine().trim());

        if (b == 0) {
            System.out.println("Không thể chia cho 0!");
        } else {
            System.out.println("Thương a / b = " + divide(a, b));
        }
    }
}
