import java.util.Scanner;

/**
 * Lab 6 Part 1 - Triangle class.
 * Holds a triangle's name, base and height and prints them
 * out along with the area.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class Triangle {

    /** name of the triangle */
    private String name;

    /** base of the triangle */
    private double base;

    /** height of the triangle */
    private double height;

    /**
     * Default constructor - name starts as "Unknown" and
     * base and height start at 0.0
     */
    public Triangle() {
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }

    /**
     * Makes a triangle using the name, base and height passed in.
     *
     * @param inName   name for the triangle
     * @param inBase   base of the triangle
     * @param inHeight height of the triangle
     */
    public Triangle(String inName, double inBase, double inHeight) {
        name = inName;
        base = inBase;
        height = inHeight;
    }

    /**
     * Prints the name, base, height and area of the triangle.
     * Area gets rounded to 1 decimal place.
     */
    public void writeOutput() {
        System.out.println("Triangle name is: " + name);
        System.out.println("Triangle base is: " + base);
        System.out.println("Triangle height is: " + height);
        System.out.printf("Triangle area is: %.1f%n", getArea()); // %.1f = 1 decimal
    }

    /**
     * Asks the user to type in the name, base and height
     * and saves what they enter.
     */
    public void readInput() {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("What is the triangle's name: ");
        name = keyboard.nextLine();
        System.out.print("What is the triangle's base: ");
        base = keyboard.nextDouble();
        System.out.print("What is the triangle's height: ");
        height = keyboard.nextDouble();
    }

    /**
     * Changes the triangle's name.
     *
     * @param newName the name to use
     */
    public void setName(String newName) {
        name = newName;
    }

    /**
     * Changes the triangle's base.
     *
     * @param newBase the base to use
     */
    public void setBase(double newBase) {
        base = newBase;
    }

    /**
     * Changes the triangle's height.
     *
     * @param newHeight the height to use
     */
    public void setHeight(double newHeight) {
        height = newHeight;
    }

    /**
     * Helper method that works out the area (1/2 * base * height).
     * Only used inside this class by writeOutput().
     *
     * @return the area of the triangle
     */
    private double getArea() {
        return 0.5 * base * height;
    }
}
