/**
 * File: Question2.java
 * Description: Checks whether a given year is a leap year.
 *
 * Leap Year Rules:
 *   1. If divisible by 400 → IS a leap year (e.g., 2000)
 *   2. Else if divisible by 100 → NOT a leap year (e.g., 1900)
 *   3. Else if divisible by 4 → IS a leap year (e.g., 2024)
 *   4. Otherwise → NOT a leap year (e.g., 2023)
 */
public class Question2 {

    /**
     * Determines whether a given year is a leap year.
     *
     * @param year - the year to check (must be a positive integer > 0)
     * @return true if the year is a leap year, false otherwise
     * @throws IllegalArgumentException if year is zero or negative
     */
    public static boolean isLeapYear(int year) {

        // Year must be a positive number; BC years are not valid here
        if (year <= 0) {
            throw new IllegalArgumentException(
                    "Invalid year: " + year + ". Year must be a positive integer.");
        }

        // Rule 1: Divisible by 400 → always a leap year
        if (year % 400 == 0) {
            return true;
        }

        // Rule 2: Divisible by 100 but NOT by 400 → not a leap year
        if (year % 100 == 0) {
            return false;
        }

        // Rule 3: Divisible by 4 → leap year
        if (year % 4 == 0) {
            return true;
        }

        // Rule 4: Not divisible by any of the above → not a leap year
        return false;
    }

    /**
     * Main method to demonstrate the isLeapYear function.
     */
    public static void main(String[] args) {
        System.out.println("2000 (div by 400): " + isLeapYear(2000)); // true
        System.out.println("1900 (div by 100): " + isLeapYear(1900)); // false
        System.out.println("2024 (div by 4):   " + isLeapYear(2024)); // true
        System.out.println("2023 (normal year):" + isLeapYear(2023)); // false
    }
}
