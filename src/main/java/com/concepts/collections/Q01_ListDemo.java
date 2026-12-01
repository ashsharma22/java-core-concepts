package com.concepts.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * Concept  : List (ArrayList) – basic operations
 * Rule     : Ordered, duplicates allowed, index-based
 * Scenario : Selenium findElements() returns a List<WebElement>
 *
 * Trick to remember : "Add, Get, Set, Remove, Size – plus Loop, Sort, Clear"
 */
public class Q01_ListDemo {

    public static void main(String[] args) {

        // 1️⃣ Create – interface on the left, class on the right
        List<String> browsers = new ArrayList<>();

        // 2️⃣ Add
        browsers.add("Chrome");
        browsers.add("Firefox");
        browsers.add("Edge");
        browsers.add("Chrome");                 // duplicate allowed ✅
        System.out.println(browsers);           // [Chrome, Firefox, Edge, Chrome]

        browsers.add(1, "Safari");              // add at index 1 → others shift right
        System.out.println(browsers);           // [Chrome, Safari, Firefox, Edge, Chrome]

        // 3️⃣ Get / Set
        System.out.println(browsers.get(2));    // Firefox
        browsers.set(3, "Opera");               // replace Edge with Opera
        System.out.println(browsers);           // [Chrome, Safari, Firefox, Opera, Chrome]

        // 4️⃣ Search
        System.out.println(browsers.contains("Firefox"));   // true
        System.out.println(browsers.indexOf("Chrome"));     // 0  (first match)
        System.out.println(browsers.lastIndexOf("Chrome")); // 4  (last match)
        System.out.println(browsers.size());                // 5

        // 5️⃣ Remove
        browsers.remove("Chrome");              // removes FIRST "Chrome" only
        System.out.println(browsers);           // [Safari, Firefox, Opera, Chrome]
        browsers.remove(0);                     // removes by index
        System.out.println(browsers);           // [Firefox, Opera, Chrome]

        // 6️⃣ Loop – 3 ways
        for (int i = 0; i < browsers.size(); i++) {      // for – when index is needed
            System.out.println(i + " → " + browsers.get(i));
        }
        for (String b : browsers) {                      // enhanced for – only values needed
            System.out.println(b);
        }
        browsers.forEach(b -> System.out.println(b));    // Java 8 forEach

        // 7️⃣ Safe remove while looping → use Iterator
        Iterator<String> it = browsers.iterator();
        while (it.hasNext()) {
            if (it.next().equals("Opera")) {
                it.remove();                    // ★ KEY LOGIC – list.remove() inside a for-each throws ConcurrentModificationException
            }
        }
        System.out.println(browsers);           // [Firefox, Chrome]

        // 8️⃣ Sort
        Collections.sort(browsers);             // alphabetical
        System.out.println(browsers);           // [Chrome, Firefox]

        // 9️⃣ Trap – remove(int) vs remove(Object) on an Integer list
        List<Integer> numbers = new ArrayList<>(List.of(10, 20, 30));
        numbers.remove(1);                      // removes INDEX 1 → [10, 30]
        numbers.remove(Integer.valueOf(10));    // removes VALUE 10 → [30]
        System.out.println(numbers);            // [30]

        // 🔟 Clear / isEmpty
        System.out.println(browsers.isEmpty()); // false
        browsers.clear();
        System.out.println(browsers.isEmpty()); // true
    }
}