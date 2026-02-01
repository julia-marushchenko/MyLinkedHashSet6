/**
 *  Java program to iterate through LinkedHashSet.
 */
package com.mycollections;

import java.util.Iterator;
import java.util.LinkedHashSet;

/**
 *  Main class.
 */
public class Main {

    // Main method to run java program.
    public static void main(String[] args) {

        // Creating an empty LinkedHashSet.
        LinkedHashSet<Long> mySet = new LinkedHashSet<>();

        // Adding elements to mySet.
        mySet.add(31L);
        mySet.add(12L);
        mySet.add(45L);
        mySet.add(98L);

        // Printing element of mySet to console.
        System.out.println(mySet); // Output: [31, 12, 45, 98]

        // Creating iterator for mySet.
        Iterator<Long> iterator = mySet.iterator();

        // Printing elements of mySet using iterator.
        System.out.print("{ ");
        while (iterator.hasNext()) {

            System.out.print(iterator.next() + " ");

        }
        System.out.println("}");

        // Printing elements of mySet using loop.
        System.out.print("( ");
        for (Long element : mySet) {

            System.out.print(element + " ");

        }
        System.out.print(" )");

    }
}