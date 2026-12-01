package com.concepts.collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Concept  : LinkedHashSet – unique values + INSERTION ORDER kept
 * Inside   : HashSet + a doubly linked list that remembers the add order
 * Scenario : Remove duplicate dropdown values but keep the UI order
 *
 * Trick to remember : "Linked keeps the Line – unique, in the order you added"
 */
public class Q04_LinkedHashSetDemo {

    public static void main(String[] args) {

        // 1️⃣ Create and add – order is kept
        Set<String> steps = new LinkedHashSet<>();
        steps.add("Login");
        steps.add("Search");
        steps.add("AddToCart");
        steps.add("Payment");
        System.out.println(steps);                    // [Login, Search, AddToCart, Payment] ✅ same order

        // 2️⃣ Duplicate – ignored, position NOT changed
        System.out.println(steps.add("Search"));      // false
        System.out.println(steps);                    // [Login, Search, AddToCart, Payment]

        // 3️⃣ Remove and add again – goes to the END
        steps.remove("Search");
        steps.add("Search");
        System.out.println(steps);                    // [Login, AddToCart, Payment, Search]

        // 4️⃣ null – one allowed
        steps.add(null);
        System.out.println(steps);                    // [Login, AddToCart, Payment, Search, null]
        steps.remove(null);

        // 5️⃣ Search / size / loop
        System.out.println(steps.contains("Payment")); // true ⚡ O(1)
        System.out.println(steps.size());              // 4
        for (String s : steps) {                       // loops in insertion order
            System.out.println(s);
        }

        // 6️⃣ Remove duplicates from a List, KEEP order  ★ most asked use
        List<String> dropdown = List.of("Delhi", "Mumbai", "Delhi", "Bengaluru", "Mumbai");
        Set<String> uniqueCities = new LinkedHashSet<>(dropdown);   // ★ KEY LOGIC – unique + original order
        System.out.println(uniqueCities);              // [Delhi, Mumbai, Bengaluru]

        // 7️⃣ Compare with HashSet – order is lost
        Set<String> hashCities = new HashSet<>(dropdown);
        System.out.println(hashCities);                // [Delhi, Mumbai, Bengaluru] in ANY order

        // 8️⃣ Check if the dropdown has duplicates
        boolean hasDuplicates = dropdown.size() != uniqueCities.size();
        System.out.println(hasDuplicates);             // true (5 vs 3)

        // 9️⃣ Back to a List – when you need get(index)
        List<String> cityList = new ArrayList<>(uniqueCities);
        System.out.println(cityList.get(0));           // Delhi
    }
}