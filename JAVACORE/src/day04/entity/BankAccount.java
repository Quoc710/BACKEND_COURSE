package day04.entity;

public class BankAccount {
    private String id;
    private String name;
    private int balance;

    public BankAccount(String id, String name, int balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public int credit(int amount) {
        if (amount > 0) {
            balance += amount;
        }
        return balance;
    }

    public int debit(int amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Số dư không đủ để trừ " + amount);
        }
        return balance;
    }

    public int transferTo(BankAccount account, int amount) {
        if (amount > 0 && amount <= balance) {
            this.balance -= amount;
            account.balance += amount;
        } else {
            System.out.println("Chuyển tiền thất bại: số dư không đủ!");
        }
        return balance;
    }

    @Override
    public String toString() {
        return "BankAccount[id='" + id + "', name='" + name + "', balance=" + balance + "]";
    }
}

