package com.concepts.enums;

/**
 * Part 1. Enum basics
 *
 * Problem  : Represent a FIXED set of constants (days of the week) in a type-safe way,
 *            instead of String / int constants that accept any wrong value.
 * Scenario : Test status (PASS / FAIL / SKIP), days, priority levels.
 * Input    : "FRI"   Output: FRI is a Weekday
 *
 * Logic:
 *   1. enum = special class with a fixed list of objects. Each constant is public static final.
 *   2. Built-in methods: values(), valueOf(), name(), ordinal(), compareTo().
 *   3. Compare with == (only one object per constant); use in switch with plain names (SAT, not Day.SAT).
 * Key line : Day today = Day.valueOf("FRI");
 *
 * Trick to remember : "Values list, valueOf finds, ordinal counts"
 *   values list    → Day.values()       // all constants, in declared order
 *   valueOf finds  → Day.valueOf("FRI") // String → enum, case-sensitive
 *   ordinal counts → Day.FRI.ordinal()  // position, starts at 0
 */
public class EnumBasics {

    enum Day { MON, TUE, WED, THU, FRI, SAT, SUN }

    // 🔀 switch on enum – inside case write SAT, not Day.SAT
    static String dayType(Day day) {
        switch (day) {
            case SAT:
            case SUN:
                return "Weekend";
            default:
                return "Weekday";
        }
    }

    public static void main(String[] args) {

        // values() → array of all constants; enhanced for – only the constant is needed, not the index
        for (Day d : Day.values()) {
            System.out.print(d.name() + "(" + d.ordinal() + ") ");
        }
        System.out.println();                                   // MON(0) TUE(1) WED(2) THU(3) FRI(4) SAT(5) SUN(6)

        Day today = Day.valueOf("FRI");                         // ★ KEY LOGIC – String → enum
        System.out.println(today + " is a " + dayType(today));  // FRI is a Weekday

        System.out.println(Day.SAT.compareTo(Day.MON));         // 5  (5 - 0, ordinal difference)
        System.out.println(today == Day.FRI);                   // true – one object per constant, so == is safe

        // ⚠️ valueOf() is case-sensitive – wrong name throws IllegalArgumentException
        try {
            Day.valueOf("mon");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            // Error: No enum constant com.concepts.enums.EnumBasics.Day.mon
        }
    }
}