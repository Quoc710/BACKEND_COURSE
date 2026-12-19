package day02;

import java.time.LocalDate;
import java.util.Random;

public class Exercise4 {
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        System.out.println("EXERCISE 4");
        question1();
        question2();
        question3();
        question4();
        question5();
        question6();
        question7();
    }

    // Question 1: In ngẫu nhiên ra 1 số nguyên
    public static void question1() {
        System.out.println("\n--- Question 1 ---");
        System.out.println("Số nguyên ngẫu nhiên: " + RANDOM.nextInt());
    }

    // Question 2: In ngẫu nhiên ra 1 số thực
    public static void question2() {
        System.out.println("\n--- Question 2 ---");
        System.out.println("Số thực ngẫu nhiên: " + RANDOM.nextDouble());
    }

    // Question 3: Khai báo array tên các bạn trong lớp, in ngẫu nhiên 1 bạn
    public static void question3() {
        System.out.println("\n--- Question 3 ---");
        String[] students = {"An", "Bình", "Chi", "Dũng", "Hà", "Khánh", "Minh", "Trang"};
        int idx = RANDOM.nextInt(students.length);
        System.out.println("Bạn được chọn ngẫu nhiên: " + students[idx]);
    }

    // Question 4: Lấy ngẫu nhiên 1 ngày từ 24-07-1995 tới 20-12-1995
    public static void question4() {
        System.out.println("\n--- Question 4 ---");
        long minDay = LocalDate.of(1995, 7, 24).toEpochDay();
        long maxDay = LocalDate.of(1995, 12, 20).toEpochDay();
        long randomDay = minDay + RANDOM.nextLong(maxDay - minDay + 1);
        System.out.println("Ngày ngẫu nhiên (24/07/1995 - 20/12/1995): " + LocalDate.ofEpochDay(randomDay));
    }

    // Question 5: Lấy ngẫu nhiên 1 ngày trong khoảng 1 năm trở lại đây
    public static void question5() {
        System.out.println("\n--- Question 5 ---");
        LocalDate today = LocalDate.now();
        long minDay = today.minusYears(1).toEpochDay();
        long maxDay = today.toEpochDay();
        long randomDay = minDay + RANDOM.nextLong(maxDay - minDay + 1);
        System.out.println("Ngày ngẫu nhiên trong 1 năm trở lại đây: " + LocalDate.ofEpochDay(randomDay));
    }

    // Question 6: Lấy ngẫu nhiên 1 ngày trong quá khứ
    public static void question6() {
        System.out.println("\n--- Question 6 ---");
        long minDay = LocalDate.of(1970, 1, 1).toEpochDay();
        long maxDay = LocalDate.now().minusDays(1).toEpochDay();
        long randomDay = minDay + RANDOM.nextLong(maxDay - minDay + 1);
        System.out.println("Ngày ngẫu nhiên trong quá khứ: " + LocalDate.ofEpochDay(randomDay));
    }

    // Question 7: Lấy ngẫu nhiên 1 số có 3 chữ số (100 -> 999)
    public static void question7() {
        System.out.println("\n--- Question 7 ---");
        int num = 100 + RANDOM.nextInt(900);
        System.out.println("Số có 3 chữ số ngẫu nhiên: " + num);
    }
}
