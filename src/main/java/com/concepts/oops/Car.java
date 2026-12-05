package com.concepts.oops;

/**
 * Concept : Class – blueprint with variables (has), methods (does), constructor (born)
 *
 * Trick to remember : "Has – Does – Born"
 */
public class Car {

    // 1️⃣ Instance variables – every object gets its OWN copy
    String brand;
    String colour;
    int speed;

    // 2️⃣ Default constructor – no parameters
    Car() {
    }

    // 3️⃣ Parameterised constructor – set values at birth
    Car(String brand, String colour, int speed) {
        this.brand = brand;       // ★ KEY LOGIC – this.brand = object's variable, brand = parameter
        this.colour = colour;
        this.speed = speed;
    }

    // 4️⃣ Methods – behaviour
    void drive() {
        System.out.println(brand + " is driving at " + speed + " km/h");
    }

    void showDetails() {
        System.out.println(brand + " | " + colour + " | " + speed);
    }
}