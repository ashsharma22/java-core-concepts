package com.concepts.collections;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Concept  : LinkedHashMap – key → value pairs + INSERTION ORDER kept
 * Inside   : HashMap + a doubly linked list that remembers the order
 * Scenario : Ordered test data / headers, first non-repeating character, LRU cache
 *
 * Trick to remember : "Linked keeps the Line – same as HashMap, but in order"
 */
public class Q05_LinkedHashMapDemo {

    public static void main(String[] args) {

        // 1️⃣ Create and put – order kept
        Map<String, Integer> marks = new LinkedHashMap<>();
        marks.put("Maths", 90);
        marks.put("Science", 85);
        marks.put("English", 78);
        System.out.println(marks);             // {Maths=90, Science=85, English=78} ✅ same order

        // 2️⃣ Overwrite a key – value changes, POSITION stays
        marks.put("Science", 95);
        System.out.println(marks);             // {Maths=90, Science=95, English=78}

        // 3️⃣ Remove and put again – goes to the END
        marks.remove("Maths");
        marks.put("Maths", 88);
        System.out.println(marks);             // {Science=95, English=78, Maths=88}

        // 4️⃣ Loop – always in insertion order
        for (Map.Entry<String, Integer> e : marks.entrySet()) {
            System.out.println(e.getKey() + " = " + e.getValue());
        }

        // 5️⃣ First non-repeating character  ★ most asked program
        String word = "swiss";
        Map<Character, Integer> freq = new LinkedHashMap<>();   // ★ KEY LOGIC – order needed to find the FIRST
        for (char c : word.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }
        System.out.println(freq);              // {s=3, w=1, i=1}
        for (Map.Entry<Character, Integer> e : freq.entrySet()) {
            if (e.getValue() == 1) {
                System.out.println("First non-repeating: " + e.getKey());   // w
                break;
            }
        }

        // 6️⃣ Access order – recently USED goes to the end
        Map<String, String> pages = new LinkedHashMap<>(16, 0.75f, true);   // true = access order
        pages.put("Home", "/home");
        pages.put("Search", "/search");
        pages.put("Cart", "/cart");
        pages.get("Home");                     // Home was used → moves to the end
        System.out.println(pages.keySet());    // [Search, Cart, Home]

        // 7️⃣ LRU cache (size 3) – oldest unused entry removed automatically
        Map<String, String> cache = new LinkedHashMap<>(16, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
                return size() > 3;             // ★ KEY LOGIC – more than 3 → drop the least recently used
            }
        };
        cache.put("p1", "Home");
        cache.put("p2", "Search");
        cache.put("p3", "Cart");
        cache.get("p1");                       // p1 used → order: p2, p3, p1
        cache.put("p4", "Payment");            // size 4 → p2 (least recently used) removed
        System.out.println(cache.keySet());    // [p3, p1, p4]
    }
}