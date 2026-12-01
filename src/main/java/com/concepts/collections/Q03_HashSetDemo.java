package com.concepts.collections;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Concept  : HashSet – unique values, NO order, fastest Set
 * Inside   : Uses a HashMap – element stored as KEY, value is a dummy object
 * Scenario : Remove duplicate values, check uniqueness (e.g. window handles, links)
 *
 * Trick to remember : "Hash is Haphazard – unique, unordered, 1 null"
 */
public class Q03_HashSetDemo {

    public static void main(String[] args) {

        // 1️⃣ Create
        Set<String> browsers = new HashSet<>();

        // 2️⃣ Add – returns true if added, false if duplicate
        System.out.println(browsers.add("Chrome"));   // true
        browsers.add("Firefox");
        browsers.add("Edge");
        System.out.println(browsers.add("Chrome"));   // false ❌ duplicate ignored
        System.out.println(browsers);                 // [Chrome, Firefox, Edge] – order NOT guaranteed

        // 3️⃣ null – only one allowed
        browsers.add(null);                           // true
        System.out.println(browsers.add(null));       // false – second null ignored
        System.out.println(browsers.size());          // 4  (Chrome, Firefox, Edge, null)

        // 4️⃣ Search / Remove
        System.out.println(browsers.contains("Edge")); // true ⚡ O(1)
        browsers.remove("Edge");                       // remove by value (no index in Set)
        browsers.remove(null);
        System.out.println(browsers);                  // [Chrome, Firefox] – any order

        // 5️⃣ Loop – no get(index) in Set, so for-each or Iterator
        for (String b : browsers) {
            System.out.println(b);
        }

        // 6️⃣ Remove duplicates from a List  ★ most asked use
        List<Integer> withDuplicates = List.of(10, 20, 10, 30, 20);
        Set<Integer> unique = new HashSet<>(withDuplicates);   // ★ KEY LOGIC – Set keeps only unique values
        System.out.println(unique);                    // [10, 20, 30] – any order

        // 7️⃣ Set operations – union, intersection, difference
        Set<Integer> a = new HashSet<>(List.of(1, 2, 3, 4));
        Set<Integer> b = new HashSet<>(List.of(3, 4, 5));

        Set<Integer> union = new HashSet<>(a);
        union.addAll(b);                               // all from both
        System.out.println(union);                     // [1, 2, 3, 4, 5]

        Set<Integer> common = new HashSet<>(a);
        common.retainAll(b);                           // keep only common
        System.out.println(common);                    // [3, 4]

        Set<Integer> onlyInA = new HashSet<>(a);
        onlyInA.removeAll(b);                          // remove b's values from a
        System.out.println(onlyInA);                   // [1, 2]

        // 8️⃣ Clear / isEmpty
        browsers.clear();
        System.out.println(browsers.isEmpty());        // true
    }
}