
package Assignment1;

public class PowerOfTwo {

    public static void main(String[] args) {

        // Check whether an argument is provided
        if (args.length == 0) {
            System.out.println("Please provide the value of N.");
            return;
        }

        // Convert command-line argument into integer
        int n;

        try {
            n = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid integer.");
            return;
        }

        // Validate the value of N
        if (n < 0 || n >= 31) {
            System.out.println("N must be between 0 and 30.");
            return;
        }

        // Print powers of 2
        System.out.println("Power of 2 Table:");

        long power = 1;

        for (int i = 0; i <= n; i++) {

            System.out.println("2^" + i + " = " + power);

            power = power * 2;
        }
    }
}
