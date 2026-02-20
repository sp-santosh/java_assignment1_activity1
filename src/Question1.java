/**
 * File: Question1.java
 * Course: CMS3506 - Software Development
 * Description: This program calculates the total number of seconds
 *              that have passed since midnight, based on the given
 *              hours, minutes, and seconds of the current time.
 *
 * Formula: totalSeconds = (hours * 3600) + (minutes * 60) + seconds
 */
public class Question1 {

    /**
     * Calculates the number of seconds elapsed since midnight.
     *
     * @param hours   - the hour part of the time (valid range: 0 to 23)
     * @param minutes - the minute part of the time (valid range: 0 to 59)
     * @param seconds - the second part of the time (valid range: 0 to 59)
     * @return total number of seconds since midnight as an integer
     * @throws IllegalArgumentException if any parameter is outside its valid range
     */
    public static int secondsSinceMidnight(int hours, int minutes, int seconds) {

        // Validate that hours is within 0 to 23 range
        if (hours < 0 || hours > 23) {
            throw new IllegalArgumentException(
                    "Invalid hours: " + hours + ". Hours must be between 0 and 23.");
        }

        // Validate that minutes is within 0 to 59 range
        if (minutes < 0 || minutes > 59) {
            throw new IllegalArgumentException(
                    "Invalid minutes: " + minutes + ". Minutes must be between 0 and 59.");
        }

        // Validate that seconds is within 0 to 59 range
        if (seconds < 0 || seconds > 59) {
            throw new IllegalArgumentException(
                    "Invalid seconds: " + seconds + ". Seconds must be between 0 and 59.");
        }

        // Calculate total seconds:
        // Each hour has 3600 seconds (60 minutes x 60 seconds)
        // Each minute has 60 seconds
        // Add remaining seconds directly
        int totalSeconds = (hours * 3600) + (minutes * 60) + seconds;

        return totalSeconds;
    }

    /**
     * Main method to run and demonstrate the secondsSinceMidnight function.
     */
    public static void main(String[] args) {
        // Test with midnight - should return 0
        System.out.println("Midnight (0,0,0): " + secondsSinceMidnight(0, 0, 0));

        // Test with 1 hour exactly - should return 3600
        System.out.println("1 hour (1,0,0): " + secondsSinceMidnight(1, 0, 0));

        // Test with 10 hours, 30 minutes, 45 seconds
        System.out.println("10:30:45 -> " + secondsSinceMidnight(10, 30, 45));

        // Test with end of day - should return 86399
        System.out.println("End of day (23,59,59): " + secondsSinceMidnight(23, 59, 59));
    }
}
