package entity;

import java.time.LocalDateTime;

public class GroupAccount {
    public Group group;
    public Account account;
    public LocalDateTime joinDate;

    public GroupAccount() {
    }

    public GroupAccount(Group group, Account account, LocalDateTime joinDate) {
        this.group = group;
        this.account = account;
        this.joinDate = joinDate;
    }

    @Override
    public String toString() {
        return "GroupAccount{" +
                "group=" + (group != null ? group.name : "null") +
                ", account=" + (account != null ? account.userName : "null") +
                ", joinDate=" + joinDate +
                '}';
    }
}
