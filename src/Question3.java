/**
 * File: Question3.java
 * Description: Checks whether a given date (as a String) comes
 *              before, after, or is the same as today's date.
 *              Uses Java's LocalDate class for accurate date handling.
 *
 * Input format: "yyyy-MM-dd" (e.g., "2025-06-15")
 */
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class Question3 {

    /**
     * Compares a given date string to today's date.
     *
     * @param dateStr - a date string in "yyyy-MM-dd" format
     * @return "Before today" if the date is in the past,
     *         "After today" if the date is in the future,
     *         "Today" if the date matches today's date
     * @throws IllegalArgumentException if the date format is invalid or null
     */
    public static String compareToToday(String dateStr) {

        // Check for null input
        if (dateStr == null) {
            throw new IllegalArgumentException("Date string must not be null.");
        }

        // Define the expected format: year-month-day
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        LocalDate inputDate;
        try {
            // Attempt to parse the input string into a LocalDate object
            inputDate = LocalDate.parse(dateStr.trim(), formatter);
        } catch (DateTimeParseException e) {
            // If parsing fails, the format is wrong or date is invalid
            throw new IllegalArgumentException(
                    "Invalid date format: '" + dateStr + "'. Please use yyyy-MM-dd format.");
        }

        // Get today's date from the system clock
        LocalDate today = LocalDate.now();

        // Compare the input date to today
        if (inputDate.isBefore(today)) {
            return "Before today";
        } else if (inputDate.isAfter(today)) {
            return "After today";
        } else {
            // inputDate equals today
            return "Today";
        }
    }

    /**
     * Main method to demonstrate the compareToToday function.
     */
    public static void main(String[] args) {
        // A past date - should return "Before today"
        System.out.println("2020-01-01: " + compareToToday("2020-01-01"));

        // A future date - should return "After today"
        System.out.println("2099-12-31: " + compareToToday("2099-12-31"));

        // Today's date - should return "Today"
        System.out.println("Today: " + compareToToday(LocalDate.now().toString()));
    }
}
