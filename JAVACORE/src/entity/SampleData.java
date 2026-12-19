package entity;

import enums.PositionName;
import enums.TypeName;

import java.time.LocalDateTime;

public class SampleData {
    public Department[] departments;
    public Position[] positions;
    public Account[] accounts;
    public Group[] groups;
    public GroupAccount[] groupAccounts;
    public TypeQuestion[] typeQuestions;
    public CategoryQuestion[] categoryQuestions;
    public Question[] questions;
    public Answer[] answers;
    public Exam[] exams;
    public ExamQuestion[] examQuestions;

    public static SampleData create() {
        SampleData data = new SampleData();

        // 1. Departments
        Department dep1 = new Department(1, "Sale");
        Department dep2 = new Department(2, "Marketing");
        Department dep3 = new Department(3, "Engineering");
        data.departments = new Department[]{dep1, dep2, dep3};

        // 2. Positions
        Position pos1 = new Position(1, PositionName.Dev);
        Position pos2 = new Position(2, PositionName.Tester);
        Position pos3 = new Position(3, PositionName.ScrumMaster);
        Position pos4 = new Position(4, PositionName.PM);
        data.positions = new Position[]{pos1, pos2, pos3, pos4};

        // 3. Accounts 
        Account acc1 = new Account(1, "NguyenVanA@gmail.com", "nguyenvana", "Nguyễn Văn A",
                dep1, pos1, LocalDateTime.now());
        Account acc2 = new Account(2, "NguyenVanB@gmail.com", "nguyenvanb", "Nguyễn Văn B",
                dep2, pos2, LocalDateTime.now());
        Account acc3 = new Account(3, "NguyenVanC@gmail.com", "nguyenvanc", "Nguyễn Văn C",
                dep3, pos3, LocalDateTime.now());
        Account acc4 = new Account(4, "NguyenVanD@gmail.com", "nguyenvand", "Nguyễn Văn D",
                null, pos4, LocalDateTime.now());
        data.accounts = new Account[]{acc1, acc2, acc3, acc4};

        // 4. Groups 
        Group grp1 = new Group(1, "Java Fresher", acc1, LocalDateTime.now());
        Group grp2 = new Group(2, "C# Fresher", acc2, LocalDateTime.now());
        Group grp3 = new Group(3, "Python Fresher", acc3, LocalDateTime.now());
        Group grp4 = new Group(4, "JavaScript Fresher", acc1, LocalDateTime.now());
        data.groups = new Group[]{grp1, grp2, grp3, grp4};

        // Gán quan hệ nhiều-nhiều giữa Account và Group
        acc1.groups = new Group[]{grp1, grp4};
        acc2.groups = new Group[]{grp1, grp2};
        acc3.groups = new Group[]{grp1, grp2, grp3};
        acc4.groups = new Group[]{grp1, grp2, grp3, grp4};

        grp1.accounts = new Account[]{acc1, acc2, acc3, acc4};
        grp2.accounts = new Account[]{acc2, acc3, acc4};
        grp3.accounts = new Account[]{acc3, acc4};
        grp4.accounts = new Account[]{acc1, acc4};

        // 5. GroupAccounts
        GroupAccount ga1 = new GroupAccount(grp1, acc1, LocalDateTime.now());
        GroupAccount ga2 = new GroupAccount(grp1, acc2, LocalDateTime.now());
        GroupAccount ga3 = new GroupAccount(grp3, acc3, LocalDateTime.now());
        data.groupAccounts = new GroupAccount[]{ga1, ga2, ga3};

        // 6. TypeQuestions
        TypeQuestion type1 = new TypeQuestion(1, TypeName.essay);
        TypeQuestion type2 = new TypeQuestion(2, TypeName.mutiple_choice);
        TypeQuestion type3 = new TypeQuestion(3, TypeName.essay);
        data.typeQuestions = new TypeQuestion[]{type1, type2, type3};

        // 7. CategoryQuestions
        CategoryQuestion cat1 = new CategoryQuestion(1, "Java");
        CategoryQuestion cat2 = new CategoryQuestion(2, "SQL");
        CategoryQuestion cat3 = new CategoryQuestion(3, ".NET");
        data.categoryQuestions = new CategoryQuestion[]{cat1, cat2, cat3};

        // 8. Questions
        Question q1 = new Question(1, "What's your name?", cat1, type2,
                acc1, LocalDateTime.now());
        Question q2 = new Question(2, "How are you?", cat2, type1,
                acc2, LocalDateTime.now());
        Question q3 = new Question(3, "How old are you?", cat1, type1,
                acc3, LocalDateTime.now());
        data.questions = new Question[]{q1, q2, q3};

        // 9. Answers
        Answer ans1 = new Answer(1, "Nguyen Van A", q1, true);
        Answer ans2 = new Answer(2, "Fine", q2, true);
        Answer ans3 = new Answer(3, "20", q3, true);
        data.answers = new Answer[]{ans1, ans2, ans3};

        // 10. Exams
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
        data.exams = new Exam[]{exam1, exam2, exam3};

        // 11. ExamQuestions
        ExamQuestion eq1 = new ExamQuestion(exam1, q1);
        ExamQuestion eq2 = new ExamQuestion(exam1, q3);
        ExamQuestion eq3 = new ExamQuestion(exam2, q2);
        data.examQuestions = new ExamQuestion[]{eq1, eq2, eq3};

        return data;
    }
}
