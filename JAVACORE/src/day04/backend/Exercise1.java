package day04.backend;

import day04.entity.Account;
import day04.entity.Department;
import day04.entity.Group;
import day04.entity.Position;
import day04.entity.PositionName;

import java.time.LocalDateTime;

public class Exercise1 {

    public void question1() {
        System.out.println("\n--- Exercise 1 - Question 1 ---");
        Department dep1 = new Department();
        Department dep2 = new Department("Sale");

        System.out.println("Constructor không tham số: " + dep1);
        System.out.println("Constructor có nameDepartment (default id = 0): " + dep2);
    }

    public void question2() {
        System.out.println("\n--- Exercise 1 - Question 2 ---");
        Position posDev = new Position(1, PositionName.Dev);
        Position posPM = new Position(4, PositionName.PM);

        Account accA = new Account();
        Account accB = new Account(1, "nguyenvana@vti.com.vn", "nguyenvana", "Nguyễn", "Văn A");
        Account accC = new Account(2, "tranvanb@vti.com.vn", "tranvanb", "Trần", "Văn B", posDev);
        Account accD = new Account(3, "lethic@vti.com.vn", "lethic", "Lê", "Thị C", posPM, LocalDateTime.now());

        System.out.println("a) Không tham số: " + accA);
        System.out.println("b) id, email, username, firstName, lastName: " + accB);
        System.out.println("c) thêm Position (createDate = now): " + accC);
        System.out.println("d) thêm Position & createDate: " + accD);
    }

    public void question3() {
        System.out.println("\n--- Exercise 1 - Question 3 ---");
        Account creator = new Account(1, "creator@vti.com.vn", "creator1", "Nguyễn", "Quản Lý");
        Account member1 = new Account(2, "mem1@vti.com.vn", "mem1", "Trần", "An");
        Account member2 = new Account(3, "mem2@vti.com.vn", "mem2", "Lê", "Bình");

        Group grpA = new Group();
        Group grpB = new Group("Java Fresher", creator, new Account[]{member1, member2}, LocalDateTime.now());
        Group grpC = new Group("SQL Core", creator, new String[]{"user_a", "user_b", "user_c"}, LocalDateTime.now());

        System.out.println("a) Không tham số: " + grpA);
        System.out.println("b) Với Account[] accounts: " + grpB);
        System.out.println("c) Với String[] usernames: " + grpC);
    }
}

