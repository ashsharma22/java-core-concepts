package com.concepts.oops;

public class UpiPayment extends Payment {

    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " by UPI");
    }
}