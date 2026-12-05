package com.concepts.oops;

/**
 * Concept : Single inheritance – Manager IS-A Employee
 */
public class Manager extends Employee {

    private int teamSize;       // Manager's own variable

    public Manager(String name, double salary, int teamSize) {
        super(name, salary);    // ★ KEY LOGIC – call parent constructor FIRST
        this.teamSize = teamSize;
        System.out.println("Manager constructor");
    }

    public void conductMeeting() {          // Manager's own method
        System.out.println(name + " is conducting a meeting with " + teamSize + " people");
    }

    @Override
    public void showDetails() {
        super.showDetails();                // reuse parent's method
        System.out.println("Team size: " + teamSize);   // then add more
    }
}