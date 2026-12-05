package com.concepts.oops;

/**
 * Concept : Hierarchical inheritance – Developer and Manager share parent Employee
 */
public class Developer extends Employee {

    public Developer(String name, double salary) {
        super(name, salary);
        System.out.println("Developer constructor");
    }

    public void writeCode() {
        System.out.println(name + " is writing code");
    }
}