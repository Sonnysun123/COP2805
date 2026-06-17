/**
 * Class: COP2805C Advanced Java Programming
 * Instructor: Brian Williamson
 * Description: Manipulate an ArrayList using Collection methods
 * Due Date: June 14, 2026
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Hexuan Sun
 */
// package HW2;
package cop2805;
import java.util.ArrayList;
import java.util.Collections;

public class HW2 {
    public static void printList(ArrayList<Double> list) {
        // I just want to experiment some stuff here
        // for (Iterator iterator = list.iterator(); iterator.hasNext(); ) {
        //     Object item = iterator.next();
        //     System.out.println(item);
        // }
        for (Object item : list) {
            System.out.println(item);
        }
    }
    public static void main(String[] args) {
        //Step A
        ArrayList<Double> list = new ArrayList<>();
        list.add(1.5);
        list.add(2.35);
        list.add(-4.7);
        list.add(0.01);
        //Step B
        System.out.println("Original List: ");
        printList(list);
        //Step C
        Collections.sort(list);
        //Step D
        System.out.println("\nSorted List: ");
        printList(list);
        //Step E
        int index = Collections.binarySearch(list, 1.5);
        //Step F
        System.out.println("\nIndex of 1.5: " + index);
        //Step G
        Collections.fill(list, 0.0);
        //Step H
        System.out.println("\nFilled List: " + list);
    }
}
