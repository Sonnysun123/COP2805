/**
 * Class: COP2805C Advanced Java Programming
 * Instructor: Brian Williamson
 * Description: Compare the volume of Cuboid and Cylinder
 * Due Date: June 27, 2026
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * I have not given my code to any student.
 * Hexuan Sun
 */
package cop2805;
public class HW6 {
    public static void main(String[] args) {
        Cuboid cube1 = new Cuboid(3, 3, 3);
        Cylinder cylinder1 = new Cylinder(3, 3);
        System.out.println("Cuboid volume: " + cube1.volume());
        System.out.println("Cylinder volume: " + cylinder1.volume());
        int compareResult = cube1.compareTo(cylinder1);
        switch (compareResult) {
            case 1:
                System.out.println("Cuboid is bigger than Cylinder");
                break;
            case -1:
                System.out.println("Cuboid is smaller than Cylinder");
                break;
            case 0:
                System.out.println("Cuboid is equal to Cylinder");
                break;
        }
    } //end of main method
} //end of HW6 test class

abstract class Shape3D implements Comparable<Shape3D>{
    abstract double volume();
    @Override
    public int compareTo(Shape3D others) {
        if (this.volume() > others.volume())
            return 1;
        else if (this.volume() < others.volume())
            return -1;
        else
            return 0;
    } //end of compareTo method
} //end of Shape3D abstract class

class Cuboid extends Shape3D {
    public int width, height, depth;
    public Cuboid(int width, int height, int depth) {
        this.width = width;
        this.height = height;
        this.depth = depth;
    } //end of Cuboid constructor
    public double volume() {
        return width * height * depth;
    } //end of volume method
} //end of Cuboid class

class Cylinder extends Shape3D {
    public int radius, height;
    public Cylinder(int radius, int height) {
        this.radius = radius;
        this.height = height;
    } //end of Cylinder constructor
    public double volume() {
        return Math.PI * radius * radius * height;
    } //end of volume method
} //end of Cylinder class
