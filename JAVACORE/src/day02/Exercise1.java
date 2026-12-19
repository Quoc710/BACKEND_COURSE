package day02;

import entity.Account;
import entity.Department;
import entity.Group;
import enums.PositionName;
import entity.SampleData;

public class Exercise1 {

    public static void main(String[] args) {
        SampleData data = SampleData.create();

        System.out.println("EXERCISE 1");
        question1(data.accounts[1]);
        question2(data.accounts[1]);
        question3(data.accounts[1]);
        question4(data.accounts[0]);
        question5(data.groups[0]);
        question6(data.accounts[1]);
        question7(data.accounts[0]);
        question8(data.accounts);
        question9(data.departments);
        question10(data.accounts);
        question11(data.departments);
        question12(data.departments);
        question13(data.accounts);
        question14(data.accounts);
        question15();
        question16(data.accounts, data.departments);
        question17(data.accounts, data.departments);
    }

    // Question 1: Kiểm tra account thứ 2 có phòng ban chưa
    public static void question1(Account acc2) {
        System.out.println("\n--- Question 1 ---");
        if (acc2.department == null) {
            System.out.println("Nhân viên này chưa có phòng ban");
        } else {
            System.out.println("Phòng ban của nhân viên này là " + acc2.department.name);
        }
    }

    // Question 2: IF - Kiểm tra số lượng group của account thứ 2
    public static void question2(Account acc2) {
        System.out.println("\n--- Question 2 ---");
        int count = (acc2.groups == null) ? 0 : acc2.groups.length;
        if (count == 0) {
            System.out.println("Nhân viên này chưa có group");
        } else if (count == 1 || count == 2) {
            System.out.println("Group của nhân viên này là Java Fresher, C# Fresher");
        } else if (count == 3) {
            System.out.println("Nhân viên này là người quan trọng, tham gia nhiều group");
        } else {
            System.out.println("Nhân viên này là người hóng chuyện, tham gia tất cả các group");
        }
    }

    // Question 3: Toán tử ternary làm lại Question 1
    public static void question3(Account acc2) {
        System.out.println("\n--- Question 3 ---");
        String result = (acc2.department == null)? "Nhân viên này chưa có phòng ban": "Phòng ban của nhân viên này là " + acc2.department.name;
        System.out.println(result);
    }

    // Question 4: Toán tử ternary kiểm tra Position của account thứ 1
    public static void question4(Account acc1) {
        System.out.println("\n--- Question 4 ---");
        String result = (acc1.position != null && acc1.position.name == PositionName.Dev)
                ? "Đây là Developer"
                : "Người này không phải là Developer";
        System.out.println(result);
    }

    // Question 5: SWITCH CASE - Số lượng account trong nhóm thứ 1
    public static void question5(Group group1) {
        System.out.println("\n--- Question 5 ---");
        int count = (group1.accounts == null) ? 0 : group1.accounts.length;
        switch (count) {
            case 1:
                System.out.println("Nhóm có một thành viên");
                break;
            case 2:
                System.out.println("Nhóm có hai thành viên");
                break;
            case 3:
                System.out.println("Nhóm có ba thành viên");
                break;
            default:
                System.out.println("Nhóm có nhiều thành viên");
                break;
        }
    }

    // Question 6: SWITCH CASE làm lại Question 2
    public static void question6(Account acc2) {
        System.out.println("\n--- Question 6 ---");
        int count = (acc2.groups == null) ? 0 : acc2.groups.length;
        switch (count) {
            case 0:
                System.out.println("Nhân viên này chưa có group");
                break;
            case 1:
            case 2:
                System.out.println("Group của nhân viên này là Java Fresher, C# Fresher");
                break;
            case 3:
                System.out.println("Nhân viên này là người quan trọng, tham gia nhiều group");
                break;
            default:
                System.out.println("Nhân viên này là người hóng chuyện, tham gia tất cả các group");
                break;
        }
    }

    // Question 7: SWITCH CASE làm lại Question 4
    public static void question7(Account acc1) {
        System.out.println("\n--- Question 7 ---");
        if (acc1.position == null) {
            System.out.println("Người này không phải là Developer");
            return;
        }
        switch (acc1.position.name) {
            case Dev:
                System.out.println("Đây là Developer");
                break;
            default:
                System.out.println("Người này không phải là Developer");
                break;
        }
    }

