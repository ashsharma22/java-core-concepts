package com.concepts.enums;

/**
 * Part 2. Enum with fields, constructor and methods
 *
 * Problem  : Each constant must carry its own data (environment → base URL),
 *            and we must pick the constant from config text safely (any case, default if missing).
 * Scenario : Framework config – run tests with -Denv=qa / -Denv=prod.
 * Input    : -Denv=prod   Output: PROD -> https://www.myapp.com
 *
 * Logic:
 *   1. Pass data in brackets after each constant: QA("https://qa.myapp.com").
 *   2. Store it in a private final field through the constructor (constructor is always private).
 *   3. Expose it with a getter.
 *   4. Write a static from(String) – loop values(), match with equalsIgnoreCase, default when null/empty.
 * Key line : if (e.name().equalsIgnoreCase(name.trim())) return e;
 *
 * Trick to remember : "Data in brackets, field keeps it, getter gives it"
 *   data in brackets → QA("https://qa.myapp.com")
 *   field keeps it   → private final String baseUrl;
 *   getter gives it  → env.getBaseUrl()
 */
public class EnumWithFields {

    enum Environment {
        DEV("https://dev.myapp.com"),
        QA("https://qa.myapp.com"),
        PROD("https://www.myapp.com");     // ; is required when the enum has more than constants

        private final String baseUrl;      // final – value never changes after creation

        Environment(String baseUrl) {      // 🔒 implicitly private – 'new Environment()' is not allowed
            this.baseUrl = baseUrl;        // runs once per constant when the enum class loads
        }

        public String getBaseUrl() {
            return baseUrl;
        }

        // 🔁 Safe lookup – valueOf("qa") would throw, this accepts any case
        public static Environment from(String name) {
            if (name == null || name.trim().isEmpty()) {
                return QA;                 // default when -Denv is not passed
            }
            for (Environment e : values()) {   // enhanced for – only the constant is needed, not the index
                if (e.name().equalsIgnoreCase(name.trim())) {   // ★ KEY LOGIC – case-insensitive match
                    return e;
                }
            }
            throw new IllegalArgumentException("Unknown env: " + name);
        }
    }

    public static void main(String[] args) {

        // Read from command line: -Denv=prod   (IntelliJ: Run → Edit Configurations → VM options)
        Environment env = Environment.from(System.getProperty("env"));
        System.out.println(env + " -> " + env.getBaseUrl());       // QA -> https://qa.myapp.com  (no -Denv)

        System.out.println(Environment.from("prod").getBaseUrl()); // https://www.myapp.com
        System.out.println(Environment.from(" Dev ").getBaseUrl());// https://dev.myapp.com

        try {
            Environment.from("uat");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());        // Error: Unknown env: uat
        }
    }
}