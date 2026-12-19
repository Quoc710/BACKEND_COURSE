package entity;

import java.time.LocalDateTime;

public class Account {
    public int id;
    public String email;
    public String userName;
    public String fullName;
    public Department department;
    public Position position;
    public LocalDateTime createDate;
    public Group[] groups;

    public Account() {
        this.groups = new Group[0];
    }

    public Account(int id, String email, String userName, String fullName,
                   Department department, Position position, LocalDateTime createDate) {
        this.id = id;
        this.email = email;
        this.userName = userName;
        this.fullName = fullName;
        this.department = department;
        this.position = position;
        this.createDate = createDate;
        this.groups = new Group[0];
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", userName='" + userName + '\'' +
                ", fullName='" + fullName + '\'' +
                ", department=" + (department != null ? department.name : "null") +
                ", position=" + (position != null ? position.name : "null") +
                ", createDate=" + createDate +
                '}';
    }
}
