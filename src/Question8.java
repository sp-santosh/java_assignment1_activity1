/**
 * File: Question8.java
 * Description: Counts how many times a given number can be halved
 *              (divided by 2) before it becomes smaller than 1.
 *
 * Example: 8 → 4 → 2 → 1 → 0.5 (becomes < 1 after 4 halvings)
 */
public class Question8 {

    /**
     * Counts the number of times a number can be halved until it drops below 1.
     *
     * @param number - the starting positive number
     * @return number of halving operations performed
     * @throws IllegalArgumentException if the number is zero or negative
     */
    public static int countHalvings(double number) {

        // The number must be positive; halving 0 or a negative number is invalid
        if (number <= 0) {
            throw new IllegalArgumentException(
                    "Number must be positive. Received: " + number);
        }

        int count = 0;

        // Keep halving while the number is >= 1
        while (number >= 1) {
            number = number / 2; // Halve the number each iteration
            count++;             // Increment the counter for each halving
        }

        return count;
    }

    /**
     * Main method to demonstrate the countHalvings function.
     */
    public static void main(String[] args) {
        System.out.println("Halvings for 8:   " + countHalvings(8));     // 4
        System.out.println("Halvings for 1:   " + countHalvings(1));     // 1
        System.out.println("Halvings for 16:  " + countHalvings(16));    // 5
        System.out.println("Halvings for 0.5: " + countHalvings(0.5));   // 0? No: 0.5 < 1 already
        System.out.println("Halvings for 100: " + countHalvings(100));   // 7
    }
}
