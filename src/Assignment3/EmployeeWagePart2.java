
package Assignment3;

import java.util.ArrayList;
import java.util.Random;

public class EmployeeWagePart2 {

    // Class variables
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_DAY_HOURS = 8;
    static final int PART_TIME_HOURS = 8;
    static final int WORKING_DAYS = 20;
    static final int MAX_WORKING_HOURS = 100;

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        Random random = new Random();

        // Collection to store daily wages
        ArrayList<Integer> dailyWages = new ArrayList<>();

        int totalWage = 0;
        int totalHours = 0;
        int workingDays = 0;

        // UC1 to UC6
        while (workingDays < WORKING_DAYS &&
                totalHours < MAX_WORKING_HOURS) {

            workingDays++;

            // UC1: Check employee attendance
            int attendance = random.nextInt(2);

            int employeeType = 0;
            int workingHours = 0;

            if (attendance == 0) {
                System.out.println("Day " + workingDays +
                        ": Employee is Absent");
            } else {

                // Randomly select Full Time or Part Time
                employeeType = random.nextInt(2) + 1;

                // UC4: Calculate wage using switch case
                switch (employeeType) {

                    case 1:
                        workingHours = FULL_DAY_HOURS;
                        System.out.println("Day " + workingDays +
                                ": Full Time Employee");
                        break;

                    case 2:
                        workingHours = PART_TIME_HOURS;
                        System.out.println("Day " + workingDays +
                                ": Part Time Employee");
                        break;

                    default:
                        workingHours = 0;
                        break;
                }
            }

            // UC2 and UC3: Calculate daily wage
            int dailyWage = workingHours * WAGE_PER_HOUR;

            // Store daily wage in collection
            dailyWages.add(dailyWage);

            totalWage += dailyWage;
            totalHours += workingHours;

            System.out.println("Working Hours: " + workingHours);
            System.out.println("Daily Wage: Rs. " + dailyWage);
            System.out.println("--------------------------------");
        }

        // UC5: Calculate monthly wages
        System.out.println("\nMonthly Wage Details");

        for (int i = 0; i < dailyWages.size(); i++) {
            System.out.println("Day " + (i + 1) +
                    " Wage: Rs. " + dailyWages.get(i));
        }

        // UC6: Display final results
        System.out.println("\nFinal Employee Wage Report");
        System.out.println("Total Working Days: " + workingDays);
        System.out.println("Total Working Hours: " + totalHours);
        System.out.println("Total Monthly Wage: Rs. " + totalWage);

        System.out.println("\nEmployee Wage Computation Completed!");
    }
}
