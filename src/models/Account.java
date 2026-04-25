package models;

import java.util.ArrayList;
import java.util.List;

public class Account {
    private String username;
    private String password;
    private String phoneNumber;
    private int age;
    private double balance;
    private boolean isAdmin;
    private boolean isActive;

    private List<Transaction> transactions;

    public Account() {}

    public Account(String username, String password, String phoneNumber, int age) {
        this.username     = username;
        this.password     = password;
        this.phoneNumber  = phoneNumber;
        this.age          = age;
        this.balance      = 0.0;
        this.isAdmin      = false;
        this.isActive     = true;
        this.transactions = new ArrayList<>();
    }

    public Account(String username, String password, String phoneNumber, int age, boolean isAdmin) {
        this(username, password, phoneNumber, age);
        this.isAdmin = isAdmin;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public boolean isAdmin() {
        return isAdmin;
    }

    public void setAdmin(boolean admin) {
        isAdmin = admin;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public void addTransaction(Transaction transaction){
        this.transactions.add(transaction);
    }

    public List<Transaction> getTransactions(){
        return transactions;
    }

    @Override
    public String toString() {
        return """
                ╔══════════════════════════════╗
                  Account Details
                ╠══════════════════════════════╣
                  Username   : %s
                  Password   : %s
                  Phone      : %s
                  Age        : %d
                  Balance    : %.2f EGP
                  Status     : %s
                  Role       : %s
                ╚══════════════════════════════╝
                """.formatted(
                username,
                "*".repeat(password.length()),    // mask the password
                phoneNumber,
                age,
                balance,
                isActive ? "Active" : "Inactive",
                isAdmin ? "Admin" : "User"
        );
    }
}
