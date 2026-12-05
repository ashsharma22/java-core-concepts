package com.concepts.oops;

/**
 * Concept : Encapsulation – private data + public methods with validation
 *
 * Trick to remember : "Data Private, Methods Public"
 */
public class BankAccount {

    // 1️⃣ Data hidden – cannot be touched from outside
    private String accountHolder;
    private double balance;

    // 2️⃣ Constructor
    public BankAccount(String accountHolder, double openingBalance) {
        this.accountHolder = accountHolder;
        this.balance = openingBalance > 0 ? openingBalance : 0;   // no negative opening balance
    }

    // 3️⃣ Getters – read access
    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    // 4️⃣ Setter with validation – controlled write access
    public void setAccountHolder(String accountHolder) {
        if (accountHolder == null || accountHolder.isBlank()) {
            System.out.println("Name cannot be empty");
            return;
        }
        this.accountHolder = accountHolder;
    }

    // 5️⃣ No setBalance() – balance changes ONLY via deposit / withdraw  ★ KEY LOGIC
    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance");
            return;
        }
        balance -= amount;
    }
}