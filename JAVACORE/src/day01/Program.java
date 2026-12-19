package day01;

import entity.Account;
import entity.Answer;
import entity.CategoryQuestion;
import entity.Department;
import entity.Exam;
import entity.ExamQuestion;
import entity.Group;
import entity.GroupAccount;
import entity.Position;
import entity.Question;
import entity.TypeQuestion;
import enums.PositionName;
import enums.TypeName;

import java.time.LocalDateTime;

public class Program {
    public static void main(String[] args) {
        // Question 2: khởi tạo ít nhất 3 đối tượng đối với mỗi table trong java

        // 1. Department
        Department dep1 = new Department(1, "Sale");
        Department dep2 = new Department(2, "Marketing");
        Department dep3 = new Department(3, "Engineering");

        // 2. Position
        Position pos1 = new Position(1, PositionName.Dev);
        Position pos2 = new Position(2, PositionName.Tester);
        Position pos3 = new Position(3, PositionName.ScrumMaster);
        Position pos4 = new Position(4, PositionName.PM);

        // 3. Account
        Account acc1 = new Account(1, "NguyenVanA@gmail.com", "nguyenvana", "Nguyễn Văn A",
                dep1, pos1, LocalDateTime.now());
        Account acc2 = new Account(2, "NguyenVanB@gmail.com", "nguyenvanb", "Nguyễn Văn B",
                dep2, pos2, LocalDateTime.now());
        Account acc3 = new Account(3, "NguyenVanC@gmail.com", "nguyenvanc", "Nguyễn Văn C",
                dep3, pos3, LocalDateTime.now());
        Account acc4 = new Account(4, "NguyenVanD@gmail.com", "nguyenvand", "Nguyễn Văn D",
                null, pos4, LocalDateTime.now());

        // 4. Group
        Group grp1 = new Group(1, "Java Fresher", acc1, LocalDateTime.now());
        Group grp2 = new Group(2, "C# Fresher", acc2, LocalDateTime.now());
        Group grp3 = new Group(3, "Python Fresher", acc3, LocalDateTime.now());
        Group grp4 = new Group(4, "JavaScript Fresher", acc1, LocalDateTime.now());

        // Gán quan hệ nhiều-nhiều giữa Account và Group
        acc1.groups = new Group[]{grp1, grp4};
        acc2.groups = new Group[]{grp1, grp2};
        acc3.groups = new Group[]{grp1, grp2, grp3};
        acc4.groups = new Group[]{grp1, grp2, grp3, grp4};

        grp1.accounts = new Account[]{acc1, acc2, acc3, acc4};
        grp2.accounts = new Account[]{acc2, acc3, acc4};
        grp3.accounts = new Account[]{acc3, acc4};
        grp4.accounts = new Account[]{acc1, acc4};

        // 5. GroupAccount
        GroupAccount ga1 = new GroupAccount(grp1, acc1, LocalDateTime.now());
        GroupAccount ga2 = new GroupAccount(grp1, acc2, LocalDateTime.now());
        GroupAccount ga3 = new GroupAccount(grp3, acc3, LocalDateTime.now());

        // 6. TypeQuestion
        TypeQuestion type1 = new TypeQuestion(1, TypeName.essay);
        TypeQuestion type2 = new TypeQuestion(2, TypeName.mutiple_choice);
        TypeQuestion type3 = new TypeQuestion(3, TypeName.essay);

        // 7. CategoryQuestion
        CategoryQuestion cat1 = new CategoryQuestion(1, "Java");
        CategoryQuestion cat2 = new CategoryQuestion(2, "SQL");
        CategoryQuestion cat3 = new CategoryQuestion(3, ".NET");

        // 8. Question
        Question q1 = new Question(1, "What's your name?", cat1, type2,
                acc1, LocalDateTime.now());
        Question q2 = new Question(2, "How are you?", cat2, type1,
                acc2, LocalDateTime.now());
        Question q3 = new Question(3, "How old are you?", cat1, type1,
                acc3, LocalDateTime.now());

        // 9. Answer
        Answer ans1 = new Answer(1, "Nguyen Van A", q1, true);
        Answer ans2 = new Answer(2, "Fine", q2, true);
        Answer ans3 = new Answer(3, "20", q3, true);

        // 10. Exam
        Exam exam1 = new Exam(1, "Bt1", "Java Core Final Exam", cat1, 60,
                acc1, LocalDateTime.now());
        Exam exam2 = new Exam(2, "Bt2", "SQL Basic Exam", cat2, 45,
                acc2, LocalDateTime.now());
        Exam exam3 = new Exam(3, "Bt3", "Python Foundation Exam", cat3, 90,
                acc3, LocalDateTime.now());

        // Gán quan hệ nhiều-nhiều giữa Exam và Question
        exam1.questions = new Question[]{q1, q3};
        exam2.questions = new Question[]{q2};
        exam3.questions = new Question[]{q1};

        q1.exams = new Exam[]{exam1, exam3};
        q2.exams = new Exam[]{exam2};
        q3.exams = new Exam[]{exam1};

        // 11. ExamQuestion
        ExamQuestion eq1 = new ExamQuestion(exam1, q1);
        ExamQuestion eq2 = new ExamQuestion(exam1, q3);
        ExamQuestion eq3 = new ExamQuestion(exam2, q2);

        // Question 3: Trong file Program.java, hãy in ít nhất 1 giá trị của mỗi đối tượng ra
        System.out.println("\n1. Department:");
        System.out.println("  " + dep1);
        System.out.println("  " + dep2);
        System.out.println("  " + dep3);

        System.out.println("\n2. Position:");
        System.out.println("  " + pos1);
        System.out.println("  " + pos2);
        System.out.println("  " + pos3);
        System.out.println("  " + pos4);

        System.out.println("\n3. Account:");
        System.out.println("  " + acc1);
        System.out.println("  " + acc2);
        System.out.println("  " + acc3);
        System.out.println("  " + acc4);

        System.out.println("\n4. Group:");
        System.out.println("  " + grp1);
        System.out.println("  " + grp2);
        System.out.println("  " + grp3);
        System.out.println("  " + grp4);

        System.out.println("\n5. GroupAccount:");
        System.out.println("  " + ga1);
        System.out.println("  " + ga2);
        System.out.println("  " + ga3);

        System.out.println("\n6. TypeQuestion:");
        System.out.println("  " + type1);
        System.out.println("  " + type2);
        System.out.println("  " + type3);

        System.out.println("\n7. CategoryQuestion:");
        System.out.println("  " + cat1);
        System.out.println("  " + cat2);
        System.out.println("  " + cat3);

        System.out.println("\n8. Question:");
        System.out.println("  " + q1);
        System.out.println("  " + q2);
        System.out.println("  " + q3);

        System.out.println("\n9. Answer:");
        System.out.println("  " + ans1);
        System.out.println("  " + ans2);
        System.out.println("  " + ans3);

        System.out.println("\n10. Exam:");
        System.out.println("  " + exam1);
        System.out.println("  " + exam2);
        System.out.println("  " + exam3);

        System.out.println("\n11. ExamQuestion:");
        System.out.println("  " + eq1);
        System.out.println("  " + eq2);
        System.out.println("  " + eq3);
    }
}
