/**
 * File: Question5.java
 * Description: Converts a month name (e.g., "January") to its
 *              corresponding number (1 = January, 12 = December).
 *              Input is case-insensitive (e.g., "JANUARY", "january" both work).
 */
public class Question5 {

    /**
     * Converts a month name to its corresponding number (1–12).
     *
     * @param monthName - the name of the month as a String (case-insensitive)
     * @return integer 1 through 12 representing the month
     * @throws IllegalArgumentException if the month name is null, empty, or unrecognised
     */
    public static int monthNameToNumber(String monthName) {

        // Check for null input
        if (monthName == null) {
            throw new IllegalArgumentException("Month name must not be null.");
        }

        // Check for empty input after trimming whitespace
        if (monthName.trim().isEmpty()) {
            throw new IllegalArgumentException("Month name must not be empty.");
        }

        // Convert to lowercase and trim to handle case-insensitive comparisons
        String normalised = monthName.trim().toLowerCase();

        // Use switch to match each valid month name to its number
        switch (normalised) {
            case "january":   return 1;
            case "february":  return 2;
            case "march":     return 3;
            case "april":     return 4;
            case "may":       return 5;
            case "june":      return 6;
            case "july":      return 7;
            case "august":    return 8;
            case "september": return 9;
            case "october":   return 10;
            case "november":  return 11;
            case "december":  return 12;
            default:
                // If no valid month matched, throw an exception
                throw new IllegalArgumentException(
                        "Unrecognised month name: '" + monthName + "'.");
        }
    }

    /**
     * Main method to demonstrate the monthNameToNumber function.
     */
    public static void main(String[] args) {
        System.out.println("January  → " + monthNameToNumber("January"));   // 1
        System.out.println("JULY     → " + monthNameToNumber("JULY"));      // 7
        System.out.println("december → " + monthNameToNumber("december"));  // 12
        System.out.println("March    → " + monthNameToNumber("March"));     // 3
    }
}
