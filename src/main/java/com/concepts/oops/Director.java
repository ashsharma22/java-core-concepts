package com.concepts.oops;

/**
 * Concept : Multilevel inheritance – Director → Manager → Employee
 */
public class Director extends Manager {

    public Director(String name, double salary, int teamSize) {
        super(name, salary, teamSize);      // calls Manager → which calls Employee
        System.out.println("Director constructor");
    }

    public void approveBudget() {
        System.out.println(name + " approved the budget");
    }
}