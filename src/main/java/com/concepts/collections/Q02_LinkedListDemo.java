package com.concepts.collections;

import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Concept  : LinkedList – doubly linked nodes (prev ↔ data ↔ next)
 * Rule     : Fast add / remove at the START and END. Slow get by index
 * Scenario : Test steps list, a queue of tests to run, browser back history (stack)
 *
 * Trick to remember : "LinkedList wears 3 hats – List, Queue, Stack"
 */
public class Q02_LinkedListDemo {

    public static void main(String[] args) {

        // ========== 1️⃣ As a LIST – First / Last methods ==========
        LinkedList<String> steps = new LinkedList<>();   // LinkedList type → to see addFirst / getFirst

        steps.add("Login");
        steps.addFirst("Open URL");            // ⚡ add at the start
        steps.addLast("Search");               // ⚡ add at the end
        steps.add(2, "Verify Home");           // add at an index (works, but walks the nodes)
        System.out.println(steps);             // [Open URL, Login, Verify Home, Search]

        System.out.println(steps.getFirst());  // Open URL
        System.out.println(steps.getLast());   // Search

        steps.removeFirst();                   // ⚡ removes Open URL
        steps.removeLast();                    // ⚡ removes Search
        System.out.println(steps);             // [Login, Verify Home]

        // ========== 2️⃣ As a QUEUE – FIFO (first in, first out) ==========
        Queue<String> testQueue = new LinkedList<>();

        testQueue.offer("Test1");              // add at the end
        testQueue.offer("Test2");
        testQueue.offer("Test3");
        System.out.println(testQueue);         // [Test1, Test2, Test3]

        System.out.println(testQueue.peek());  // Test1 → only LOOK, not removed
        System.out.println(testQueue.poll());  // Test1 → take out from the front
        System.out.println(testQueue);         // [Test2, Test3]

        // ========== 3️⃣ As a STACK – LIFO (last in, first out) ==========
        Deque<String> history = new LinkedList<>();

        history.push("HomePage");              // push → adds at the FRONT
        history.push("SearchPage");
        history.push("ProductPage");
        System.out.println(history);           // [ProductPage, SearchPage, HomePage]

        System.out.println(history.peek());    // ProductPage → current page
        System.out.println(history.pop());     // ProductPage → browser "Back"
        System.out.println(history);           // [SearchPage, HomePage]

        // ========== 4️⃣ Empty list – safe vs unsafe ==========
        LinkedList<String> empty = new LinkedList<>();
        System.out.println(empty.peek());      // null ✅ safe
        System.out.println(empty.poll());      // null ✅ safe
        // empty.getFirst();                   // ❌ NoSuchElementException
        // empty.removeFirst();                // ❌ NoSuchElementException
    }
}