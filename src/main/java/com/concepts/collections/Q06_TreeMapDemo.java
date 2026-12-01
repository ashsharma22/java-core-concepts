package com.concepts.collections;

import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;

/**
 * Concept  : TreeMap – key → value pairs, SORTED by key
 * Inside   : Red-Black tree (self-balancing) → get/put O(log n)
 * Rule     : No null key (can't compare null), null values allowed
 * Scenario : Sorted reports, grade ranges, word count in alphabetical order
 *
 * Trick to remember : "Tree keeps it Tidy – always sorted by KEY"
 */
public class Q06_TreeMapDemo {

    public static void main(String[] args) {

        // 1️⃣ Create and put – keys sorted automatically
        Map<String, Integer> salary = new TreeMap<>();
        salary.put("Ravi", 50000);
        salary.put("Amit", 70000);
        salary.put("Zoya", 60000);
        salary.put("Kiran", 55000);
        System.out.println(salary);            // {Amit=70000, Kiran=55000, Ravi=50000, Zoya=60000} ✅ A→Z

        // 2️⃣ null rules
        salary.put("Temp", null);              // ✅ null VALUE allowed
        // salary.put(null, 1000);             // ❌ NullPointerException – null KEY not allowed
        salary.remove("Temp");

        // 3️⃣ Reverse order – pass a Comparator
        Map<String, Integer> reverse = new TreeMap<>(Comparator.reverseOrder());
        reverse.putAll(salary);
        System.out.println(reverse);           // {Zoya=60000, Ravi=50000, Kiran=55000, Amit=70000} Z→A

        // 4️⃣ Navigation methods – need TreeMap type (not Map)
        TreeMap<Integer, String> grades = new TreeMap<>();
        grades.put(40, "D");
        grades.put(60, "C");
        grades.put(75, "B");
        grades.put(90, "A");

        System.out.println(grades.firstKey());     // 40  (smallest)
        System.out.println(grades.lastKey());      // 90  (largest)

        System.out.println(grades.floorKey(82));   // 75  (≤ 82, closest)
        System.out.println(grades.ceilingKey(61)); // 75  (≥ 61, closest)
        System.out.println(grades.lowerKey(75));   // 60  (strictly <)
        System.out.println(grades.higherKey(75));  // 90  (strictly >)

        // ★ Real use – grade for 82 marks
        System.out.println(grades.floorEntry(82).getValue());   // B  ★ KEY LOGIC – highest slab ≤ marks

        // 5️⃣ Range views
        System.out.println(grades.headMap(75));       // {40=D, 60=C}        keys < 75
        System.out.println(grades.tailMap(75));       // {75=B, 90=A}        keys ≥ 75
        System.out.println(grades.subMap(60, 90));    // {60=C, 75=B}        60 ≤ key < 90
        System.out.println(grades.descendingMap());   // {90=A, 75=B, 60=C, 40=D}

        // 6️⃣ Remove the first entry
        System.out.println(grades.pollFirstEntry());  // 40=D  (removed)
        System.out.println(grades);                   // {60=C, 75=B, 90=A}

        // 7️⃣ Word count in alphabetical order  ★ common program
        String sentence = "test login test logout login test";
        Map<String, Integer> wordCount = new TreeMap<>();
        for (String w : sentence.split(" ")) {
            wordCount.put(w, wordCount.getOrDefault(w, 0) + 1);
        }
        System.out.println(wordCount);         // {login=2, logout=1, test=3} – sorted A→Z
    }
}