
package Assignment2;

import java.util.Scanner;

public class LineComparison {

    // Method to calculate length of a line
    public static double calculateLength(int x1, int y1, int x2, int y2) {

        double length = Math.sqrt(
                Math.pow(x2 - x1, 2) +
                        Math.pow(y2 - y1, 2)
        );

        return length;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // First Line
        System.out.println("Enter coordinates of First Line:");

        System.out.print("Enter x1: ");
        int x1 = sc.nextInt();

        System.out.print("Enter y1: ");
        int y1 = sc.nextInt();

        System.out.print("Enter x2: ");
        int x2 = sc.nextInt();

        System.out.print("Enter y2: ");
        int y2 = sc.nextInt();

        // Second Line
        System.out.println("\nEnter coordinates of Second Line:");

        System.out.print("Enter x1: ");
        int x3 = sc.nextInt();

        System.out.print("Enter y1: ");
        int y3 = sc.nextInt();

        System.out.print("Enter x2: ");
        int x4 = sc.nextInt();

        System.out.print("Enter y2: ");
        int y4 = sc.nextInt();

        // Calculate lengths
        double length1 = calculateLength(x1, y1, x2, y2);
        double length2 = calculateLength(x3, y3, x4, y4);

        System.out.println("\nLength of First Line: " + length1);
        System.out.println("Length of Second Line: " + length2);

        // UC1: Calculate Length
        System.out.println("\n--- UC1: Calculate Line Length ---");
        System.out.println("First Line Length: " + length1);
        System.out.println("Second Line Length: " + length2);

        // UC2: Check Equality of Two Lines
        System.out.println("\n--- UC2: Check Equality ---");

        if (Double.compare(length1, length2) == 0) {
            System.out.println("Both lines are equal.");
        } else {
            System.out.println("Both lines are not equal.");
        }

        // UC3: Compare Two Lines
        System.out.println("\n--- UC3: Compare Two Lines ---");

        int result = Double.compare(length1, length2);

        if (result == 0) {
            System.out.println("Both lines have equal length.");
        } else if (result > 0) {
            System.out.println("First line is greater than Second line.");
        } else {
            System.out.println("Second line is greater than First line.");
        }

        sc.close();
    }
}
