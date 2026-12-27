package day03;

import entity.Group;
import entity.SampleData;

import java.util.Scanner;

public class Exercise4 {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        SampleData data = SampleData.create();

        while (true) {
            System.out.print("Chọn câu muốn chạy (1 -> 16, nhập 0 để thoát): ");
            int choice = readInt();
            switch (choice) {
                case 1 -> question1(); // cách dùng "->" thì nó sẽ tự dừng sau case , còn dùng như bình thường thì nó vẫn cần phải có break
                case 2 -> question2();
                case 3 -> question3();
                case 4 -> question4();
                case 5 -> question5();
                case 6 -> question6();
                case 7 -> question7();
                case 8 -> question8(data.groups);
                case 9 -> question9(data.groups);
                case 10 -> question10();
                case 11 -> question11();
                case 12 -> question12();
                case 13 -> question13();
                case 14 -> question14();
                case 15 -> question15();
                case 16 -> question16();
                case 0 -> {
                    System.out.println("Đã thoát Exercise 4.");
                    return;
                }
                default -> System.out.println("Vui lòng chọn từ 0 đến 16!");
            }
        }
    }

    // Question 1: Nhập xâu ký tự, đếm số lượng từ
    public static void question1() {
        System.out.println("\n--- Question 1 ---");
        System.out.print("Nhập một xâu ký tự: ");
        String input = SCANNER.nextLine().trim();
        int wordCount = input.isEmpty() ? 0 : input.split("\\s+").length;
        System.out.println("Số lượng từ trong xâu: " + wordCount);
    }

    // Question 2: Nhập s1, s2 rồi nối s2 vào sau s1
    public static void question2() {
        System.out.println("\n--- Question 2 ---");
        System.out.print("Nhập xâu s1: ");
        String s1 = SCANNER.nextLine();
        System.out.print("Nhập xâu s2: ");
        String s2 = SCANNER.nextLine();
        System.out.println("Kết quả nối chuỗi: " + s1.concat(s2));
    }

    // Question 3: Nhập tên, nếu chưa viết hoa chữ cái đầu thì viết hoa lên
    public static void question3() {
        System.out.println("\n--- Question 3 ---");
        System.out.print("Nhập tên: ");
        String name = SCANNER.nextLine().trim();
        if (name.isEmpty()) {
            System.out.println("Tên rỗng!");
            return;
        }
        String result = Character.toUpperCase(name.charAt(0)) + name.substring(1);
        System.out.println("Tên sau khi kiểm tra viết hoa chữ cái đầu: " + result);
    }

    // Question 4: Nhập tên, in từng ký tự (viết hoa) theo định dạng
    public static void question4() {
        System.out.println("\n--- Question 4 ---");
        System.out.print("Nhập tên: ");
        String name = SCANNER.nextLine().trim();
        for (int i = 0; i < name.length(); i++) {
            System.out.println("Ký tự thứ " + (i + 1) + " là: " + Character.toUpperCase(name.charAt(i)));
        }
    }

    // Question 5: Nhập họ, nhập tên rồi in ra họ và tên đầy đủ
    public static void question5() {
        System.out.println("\n--- Question 5 ---");
        System.out.print("Nhập họ: ");
        String lastName = SCANNER.nextLine().trim();
        System.out.print("Nhập tên: ");
        String firstName = SCANNER.nextLine().trim();
        System.out.println("Họ và tên đầy đủ: " + lastName + " " + firstName);
    }

    // Question 6: Nhập họ và tên đầy đủ -> tách ra Họ, Tên đệm, Tên
    public static void question6() {
        System.out.println("\n--- Question 6 ---");
        System.out.print("Nhập họ và tên đầy đủ: ");
        String fullName = SCANNER.nextLine().trim();
        if (fullName.isEmpty()) {
            System.out.println("Họ tên rỗng!");
            return;
        }
        String[] parts = fullName.split("\\s+");
        String ho = parts[0];
        String ten = (parts.length > 1) ? parts[parts.length - 1] : "";
        String tenDem = "";
        // StringBuilder nếu muốn tối ưu bộ nhớ nó sẽ sửa trực tiếp trên bô nhớ
        // còn nếu sử dụng cách này thì nó sẽ tạo ra 1 đối tượng mới trong bộ nhớ rồi copy toàn bộ chữ cũ sang , và rồi cái cũ trở thành rác k dọn được 
        for (int i = 1; i < parts.length - 1; i++) {
            if (!tenDem.isEmpty()) tenDem += " ";
            tenDem += parts[i];
        }
        System.out.println("Họ là: " + ho);
        System.out.println("Tên đệm là: " + tenDem);
        System.out.println("Tên là: " + ten);
    }

    // Question 7: Chuẩn hóa họ và tên đầy đủ
    // a) Xóa dấu cách thừa ở đầu, cuối và giữa
    // b) Viết hoa chữ cái đầu mỗi từ
    public static void question7() {
        System.out.println("\n--- Question 7 ---");
        System.out.print("Nhập họ và tên đầy đủ: ");
        String input = SCANNER.nextLine();

        // a) Xóa khoảng trắng thừa đầu, cuối và giữa
        String trimmed = input.trim().replaceAll("\\s+", " ");
        System.out.println("a) Sau khi xóa khoảng trắng thừa: \"" + trimmed + "\"");

        // b) Viết hoa chữ cái đầu mỗi từ
        if (trimmed.isEmpty()) {
            System.out.println("b) Chuỗi rỗng!");
            return;
        }
        String[] words = trimmed.split(" ");
        StringBuilder normalized = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            String w = words[i].toLowerCase();
            normalized.append(Character.toUpperCase(w.charAt(0))).append(w.substring(1));
            if (i < words.length - 1) normalized.append(' ');
        }
        System.out.println("b) Sau khi viết hoa chữ cái đầu mỗi từ: \"" + normalized + "\"");
    }

    // Question 8: In ra tất cả các group có chứa chữ "Java"
    public static void question8(Group[] groups) {
        System.out.println("\n--- Question 8 ---");
        System.out.println("Các group có chứa chữ \"Java\":");
        boolean found = false;
        for (Group grp : groups) {
            if (grp.name != null && grp.name.contains("Java")) {
                System.out.println("  " + grp);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  (Không có group nào chứa chữ \"Java\")");
        }
    }

    // Question 9: In ra tất cả các group có tên đúng bằng "Java"
    public static void question9(Group[] groups) {
        System.out.println("\n--- Question 9 ---");
        System.out.println("Các group có tên là \"Java\":");
        boolean found = false;
        for (Group grp : groups) {
            if ("Java".equals(grp.name)) {
                System.out.println("  " + grp);
                found = true;
            }
        }
        if (!found) {
            System.out.println("  (Không có group nào tên đúng bằng \"Java\")");
        }
    }

    // Question 10: Kiểm tra 2 chuỗi có là đảo ngược của nhau không
    public static void question10() {
        System.out.println("\n--- Question 10 ---");
        System.out.print("Nhập chuỗi 1: ");
        String s1 = SCANNER.nextLine();
        System.out.print("Nhập chuỗi 2: ");
        String s2 = SCANNER.nextLine();
        System.out.println(isReverse(s1, s2) ? "OK" : "KO");
    }

    public static boolean isReverse(String s1, String s2) {
        if (s1 == null || s2 == null || s1.length() != s2.length()) {
            return false;
        }
        return reverseWithLoop(s1).equals(s2);
    }

    public static String reverseWithLoop(String str) {
        StringBuilder sb = new StringBuilder();
        for (int i = str.length() - 1; i >= 0; i--) {
            sb.append(str.charAt(i));
        }
        return sb.toString();
    }
    // Question 12: Đảo ngược chuỗi sử dụng vòng lặp
    public static void question12() {
        System.out.println("\n--- Question 12 ---");
        System.out.print("Nhập chuỗi cần đảo ngược: ");
        String str = SCANNER.nextLine();
        System.out.println("Chuỗi đảo ngược: " + reverseWithLoop(str));
    }

  
    // Question 11: Tìm số lần xuất hiện ký tự 'a' trong chuỗi
    public static void question11() {
        System.out.println("\n--- Question 11 ---");
        System.out.print("Nhập chuỗi: ");
        String str = SCANNER.nextLine();
        int count = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'a') {
                count++;
            }
        }
        System.out.println("Số lần xuất hiện ký tự 'a': " + count);
    }

    

    // Question 13: Kiểm tra chuỗi KHÔNG chứa chữ số 
    public static void question13() {
        System.out.println("\n--- Question 13 ---");
        System.out.print("Nhập chuỗi cần kiểm tra: ");
        String str = SCANNER.nextLine();
        System.out.println("Kết quả (không chứa chữ số?): " + notContainsDigit(str));
    }

    public static boolean notContainsDigit(String str) {
        if (str == null) {
            return false;
        }
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c >= '0' && c <= '9') {
                return false;
            }
        }
        return true;
    }

    // Question 14: Replace character (VD: "VTI Academy", 'e' -> '*' => "VTI Acad*my")
    public static void question14() {
        System.out.println("\n--- Question 14 ---");
        System.out.print("Nhập chuỗi str: ");
        String str = SCANNER.nextLine();
        System.out.print("Nhập ký tự cần thay thế: ");
        String oldInput = SCANNER.nextLine();
        System.out.print("Nhập ký tự thay thế mới: ");
        String newInput = SCANNER.nextLine();
        if (oldInput.isEmpty() || newInput.isEmpty()) {
            System.out.println("Ký tự không được để trống!");
            return;
        }
        char oldChar = oldInput.charAt(0);
        char newChar = newInput.charAt(0);
        System.out.println("Kết quả: " + str.replace(oldChar, newChar));
    }

    // Question 15: Đảo ngược các từ trong chuỗi KHÔNG dùng thư viện (VD: " I am developer " -> "developer am I")
    public static void question15() {
        System.out.println("\n--- Question 15 ---");
        System.out.print("Nhập chuỗi cần đảo ngược theo từ: ");
        String str = SCANNER.nextLine();
        System.out.println("Kết quả: \"" + reverseWordsManual(str) + "\"");
    }

    public static String reverseWordsManual(String str) {
        if (str == null) return "";
        int len = str.length();
        // Bỏ khoảng trắng ở đầu và cuối thủ công
        int left = 0;
        while (left < len && str.charAt(left) == ' ') left++;
        int right = len - 1;
        while (right >= left && str.charAt(right) == ' ') right--;

        if (left > right) return "";

        String result = "";
        int i = right;
        while (i >= left) {
            while (i >= left && str.charAt(i) == ' ') i--;
            int end = i;
            while (i >= left && str.charAt(i) != ' ') i--;
            int start = i + 1;

            String word = "";
            for (int k = start; k <= end; k++) {
                word += str.charAt(k);
            }
            if (!result.isEmpty()) {
                result += " ";
            }
            result += word;
        }
        return result;
    }

    // Question 16: Chia chuỗi str thành các phần bằng nhau mỗi phần n ký tự (không chia được in "KO")
    public static void question16() {
        System.out.println("\n--- Question 16 ---");
        System.out.print("Nhập chuỗi str: ");
        String str = SCANNER.nextLine();
        System.out.print("Nhập số nguyên n (>= 0): ");
        int n = readInt();

        if (str == null || str.isEmpty() || n <= 0 || str.length() % n != 0) {
            System.out.println("KO");
            return;
        }
        System.out.println("Các phần sau khi chia (mỗi phần " + n + " ký tự):");
        for (int i = 0; i < str.length(); i += n) {
            System.out.println("  " + str.substring(i, i + n));
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(SCANNER.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Không phải số nguyên hợp lệ, mời nhập lại: ");
            }
        }
    }
}
