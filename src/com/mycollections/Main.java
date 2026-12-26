/**
 *  Java program to store numbers in Vector collection.
 */

package com.mycollections;

import java.util.Vector;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Vector<Double> myVector = new Vector<>();

        // Add.
        myVector.add(2.0);
        myVector.add(2.1);
        myVector.add(2.3);
        myVector.add(2.4);
        myVector.add(2.5);
        myVector.add(2.6);

        // Read.
        System.out.println(myVector); // Output: [2.0, 2.1, 2.3, 2.4, 2.5, 2.6]

        // Update.
        myVector.add(2.9);
        myVector.add(6, 2.8);

        // Read.
        System.out.println(myVector); // Output: [2.0, 2.1, 2.3, 2.4, 2.5, 2.6, 2.8, 2.9]

        // Clear.
        myVector.clear();

    }
}