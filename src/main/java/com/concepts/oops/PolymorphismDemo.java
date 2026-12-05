package com.concepts.oops;

/**
 * Concept  : Polymorphism – overloading (compile-time) and overriding (runtime)
 * Scenario : WebDriver driver = new ChromeDriver();  driver.get() works for any browser
 *
 * Trick to remember : "Reference decides WHAT you can call, Object decides WHICH version runs"
 */
public class PolymorphismDemo {

    public static void main(String[] args) {

        // ========== 1️⃣ Overloading – compiler picks by parameters ==========
        Calculator calc = new Calculator();
        System.out.println(calc.add(2, 3));               // 5
        System.out.println(calc.add(2, 3, 4));            // 9
        System.out.println(calc.add(2.5, 3.5));           // 6.0
        System.out.println(calc.add("Hello ", "World"));  // Hello World
        System.out.println(calc.add(2, 3.5));             // 5.5 – int 2 widened to double

        // ========== 2️⃣ Overriding – JVM picks by OBJECT at runtime ==========
        Payment p = new CardPayment();      // ★ KEY LOGIC – parent reference, child object (upcasting)
        p.pay(500);                         // Paid Rs.500.0 by Card   ← child's version runs

        p = new UpiPayment();               // same reference, different object
        p.pay(300);                         // Paid Rs.300.0 by UPI

        // ========== 3️⃣ One loop, many forms ==========
        Payment[] payments = { new Payment(), new CardPayment(), new UpiPayment() };
        for (Payment pay : payments) {
            pay.pay(100);
        }
        // Paying Rs.100.0
        // Paid Rs.100.0 by Card
        // Paid Rs.100.0 by UPI

        // ========== 4️⃣ Reference decides what you can CALL ==========
        Payment ref = new CardPayment();
        // ref.saveCard();                  // ❌ compile error – Payment reference doesn't know saveCard()
        if (ref instanceof CardPayment) {
            ((CardPayment) ref).saveCard(); // Card saved   ← downcast, then call
        }
    }
}