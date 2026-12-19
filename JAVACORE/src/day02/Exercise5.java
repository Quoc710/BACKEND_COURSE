package day02;

import entity.Account;
import entity.Department;
import entity.Group;
import entity.Position;
import enums.PositionName;
import entity.SampleData;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Exercise5 {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Random RANDOM = new Random();

    public static void main(String[] args) {
        SampleData data = SampleData.create();

        while (true) {
            System.out.println("\nEXERCISE 5");
            System.out.println("1. Question 1 - Nhập 3 số nguyên");
            System.out.println("2. Question 2 - Nhập 2 số thực");
            System.out.println("3. Question 3 - Nhập họ và tên");
            System.out.println("4. Question 4 - Nhập ngày sinh nhật");
            System.out.println("5. Question 5 - Tạo account");
            System.out.println("6. Question 6 - Tạo department");
            System.out.println("7. Question 7 - Nhập số chẵn");
            System.out.println("8. Question 8 - Menu chức năng (1: Account, 2: Department)");
            System.out.println("9. Question 9 - Thêm group vào account");
            System.out.println("10. Question 10 - Menu mở rộng (1..3 + hỏi tiếp tục)");
            System.out.println("11. Question 11 - Menu đầy đủ (1..4 + thêm group ngẫu nhiên)");
            System.out.println("0. Thoát");
            System.out.print("Chọn câu muốn chạy: ");

            int choice = readInt();
            switch (choice) {
                case 1 -> question1();
                case 2 -> question2();
                case 3 -> question3();
                case 4 -> question4();
                case 5 -> {
                    Account acc = question5();
                    data.accounts = appendAccount(data.accounts, acc);
                    System.out.println("Đã tạo: " + acc);
                }
                case 6 -> {
                    Department dep = question6();
                    data.departments = appendDepartment(data.departments, dep);
                    System.out.println("Đã tạo: " + dep);
                }
                case 7 -> question7();
                case 8 -> question8(data);
                case 9 -> question9(data);
                case 10 -> question10(data);
                case 11 -> question11(data);
                case 0 -> {
                    System.out.println("Đã thoát Exercise 5.");
                    return;
                }
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    // Question 1: Nhập 3 số nguyên
    public static void question1() {
        System.out.println("\n--- Question 1 ---");
        System.out.print("Nhập số nguyên thứ 1: ");
        int a = readInt();
        System.out.print("Nhập số nguyên thứ 2: ");
        int b = readInt();
        System.out.print("Nhập số nguyên thứ 3: ");
        int c = readInt();
        System.out.printf("3 số nguyên vừa nhập: %d, %d, %d%n", a, b, c);
    }

    // Question 2: Nhập 2 số thực
    public static void question2() {
        System.out.println("\n--- Question 2 ---");
        System.out.print("Nhập số thực thứ 1: ");
        double a = readDouble();
        System.out.print("Nhập số thực thứ 2: ");
        double b = readDouble();
        System.out.printf("2 số thực vừa nhập: %s, %s%n", a, b);
    }

    // Question 3: Nhập họ và tên
    public static void question3() {
        System.out.println("\n--- Question 3 ---");
        System.out.print("Nhập họ và tên: ");
        String fullName = SCANNER.nextLine().trim();
        System.out.println("Họ và tên vừa nhập: " + fullName);
    }

    // Question 4: Nhập ngày sinh nhật
    public static void question4() {
        System.out.println("\n--- Question 4 ---");
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        while (true) {
            System.out.print("Nhập ngày sinh nhật (dd/MM/yyyy): ");
            String input = SCANNER.nextLine().trim();
            try {
                LocalDate birthday = LocalDate.parse(input, fmt);
                System.out.println("Ngày sinh nhật của bạn: " + birthday.format(fmt));
                return;
            } catch (DateTimeParseException e) {
                System.out.println("Sai định dạng! Vui lòng nhập theo dd/MM/yyyy (ví dụ: 15/08/2000).");
            }
        }
    }

    // Question 5: Method tạo account (Position: 1=Dev, 2=Test, 3=ScrumMaster, 4=PM)
    public static Account question5() {
        System.out.println("\n--- Tạo Account ---");
        Account acc = new Account();
        System.out.print("Nhập ID: ");
        acc.id = readInt();
        System.out.print("Nhập Email: ");
        acc.email = SCANNER.nextLine().trim();
        System.out.print("Nhập Username: ");
        acc.userName = SCANNER.nextLine().trim();
        System.out.print("Nhập FullName: ");
        acc.fullName = SCANNER.nextLine().trim();

        PositionName posName = null;
        while (posName == null) {
            System.out.print("Chọn Position (1: Dev, 2: Tester, 3: ScrumMaster, 4: PM): ");
            int posChoice = readInt();
            switch (posChoice) {
                case 1 -> posName = PositionName.Dev;
                case 2 -> posName = PositionName.Tester;
                case 3 -> posName = PositionName.ScrumMaster;
                case 4 -> posName = PositionName.PM;
                default -> System.out.println("Vui lòng nhập từ 1 đến 4!");
            }
        }
        acc.position = new Position(posName.ordinal() + 1, posName);
        acc.createDate = LocalDateTime.now();
        acc.groups = new Group[0];
        return acc;
    }

    // Question 6: Method tạo department
    public static Department question6() {
        System.out.println("\n--- Tạo Department ---");
        System.out.print("Nhập ID phòng ban: ");
        int id = readInt();
        System.out.print("Nhập tên phòng ban: ");
        String name = SCANNER.nextLine().trim();
        return new Department(id, name);
    }

    // Question 7: Nhập số chẵn từ console
    public static void question7() {
        System.out.println("\n--- Question 7 ---");
        while (true) {
            System.out.print("Nhập một số chẵn: ");
            int n = readInt();
            if (n % 2 == 0) {
                System.out.println("Bạn đã nhập đúng số chẵn: " + n);
                return;
            }
            System.out.println(n + " là số lẻ! Mời nhập lại.");
        }
    }

    // Question 8: Menu flow bước 1 -> bước 2
    public static void question8(SampleData data) {
        System.out.println("\n--- Question 8 ---");
        while (true) {
            System.out.println("Mời bạn nhập vào chức năng muốn sử dụng");
            System.out.println("  1. Tạo account");
            System.out.println("  2. Tạo department");
            System.out.print("Lựa chọn: ");
            int choice = readInt();
            if (choice == 1) {
                Account acc = question5();
                data.accounts = appendAccount(data.accounts, acc); //thêm account mới acc vào mảng data.accounts, rồi gán lại mảng mới vào data.accounts:
                System.out.println("Tạo account thành công: " + acc);
                return;
            } else if (choice == 2) {
                Department dep = question6();
                data.departments = appendDepartment(data.departments, dep);
                System.out.println("Tạo department thành công: " + dep);
                return;
            } else {
                System.out.println("Mời bạn nhập lại");
            }
        }
    }

    // Question 9: Thêm group vào account theo flow 5 bước
    public static void question9(SampleData data) {
        System.out.println("\n--- Question 9: Thêm group vào account ---");
        // Bước 1: In ra tên các usernames
        System.out.println("Danh sách usernames hiện có:");
        for (Account acc : data.accounts) {
            System.out.println(" - " + acc.userName);
        }

        // Bước 2: Yêu cầu nhập username của account
        System.out.print("Nhập username của account: ");
        String username = SCANNER.nextLine().trim();
        Account selectedAcc = findAccountByUsername(data.accounts, username);
        if (selectedAcc == null) {
            System.out.println("Không tìm thấy account có username: " + username);
            return;
        }

        // Bước 3: In ra tên các group
        System.out.println("Danh sách các group hiện có:");
        for (Group grp : data.groups) {
            System.out.println(" - " + grp.name);
        }

        // Bước 4: Yêu cầu nhập tên group
        System.out.print("Nhập tên group muốn thêm: ");
        String groupName = SCANNER.nextLine().trim();
        Group selectedGrp = findGroupByName(data.groups, groupName);
        if (selectedGrp == null) {
            System.out.println("Không tìm thấy group có tên: " + groupName);
            return;
        }

        // Bước 5: Thêm account vào group
        addAccountToGroup(selectedAcc, selectedGrp);
    }

    // Question 10: Tiếp tục Question 8 & Question 9
    public static void question10(SampleData data) {
        System.out.println("\n--- Question 10 ---");
        while (true) {
            System.out.println("Mời bạn nhập vào chức năng muốn sử dụng");
            System.out.println("  1. Tạo account");
            System.out.println("  2. Tạo department");
            System.out.println("  3. Thêm group vào account");
            System.out.print("Lựa chọn: ");
            int choice = readInt();

            switch (choice) {
                case 1 -> {
                    Account acc = question5();
                    data.accounts = appendAccount(data.accounts, acc);
                    System.out.println("Tạo account thành công: " + acc);
                }
                case 2 -> {
                    Department dep = question6();
                    data.departments = appendDepartment(data.departments, dep);
                    System.out.println("Tạo department thành công: " + dep);
                }
                case 3 -> question9(data);
                default -> {
                    System.out.println("Mời bạn nhập lại");
                    continue;
                }
            }

            // Bước 3: Hỏi người dùng có muốn tiếp tục không
            if (!askContinue()) {
                return;
            }
        }
    }

    // Question 11: Tiếp tục Question 10, bổ sung chức năng 4 (thêm account vào group ngẫu nhiên)
    public static void question11(SampleData data) {
        System.out.println("\n--- Question 11 ---");
        while (true) {
            System.out.println("Mời bạn nhập vào chức năng muốn sử dụng");
            System.out.println("  1. Tạo account");
            System.out.println("  2. Tạo department");
            System.out.println("  3. Thêm group vào account");
            System.out.println("  4. Thêm account vào 1 nhóm ngẫu nhiên");
            System.out.print("Lựa chọn: ");
            int choice = readInt();

            switch (choice) {
                case 1 -> {
                    Account acc = question5();
                    data.accounts = appendAccount(data.accounts, acc);
                    System.out.println("Tạo account thành công: " + acc);
                }
                case 2 -> {
                    Department dep = question6();
                    data.departments = appendDepartment(data.departments, dep);
                    System.out.println("Tạo department thành công: " + dep);
                }
                case 3 -> question9(data);
                case 4 -> addAccountToRandomGroup(data);
                default -> {
                    System.out.println("Mời bạn nhập lại");
                    continue;
                }
            }

            if (!askContinue()) {
                return;
            }
        }
    }

    private static void addAccountToRandomGroup(SampleData data) {
        System.out.println("\n--- Thêm account vào 1 nhóm ngẫu nhiên ---");
        // Bước 1: In ra tên các usernames
        System.out.println("Danh sách usernames hiện có:");
        for (Account acc : data.accounts) {
            System.out.println(" - " + acc.userName);
        }

        // Bước 2: Yêu cầu nhập username
        System.out.print("Nhập username của account: ");
        String username = SCANNER.nextLine().trim();
        Account selectedAcc = findAccountByUsername(data.accounts, username);
        if (selectedAcc == null) {
            System.out.println("Không tìm thấy account có username: " + username);
            return;
        }

        // Bước 3: Chọn ngẫu nhiên 1 group
        Group randomGroup = data.groups[RANDOM.nextInt(data.groups.length)];
        System.out.println("Group được chọn ngẫu nhiên: " + randomGroup.name);

        // Bước 4: Thêm account vào group
        addAccountToGroup(selectedAcc, randomGroup);
    }

    private static boolean askContinue() {
        while (true) {
            System.out.print("Bạn có muốn thực hiện chức năng khác không? (Có/Không): ");
            String answer = SCANNER.nextLine().trim();
            if (answer.equalsIgnoreCase("Có") || answer.equalsIgnoreCase("Co")) {
                return true;
            } else if (answer.equalsIgnoreCase("Không") || answer.equalsIgnoreCase("Khong")) {
                System.out.println("Kết thúc chương trình.");
                return false;
            }
            System.out.println("Vui lòng nhập 'Có' hoặc 'Không'.");
        }
    }

    private static void addAccountToGroup(Account acc, Group grp) {
        if (acc.groups == null) {
            acc.groups = new Group[0];
        }
        for (Group g : acc.groups) {
            if (g.id == grp.id) {
                System.out.println("Account '" + acc.userName + "' đã thuộc group '" + grp.name + "' rồi.");
                return;
            }
        }
        acc.groups = Arrays.copyOf(acc.groups, acc.groups.length + 1);
        acc.groups[acc.groups.length - 1] = grp;

        if (grp.accounts == null) {
            grp.accounts = new Account[0];
        }
        grp.accounts = Arrays.copyOf(grp.accounts, grp.accounts.length + 1);
        grp.accounts[grp.accounts.length - 1] = acc;

        System.out.println("Đã thêm account '" + acc.userName + "' vào group '" + grp.name + "' thành công!");
    }

    private static Account findAccountByUsername(Account[] accounts, String username) {
        for (Account acc : accounts) {
            if (acc.userName.equalsIgnoreCase(username)) {
                return acc;
            }
        }
        return null;
    }

    private static Group findGroupByName(Group[] groups, String name) {
        for (Group grp : groups) {
            if (grp.name.equalsIgnoreCase(name)) {
                return grp;
            }
        }
        return null;
    }

    private static Account[] appendAccount(Account[] arr, Account acc) {
        Account[] next = Arrays.copyOf(arr, arr.length + 1);
        next[next.length - 1] = acc;
        return next;
    }

    private static Department[] appendDepartment(Department[] arr, Department dep) {
        Department[] next = Arrays.copyOf(arr, arr.length + 1);
        next[next.length - 1] = dep;
        return next;
    }

    private static int readInt() {
        while (true) {
            String line = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.print("Không phải số nguyên hợp lệ, mời nhập lại: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            String line = SCANNER.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.print("Không phải số thực hợp lệ, mời nhập lại: ");
            }
        }
    }
}
