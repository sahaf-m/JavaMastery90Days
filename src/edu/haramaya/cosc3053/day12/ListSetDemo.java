
package edu.haramaya.cosc3053.day12;

import java.util.*;

public class ListSetDemo {

    public static void main(String[] args) {

        // TODO 12.1: Compare ArrayList and LinkedList

        ArrayList<String> arrayList = new ArrayList<>();

        arrayList.add("Abebe");
        arrayList.add("Kebede");
        arrayList.add("Almaz");
        arrayList.add("Dawit");

        LinkedList<String> linkedList = new LinkedList<>();

        linkedList.add("Abebe");
        linkedList.add("Kebede");
        linkedList.add("Almaz");
        linkedList.add("Dawit");

        System.out.println("ArrayList: " + arrayList);
        System.out.println("LinkedList: " + linkedList);

        // Random access using index
        System.out.println(
                "ArrayList element at index 2: "
                        + arrayList.get(2));

        // Positional lookup using LinkedList
        System.out.println(
                "LinkedList element at index 2: "
                        + linkedList.get(2));

        // TODO 12.2: HashSet removes duplicates

        Set<String> uniqueNames = new HashSet<>(
                List.of("Abebe", "Kebede", "Abebe", "Almaz","Kebede"));

        System.out.println(
                "HashSet Unique Elements: " + uniqueNames);

        // TODO 12.3: TreeSet natural sorting

        Set<String> sortedNames = new TreeSet<>(
                List.of("Almaz", "Abebe", "Kebede", "Almaz"));

        System.out.println(
                "TreeSet Sorted Elements: " + sortedNames);
    }
}
