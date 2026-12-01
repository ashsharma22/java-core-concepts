package com.concepts.collections;

import java.util.HashMap;
import java.util.Map;

/**
 * Concept  : HashMap – key → value pairs, keys unique, NO order
 * Rule     : 1 null key, many null values, not thread-safe, O(1) get/put
 * Scenario : Test data, config, API headers, counting frequency
 *
 * Trick to remember : "Put, Get, Contains, Remove – loop with entrySet"
 */
public class Q05_HashMapDemo {

    public static void main(String[] args) {

        // 1️⃣ Create and put
        Map<String, String> testData = new HashMap<>();
        testData.put("username", "ashwani");
        testData.put("password", "Test@123");
        testData.put("browser", "chrome");
        testData.put("env", "qa");
        System.out.println(testData);          // {username=ashwani, password=Test@123, ...} – order NOT guaranteed

        // 2️⃣ Same key again → value REPLACED (keys are unique)
        String old = testData.put("browser", "firefox");
        System.out.println(old);               // chrome  (put returns the old value)
        System.out.println(testData.get("browser"));   // firefox

        // 3️⃣ Get – missing key gives null
        System.out.println(testData.get("username"));  // ashwani
        System.out.println(testData.get("url"));       // null
        System.out.println(testData.getOrDefault("url", "https://qa.app.com")); // https://qa.app.com

        // 4️⃣ Contains
        System.out.println(testData.containsKey("env"));        // true ⚡ O(1)
        System.out.println(testData.containsValue("firefox"));  // true (slower – checks every value)

        // 5️⃣ putIfAbsent – add only if key is missing
        testData.putIfAbsent("env", "prod");   // env exists → NOT changed
        testData.putIfAbsent("timeout", "30"); // timeout missing → added
        System.out.println(testData.get("env"));       // qa

        // 6️⃣ null – 1 null key, many null values
        testData.put(null, "nullKey");
        testData.put("remarks", null);
        System.out.println(testData.get(null));        // nullKey
        testData.remove(null);
        testData.remove("remarks");

        // 7️⃣ Remove / size
        testData.remove("password");
        System.out.println(testData.size());   // 4  (username, browser, env, timeout)

        // 8️⃣ Loop – 3 ways
        for (Map.Entry<String, String> entry : testData.entrySet()) {   // ★ KEY LOGIC – key + value together (best)
            System.out.println(entry.getKey() + " = " + entry.getValue());
        }
        for (String key : testData.keySet()) {         // only keys
            System.out.println(key);
        }
        for (String value : testData.values()) {       // only values
            System.out.println(value);
        }
        testData.forEach((k, v) -> System.out.println(k + " → " + v));   // Java 8

        // 9️⃣ Count character frequency  ★ most asked program
        String word = "selenium";
        Map<Character, Integer> freq = new HashMap<>();
        for (char c : word.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);  // ★ KEY LOGIC – old count (or 0) + 1
        }
        System.out.println(freq);              // {s=1, e=2, l=1, n=1, i=1, u=1, m=1} – any order

        // 🔟 Clear / isEmpty
        testData.clear();
        System.out.println(testData.isEmpty()); // true
    }
}