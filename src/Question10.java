/**
 * File: Question10.java
 * Description: Generates a random integer between 50 and 90 (inclusive).
 *              Takes an array of guesses and returns feedback for each:
 *              "Too High", "Too Low", or "Correct".
 *              The random number is appended at the end of the result array
 *              to allow verification of the correctness of each response.
 */
public class Question10 {

    /**
     * Evaluates an array of guesses against a randomly generated number (50–90).
     *
     * @param guesses - an array of integer guesses to evaluate
     * @return a String array of feedback ("Too High"/"Too Low"/"Correct"),
     *         with the random number appended as the last element
     * @throws IllegalArgumentException if guesses array is null or empty
     */
    public static String[] evaluateGuesses(int[] guesses) {

        // Validate that the input array is not null
        if (guesses == null) {
            throw new IllegalArgumentException("Guesses array must not be null.");
        }

        // Validate that the input array has at least one element
        if (guesses.length == 0) {
            throw new IllegalArgumentException("Guesses array must not be empty.");
        }

        // Generate a new random number between 50 and 90 (inclusive)
        // Math.random() produces [0.0, 1.0), multiplied by 41 gives [0, 40]
        // Adding 50 shifts range to [50, 90]
        int randomNumber = (int) (Math.random() * 41) + 50;

        // Create result array: one slot per guess + one extra for the random number
        String[] results = new String[guesses.length + 1];

        // Evaluate each guess against the random number
        for (int i = 0; i < guesses.length; i++) {
            if (guesses[i] > randomNumber) {
                results[i] = "Too High";    // Guess exceeds random number
            } else if (guesses[i] < randomNumber) {
                results[i] = "Too Low";     // Guess is below random number
            } else {
                results[i] = "Correct";     // Guess exactly matches random number
            }
        }

        // Append the random number as the last element for transparency/validation
        results[guesses.length] = "Random Number: " + randomNumber;

        return results;
    }

    /**
     * Main method to demonstrate the evaluateGuesses function.
     */
    public static void main(String[] args) {
        int[] guesses = {45, 60, 75, 90, 55};
        String[] results = evaluateGuesses(guesses);

        System.out.println("Guess Evaluation Results:");
        for (int i = 0; i < results.length; i++) {
            if (i < guesses.length) {
                System.out.println("Guess " + guesses[i] + " → " + results[i]);
            } else {
                System.out.println(results[i]); // Print the random number
            }
        }
    }
}