    // Question 8: FOREACH - In thông tin các account: Email, FullName, tên phòng ban của họ
    public static void question8(Account[] accounts) {
        System.out.println("\n--- Question 8 ---");
        for (Account acc : accounts) {
            String depName = (acc.department != null) ? acc.department.name : "Chưa có phòng ban";
            System.out.println("Email: " + acc.email + " | FullName: " + acc.fullName + " | Phòng ban: " + depName);
        }
    }

    // Question 9: FOREACH - In thông tin các phòng ban: id, name
    public static void question9(Department[] departments) {
        System.out.println("\n--- Question 9 ---");
        for (Department dep : departments) {
            System.out.println("Id: " + dep.id + " | Name: " + dep.name);
        }
    }

    // Question 10: FOR - In thông tin các account theo định dạng yêu cầu
    public static void question10(Account[] accounts) {
        System.out.println("\n--- Question 10 ---");
        for (int i = 0; i < accounts.length; i++) {
            String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
            System.out.println("Thông tin account thứ " + (i + 1) + " là:");
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println("Phòng ban: " + depName);
        }
    }

    // Question 11: FOR - In thông tin các phòng ban theo định dạng yêu cầu
    public static void question11(Department[] departments) {
        System.out.println("\n--- Question 11 ---");
        for (int i = 0; i < departments.length; i++) {
            System.out.println("Thông tin department thứ " + (i + 1) + " là:");
            System.out.println("Id: " + departments[i].id);
            System.out.println("Name: " + departments[i].name);
        }
    }

    // Question 12: FOR - Chỉ in thông tin 2 department đầu tiên
    public static void question12(Department[] departments) {
        System.out.println("\n--- Question 12 ---");
        int limit = Math.min(2, departments.length);
        for (int i = 0; i < limit; i++) {
            System.out.println("Thông tin department thứ " + (i + 1) + " là:");
            System.out.println("Id: " + departments[i].id);
            System.out.println("Name: " + departments[i].name);
        }
    }

    // Question 13: FOR - In thông tin tất cả các account ngoại trừ account thứ 2
    public static void question13(Account[] accounts) {
        System.out.println("\n--- Question 13 ---");
        for (int i = 0; i < accounts.length; i++) {
            if (i == 1) {
                continue;
            }
            String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
            System.out.println("Thông tin account thứ " + (i + 1) + " là:");
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println("Phòng ban: " + depName);
        }
    }

