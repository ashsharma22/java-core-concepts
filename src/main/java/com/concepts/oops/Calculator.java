package com.concepts.oops;

/**
 * Concept : Method overloading – same name, different parameters (compile-time polymorphism)
 *
 * Trick to remember : "Same name, different Load"
 */
public class Calculator {

    public int add(int a, int b) {                 // 2 ints
        return a + b;
    }

    public int add(int a, int b, int c) {          // 3 ints – different NUMBER
        return a + b + c;
    }

    public double add(double a, double b) {        // 2 doubles – different TYPE
        return a + b;
    }

    public String add(String a, String b) {        // 2 Strings – different TYPE
        return a + b;
    }

    // ❌ NOT allowed – only return type differs, parameters same as add(int, int)
    // public long add(int a, int b) { return a + b; }
}