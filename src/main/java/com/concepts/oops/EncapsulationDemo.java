package com.concepts.oops;

/**
 * Concept  : Encapsulation – access data only through public methods
 * Scenario : POM – locators private, only action methods like login() public
 *
 * Trick to remember : "No direct touch, only through the counter"
 */
public class EncapsulationDemo {

    public static void main(String[] args) {

        BankAccount acc = new BankAccount("Ashwani", 1000);

        // acc.balance = -5000;                 // ❌ compile error – balance is private

        // 1️⃣ Read through getter
        System.out.println(acc.getBalance());   // 1000.0

        // 2️⃣ Valid and invalid deposit
        acc.deposit(500);
        System.out.println(acc.getBalance());   // 1500.0
        acc.deposit(-200);                      // Invalid deposit amount
        System.out.println(acc.getBalance());   // 1500.0 – unchanged ✅

        // 3️⃣ Valid and invalid withdraw
        acc.withdraw(2000);                     // Insufficient balance
        acc.withdraw(300);
        System.out.println(acc.getBalance());   // 1200.0

        // 4️⃣ Setter validation
        acc.setAccountHolder("");               // Name cannot be empty
        System.out.println(acc.getAccountHolder());   // Ashwani – unchanged ✅
        acc.setAccountHolder("Ashwani Sharma");
        System.out.println(acc.getAccountHolder());   // Ashwani Sharma
    }
}