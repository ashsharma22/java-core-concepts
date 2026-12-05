package com.concepts.oops;

/**
 * Concept  : Object – real instance of a class, created with new
 * Scenario : WebDriver driver = new ChromeDriver();  LoginPage page = new LoginPage(driver);
 *
 * Trick to remember : "Class is the Cookie-cutter, Object is the Cookie"
 *                     "Reference is the Remote, Object is the TV"
 */
public class ClassObjectDemo {

    public static void main(String[] args) {

        // 1️⃣ Create objects with the parameterised constructor
        Car c1 = new Car("Swift", "Red", 80);      // ★ KEY LOGIC – new creates the object in heap
        Car c2 = new Car("Creta", "White", 100);

        c1.drive();                     // Swift is driving at 80 km/h
        c2.showDetails();               // Creta | White | 100

        // 2️⃣ Each object has its own copy of variables
        c1.speed = 90;
        System.out.println(c1.speed);   // 90
        System.out.println(c2.speed);   // 100 – c2 not affected

        // 3️⃣ Default constructor – default values
        Car c3 = new Car();
        c3.showDetails();               // null | null | 0   (String → null, int → 0)
        c3.brand = "Nexon";
        c3.colour = "Blue";
        c3.speed = 60;
        c3.showDetails();               // Nexon | Blue | 60

        // 4️⃣ Copy the reference – NOT a new object
        Car c4 = c1;                    // c4 points to the SAME object as c1
        c4.speed = 120;
        System.out.println(c1.speed);   // 120 – c1 changed too

        System.out.println(c1 == c4);   // true  (same object)
        System.out.println(c1 == c2);   // false (different objects)
    }
}