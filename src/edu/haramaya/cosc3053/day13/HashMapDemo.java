
package edu.haramaya.cosc3053.day13;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {

    public static void main(String[] args) {

        Map<String, Integer> scores = new HashMap<>();

        scores.put("S101", 95);
        scores.put("S102", 88);
        scores.put("S103", 76);
        scores.put("S104", 92);

        // TODO 13.1: Demonstrate O(1) average-case key retrieval
        System.out.println("S101 Score: " + scores.get("S101"));

        // Additional operations
        System.out.println("Contains S103: " +
                scores.containsKey("S103"));

        System.out.println("Total students: " + scores.size());

        scores.remove("S104");

        System.out.println("Updated scores: " + scores);
        System.out.println("Total students: " + scores.size());

        // TODO 13.2: Explain treeification
//        System.out.println("\nHashMap Treeification:");
//        System.out.println("TREEIFY_THRESHOLD = 8");
//        System.out.println("MIN_TREEIFY_CAPACITY = 64");
//        System.out.println("Collision-heavy buckets may become Red-Black Trees.");
    }
}
