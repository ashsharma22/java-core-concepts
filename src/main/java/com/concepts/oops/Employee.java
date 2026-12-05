package com.concepts.oops;

/**
 * Concept : Inheritance – PARENT class
 */
public class Employee {

    protected String name;      // protected → visible to child classes
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
        System.out.println("Employee constructor");
    }

    public void work() {
        System.out.println(name + " is working");
    }

    public void showDetails() {
        System.out.println(name + " | " + salary);
    }
}