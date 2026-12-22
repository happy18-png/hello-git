
package Assignment1;

import java.util.Random;
import java.util.Scanner;

public class Flipcoin {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Enter the number of times to flip the coin: ");
        int n = sc.nextInt();

        // Check whether input is positive
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
        } else {

            int heads = 0;
            int tails = 0;

            // Flip the coin N times
            for (int i = 1; i <= n; i++) {

                double result = random.nextDouble();

                if (result < 0.5) {
                    tails++;
                } else {
                    heads++;
                }
            }

            // Calculate percentages
            double headPercentage = (heads * 100.0) / n;
            double tailPercentage = (tails * 100.0) / n;

            // Display results
            System.out.println("\nTotal Flips: " + n);
            System.out.println("Heads: " + heads);
            System.out.println("Tails: " + tails);

            System.out.printf("Heads Percentage: %.2f%%\n", headPercentage);
            System.out.printf("Tails Percentage: %.2f%%\n", tailPercentage);
        }

        sc.close();
    }
}
