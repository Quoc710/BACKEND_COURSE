package entity;

import java.time.LocalDateTime;

public class Group {
    public int id;
    public String name;
    public Account creator;
    public LocalDateTime createDate;
    public Account[] accounts;

    public Group() {
        this.accounts = new Account[0];
    }

    public Group(int id, String name, Account creator, LocalDateTime createDate) {
        this.id = id;
        this.name = name;
        this.creator = creator;
        this.createDate = createDate;
        this.accounts = new Account[0];
    }

    @Override
    public String toString() {
        return "Group{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", creator=" + (creator != null ? creator.userName : "null") +
                ", createDate=" + createDate +
                '}';
    }
}
