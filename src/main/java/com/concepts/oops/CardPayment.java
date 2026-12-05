package com.concepts.oops;

/**
 * Concept : Method overriding – same signature, child's own behaviour
 */
public class CardPayment extends Payment {

    @Override                                       // compiler checks it really overrides
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " by Card");
    }

    public void saveCard() {                        // CardPayment's own method
        System.out.println("Card saved");
    }
}