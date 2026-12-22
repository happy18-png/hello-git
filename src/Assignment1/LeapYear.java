
package Assignment1;

import java.util.Scanner;

public class LeapYear {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = sc.nextInt();

        // Check whether year is a 4-digit number
        if (year < 1000 || year > 9999) {

            System.out.println("Please enter a valid 4-digit year.");

        } else {

            // Check leap year condition
            if (year % 400 == 0 ||
                    (year % 4 == 0 && year % 100 != 0)) {

                System.out.println(year + " is a Leap Year.");

            } else {

                System.out.println(year + " is not a Leap Year.");

            }
        }

        sc.close();
    }
}