    // Question 14: FOR - In thông tin tất cả các account có id < 4
    public static void question14(Account[] accounts) {
        System.out.println("\n--- Question 14 ---");
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i].id < 4) {
                String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
                System.out.println("Thông tin account thứ " + (i + 1) + " (Id: " + accounts[i].id + ") là:");
                System.out.println("Email: " + accounts[i].email);
                System.out.println("Full name: " + accounts[i].fullName);
                System.out.println("Phòng ban: " + depName);
            }
        }
    }

    // Question 15: FOR - In ra các số chẵn nhỏ hơn hoặc bằng 20
    public static void question15() {
        System.out.println("\n--- Question 15 ---");
        for (int i = 0; i <= 20; i += 2) {
            System.out.print(i + (i < 20 ? " " : "\n"));
        }
    }

    // Question 16: WHILE kết hợp break, continue làm lại phần FOR 
    public static void question16(Account[] accounts, Department[] departments) {
        System.out.println("\n--- Question 16 (WHILE) ---");

        // Q16-10
        System.out.println("[Q16 - Làm lại Q10]");
        int i = 0;
        while (i < accounts.length) {
            String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
            System.out.println("Thông tin account thứ " + (i + 1) + " là:");
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println("Phòng ban: " + depName);
            i++;
        }

        System.out.println("[Q16 - Làm lại Q11]");
        i = 0;
        while (i < departments.length) {
            System.out.println("Thông tin department thứ " + (i + 1) + " là:");
            System.out.println("Id: " + departments[i].id);
            System.out.println("Name: " + departments[i].name);
            i++;
        }

        // Q16-12 (dùng break)
        System.out.println("[Q16 - Làm lại Q12]");
        i = 0;
        while (i < departments.length) {
            if (i >= 2) {
                break;
            }
            System.out.println("Thông tin department thứ " + (i + 1) + " là:");
            System.out.println("Id: " + departments[i].id);
            System.out.println("Name: " + departments[i].name);
            i++;
        }

        // Q16-13 (dùng continue)
        System.out.println("[Q16 - Làm lại Q13]");
        i = 0;
        while (i < accounts.length) {
            if (i == 1) {
                i++;
                continue;
            }
            String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
            System.out.println("Thông tin account thứ " + (i + 1) + " là:");
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println("Phòng ban: " + depName);
            i++;
        }

        // Q16-14 (dùng continue)
        System.out.println("[Q16 - Làm lại Q14]");
        i = 0;
        while (i < accounts.length) {
            if (accounts[i].id >= 4) {
                i++;
                continue;
            }
            String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
            System.out.println("Thông tin account thứ " + (i + 1) + " (Id: " + accounts[i].id + ") là:");
            System.out.println("Email: " + accounts[i].email);
            System.out.println("Full name: " + accounts[i].fullName);
            System.out.println("Phòng ban: " + depName);
            i++;
        }

        // Q16-15
        System.out.println("[Q16 - Làm lại Q15]");
        i = 0;
        while (i <= 20) {
            if (i % 2 != 0) {
                i++;
                continue;
            }
            System.out.print(i + (i < 20 ? " " : "\n"));
            i++;
        }
    }

    // Question 17: DO-WHILE kết hợp break, continue làm lại phần FOR (Q10 -> Q15)
    public static void question17(Account[] accounts, Department[] departments) {
        System.out.println("\n--- Question 17 (DO-WHILE) ---");

        // Q17-10
        System.out.println("[Q17 - Làm lại Q10]");
        if (accounts.length > 0) {
            int i = 0;
            do {
                String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
                System.out.println("Thông tin account thứ " + (i + 1) + " là:");
                System.out.println("Email: " + accounts[i].email);
                System.out.println("Full name: " + accounts[i].fullName);
                System.out.println("Phòng ban: " + depName);
                i++;
            } while (i < accounts.length);
        }

        // Q17-11
        System.out.println("[Q17 - Làm lại Q11]");
        if (departments.length > 0) {
            int i = 0;
            do {
                System.out.println("Thông tin department thứ " + (i + 1) + " là:");
                System.out.println("Id: " + departments[i].id);
                System.out.println("Name: " + departments[i].name);
                i++;
            } while (i < departments.length);
        }

        // Q17-12 (dùng break)
        System.out.println("[Q17 - Làm lại Q12]");
        if (departments.length > 0) {
            int i = 0;
            do {
                if (i >= 2) {
                    break;
                }
                System.out.println("Thông tin department thứ " + (i + 1) + " là:");
                System.out.println("Id: " + departments[i].id);
                System.out.println("Name: " + departments[i].name);
                i++;
            } while (i < departments.length);
        }

        // Q17-13 (dùng continue)
        System.out.println("[Q17 - Làm lại Q13]");
        if (accounts.length > 0) {
            int i = 0;
            do {
                if (i == 1) {
                    i++;
                    continue;
                }
                String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
                System.out.println("Thông tin account thứ " + (i + 1) + " là:");
                System.out.println("Email: " + accounts[i].email);
                System.out.println("Full name: " + accounts[i].fullName);
                System.out.println("Phòng ban: " + depName);
                i++;
            } while (i < accounts.length);
        }

        // Q17-14 (dùng continue)
        System.out.println("[Q17 - Làm lại Q14]");
        if (accounts.length > 0) {
            int i = 0;
            do {
                if (accounts[i].id >= 4) {
                    i++;
                    continue;
                }
                String depName = (accounts[i].department != null) ? accounts[i].department.name : "Chưa có phòng ban";
                System.out.println("Thông tin account thứ " + (i + 1) + " (Id: " + accounts[i].id + ") là:");
                System.out.println("Email: " + accounts[i].email);
                System.out.println("Full name: " + accounts[i].fullName);
                System.out.println("Phòng ban: " + depName);
                i++;
            } while (i < accounts.length);
        }

        // Q17-15
        System.out.println("[Q17 - Làm lại Q15]");
        int n = 0;
        do {
            if (n % 2 != 0) {
                n++;
                continue;
            }
            System.out.print(n + (n < 20 ? " " : "\n"));
            n++;
        } while (n <= 20);
    }
}
