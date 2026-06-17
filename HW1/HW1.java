/**
 * Class: COP2805C Advanced Java Programming
 * Instructor: Brian Williamson
 * Description: Calculate the income based on sales amount
 * Due Date: June 14, 2026
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Hexuan Sun
 */
// package HW1;
package cop2805;
public class HW1 {
    //Declaring Constants
    static final double COMMISSION_RATE1 = 0.08;
    static final double COMMISSION_RATE2 = 0.10;
    static final double COMMISSION_RATE3 = 0.12;
    //Method for calculating the income
    public static double computeIncome(double salesAmount) {
        double income = 0;
        if (salesAmount <= 5000) {
            income = salesAmount * COMMISSION_RATE1;
        }
        else if (salesAmount > 5000 && salesAmount <= 10000) {
            income = 5000 * COMMISSION_RATE1 + (salesAmount - 5000) * COMMISSION_RATE2;
        }
        else if (salesAmount > 10000) {
            income = 5000 * COMMISSION_RATE1 + 5000 * COMMISSION_RATE2 + (salesAmount - 10000) * COMMISSION_RATE3;
        }
        income += 5000;
        return income;
    }

    public static void main(String[] args) {
        System.out.println("Sales\t\tIncome");
        for (double i = 1000; i <=20000; i+=1000) { //Loops from $1000 to $20000
            System.out.print("$" + i);
            System.out.println("\t\t$" + computeIncome(i));
        }
    }
}
