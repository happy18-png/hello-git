
package Assignment2;

import java.util.Random;

public class EmployeeWage {

    // Employee wage constants
    static final int WAGE_PER_HOUR = 20;
    static final int FULL_DAY_HOURS = 8;
    static final int PART_TIME_HOURS = 4;
    static final int WORKING_DAYS = 20;
    static final int MAX_WORKING_HOURS = 100;

    public static void main(String[] args) {

        System.out.println("Welcome to Employee Wage Computation Program");

        Random random = new Random();

        // UC1: Check Employee Attendance
        int attendance = random.nextInt(2);

        if (attendance == 1) {
            System.out.println("Employee is Present");
        } else {
            System.out.println("Employee is Absent");
        }

        // UC2: Calculate Daily Employee Wage
        int dailyWage = 0;

        if (attendance == 1) {
            dailyWage = WAGE_PER_HOUR * FULL_DAY_HOURS;
        }

        System.out.println("Daily Employee Wage: Rs. " + dailyWage);

        // UC3: Add Part-Time Employee and Wage
        int employeeType = random.nextInt(3);

        switch (employeeType) {
            case 0:
                System.out.println("Employee is Absent");
                dailyWage = 0;
                break;

            case 1:
                System.out.println("Employee is Full-Time");
                dailyWage = WAGE_PER_HOUR * FULL_DAY_HOURS;
                break;

            case 2:
                System.out.println("Employee is Part-Time");
                dailyWage = WAGE_PER_HOUR * PART_TIME_HOURS;
                break;
        }

        System.out.println("Employee Daily Wage: Rs. " + dailyWage);

        // UC4: Calculate Wage using Switch Case
        System.out.println("\nUC4: Wage Calculation Using Switch Case");

        switch (employeeType) {
            case 0:
                System.out.println("Employee Absent. Wage = Rs. 0");
                break;

            case 1:
                System.out.println("Full-Time Wage = Rs. "
                        + (WAGE_PER_HOUR * FULL_DAY_HOURS));
                break;

            case 2:
                System.out.println("Part-Time Wage = Rs. "
                        + (WAGE_PER_HOUR * PART_TIME_HOURS));
                break;
        }

        // UC5: Calculate Monthly Wage
        int monthlyWage = 0;

        for (int day = 1; day <= WORKING_DAYS; day++) {

            int type = random.nextInt(3);

            switch (type) {
                case 1:
                    monthlyWage += WAGE_PER_HOUR * FULL_DAY_HOURS;
                    break;

                case 2:
                    monthlyWage += WAGE_PER_HOUR * PART_TIME_HOURS;
                    break;

                default:
                    monthlyWage += 0;
                    break;
            }
        }

        System.out.println("\nUC5: Monthly Employee Wage");
        System.out.println("Monthly Wage: Rs. " + monthlyWage);

        // UC6: Calculate Wage until 100 Hours or 20 Days
        int totalHours = 0;
        int totalDays = 0;
        int totalWage = 0;

        while (totalHours < MAX_WORKING_HOURS
                && totalDays < WORKING_DAYS) {

            totalDays++;

            int type = random.nextInt(3);
            int hours = 0;

            switch (type) {
                case 1:
                    hours = FULL_DAY_HOURS;
                    break;

                case 2:
                    hours = PART_TIME_HOURS;
                    break;

                default:
                    hours = 0;
                    break;
            }

            totalHours += hours;
            totalWage += hours * WAGE_PER_HOUR;
        }

        System.out.println("\nUC6: Monthly Wage with Conditions");
        System.out.println("Total Working Days: " + totalDays);
        System.out.println("Total Working Hours: " + totalHours);
        System.out.println("Total Monthly Wage: Rs. " + totalWage);

    }
}
