package day04.entity;

import java.time.LocalDateTime;
import java.util.Arrays;

public class Group {
    private int id;
    private String name;
    private Account creator;
    private Account[] accounts;
    private LocalDateTime createDate;

    public Group() {
    }

    public Group(String groupName, Account creator, Account[] accounts, LocalDateTime createDate) {
        this.name = groupName;
        this.creator = creator;
        this.accounts = accounts;
        this.createDate = createDate;
    }

    public Group(String groupName, Account creator, String[] usernames, LocalDateTime createDate) {
        this.name = groupName;
        this.creator = creator;
        this.createDate = createDate;
        if (usernames != null) {
            this.accounts = new Account[usernames.length];
            for (int i = 0; i < usernames.length; i++) {
                this.accounts[i] = new Account(usernames[i]);
            }
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Account getCreator() {
        return creator;
    }

    public void setCreator(Account creator) {
        this.creator = creator;
    }

    public Account[] getAccounts() {
        return accounts;
    }

    public void setAccounts(Account[] accounts) {
        this.accounts = accounts;
    }

    public LocalDateTime getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDateTime createDate) {
        this.createDate = createDate;
    }

    @Override
    public String toString() {
        return "Group{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", creator=" + (creator != null ? creator.getUserName() : "null") +
                ", accounts=" + Arrays.toString(accounts) +
                ", createDate=" + createDate +
                '}';
    }
}

