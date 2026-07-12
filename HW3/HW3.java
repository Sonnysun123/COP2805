/**
 * Class: COP2805C Advanced Java Programming
 * Instructor: Brian Williamson
 * Description: Find the minimum value in an array
 * Due Date: June 18, 2026
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Hexuan Sun
 */
import java.util.*;
package cop2805;
public class HW3 {
    public static <E extends Comparable<E>> E min(E[] list) {
        E min = list[0];
        for (E i : list) { //Loops through the array
            if (i.compareTo(min) < 0) {
                min = i;
            }
        }
        return min;
    } //End of min method
    
    public static void main(String[] args) {
        String[] colors = {"Red", "Green", "Blue"};
        Integer[] numbers = {1, 2, 3};
        Double[] circleRadius = {3.0, 5.9, 2.9};
        //Outputs
        System.out.println("Colors " + min(colors));
        System.out.println("Numbers: " + min(numbers));
        System.out.println("Circle Radius: " + min(circleRadius));
    } //End of main method
} //End of HW3 Class
