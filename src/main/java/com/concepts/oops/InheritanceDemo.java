package com.concepts.oops;

/**
 * Concept  : Inheritance – single, multilevel, hierarchical
 * Scenario : LoginTest extends BaseTest – driver setup / teardown written once
 *
 * Trick to remember : "Child gets Parent's property – IS-A"
 */
public class InheritanceDemo {

    public static void main(String[] args) {

        // 1️⃣ Single – Employee → Manager
        Manager m = new Manager("Ravi", 90000, 5);
        // Employee constructor        ← parent runs FIRST
        // Manager constructor
        m.work();                   // Ravi is working                          (inherited ✅)
        m.conductMeeting();         // Ravi is conducting a meeting with 5 people (own)
        m.showDetails();            // Ravi | 90000.0
        // Team size: 5

        // 2️⃣ Multilevel – Employee → Manager → Director
        Director d = new Director("Anita", 200000, 40);
        // Employee constructor
        // Manager constructor
        // Director constructor        ← top to bottom
        d.work();                   // Anita is working                           (from Employee)
        d.conductMeeting();         // Anita is conducting a meeting with 40 people (from Manager)
        d.approveBudget();          // Anita approved the budget                  (own)

        // 3️⃣ Hierarchical – Employee → Developer
        Developer dev = new Developer("Kiran", 70000);
        // Employee constructor
        // Developer constructor
        dev.work();                 // Kiran is working
        dev.writeCode();            // Kiran is writing code
        // dev.conductMeeting();    // ❌ compile error – Developer is a sibling, not a child of Manager

        // 4️⃣ IS-A check
        System.out.println(d instanceof Manager);    // true
        System.out.println(d instanceof Employee);   // true
        System.out.println(dev instanceof Employee); // true
    }
}