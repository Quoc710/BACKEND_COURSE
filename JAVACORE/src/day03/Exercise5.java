package day03;

import entity.Department;
import entity.SampleData;

import java.util.Arrays;

public class Exercise5 {

    public static void main(String[] args) {
        SampleData data = SampleData.create();

        question1(data.departments);
        question2(data.departments);
        question3(data.departments);
        question4(data.departments);
        question5(data.departments);
        question6();
        question7();
    }

    // Question 1: In ra thông tin của phòng ban thứ 1 (sử dụng toString())
    public static void question1(Department[] departments) {
        System.out.println("\n--- Question 1 ---");
        System.out.println(departments[0].toString());
    }

    // Question 2: In ra thông tin của tất cả phòng ban (sử dụng toString())
    public static void question2(Department[] departments) {
        System.out.println("\n--- Question 2 ---");
        for (Department dep : departments) {
            System.out.println(dep.toString());
        }
    }

    // Question 3: In ra địa chỉ của phòng ban thứ 1
    public static void question3(Department[] departments) {
        System.out.println("\n--- Question 3 ---");
        System.out.println("hashCode (theo name): " + departments[0].hashCode());
        System.out.println("Địa chỉ object (identityHashCode): @"
                + Integer.toHexString(System.identityHashCode(departments[0])));
    }

    // Question 4: Kiểm tra phòng ban thứ 1 có tên là "Phòng A" không
    public static void question4(Department[] departments) {
        System.out.println("\n--- Question 4 ---");
        boolean isPhongA = "Phòng A".equals(departments[0].name);
        System.out.println("Phòng ban thứ 1 có tên là \"Phòng A\"? " + isPhongA);
    }

    // Question 5: So sánh 2 phòng ban thứ 1 và thứ 2 (bằng nhau khi tên bằng nhau)
    public static void question5(Department[] departments) {
        System.out.println("\n--- Question 5 ---");
        boolean isEqual = departments[0].equals(departments[1]);
        System.out.println("Phòng ban 1 (" + departments[0].name + ") == Phòng ban 2 ("
                + departments[1].name + ")? " + isEqual);
    }

    // Question 6: Khởi tạo mảng 5 phòng ban, sắp xếp tăng dần theo tên (ABCD)
    public static void question6() {
        System.out.println("\n--- Question 6 ---");
        Department[] departments = {
                new Department(1, "Sale"),
                new Department(2, "Waiting room"),
                new Department(3, "Boss of director"),
                new Department(4, "Marketing"),
                new Department(5, "Accounting")
        };

        Arrays.sort(departments, (d1, d2) -> d1.name.compareToIgnoreCase(d2.name));

        System.out.println("Danh sách phòng ban sắp xếp theo vần ABCD:");
        for (Department dep : departments) {
            System.out.println("  " + dep.name);
        }
    }

    // Question 7: Khởi tạo mảng 5 phòng ban, sắp xếp tăng dần theo TỪ CUỐI của tên
    // (Accounting -> Boss of director -> Marketing -> waiting room -> Sale: A < d < M < r < S)
    public static void question7() {
        System.out.println("\n--- Question 7 ---");
        Department[] departments = {
                new Department(1, "Sale"),
                new Department(2, "waiting room"),
                new Department(3, "Boss of director"),
                new Department(4, "Marketing"),
                new Department(5, "Accounting")
        };

        Arrays.sort(departments, (d1, d2) -> getLastWord(d1.name).compareToIgnoreCase(getLastWord(d2.name)));

        System.out.println("Danh sách phòng ban sắp xếp theo từ cuối của tên:");
        for (Department dep : departments) {
            System.out.println("  " + dep.name);
        }
    }

    private static String getLastWord(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "";
        }
        String trimmed = name.trim();
        int lastSpace = trimmed.lastIndexOf(' ');
        return (lastSpace == -1) ? trimmed : trimmed.substring(lastSpace + 1);
    }
}
