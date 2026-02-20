/**
 * File: Question10Test.java
 * Description: JUnit 5 test class for Question10 - evaluateGuesses().
 *              Since the random number changes per call, we validate:
 *              - Result array length = guesses.length + 1
 *              - Last element starts with "Random Number: "
 *              - Random number is within [50, 90]
 *              - Each result is one of "Too High", "Too Low", or "Correct"
 *              - Invalid inputs throw exceptions
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question10Test {

    /**
     * Test: Result array length should be guesses.length + 1
     */
    @Test
    public void testResultArrayLength() {
        int[] guesses = {55, 70, 85};
        String[] results = Question10.evaluateGuesses(guesses);
        assertEquals(guesses.length + 1, results.length,
                "Result array length should be guesses.length + 1");
    }

    /**
     * Test: Last element should contain the random number label
     */
    @Test
    public void testLastElementIsRandomNumber() {
        int[] guesses = {60};
        String[] results = Question10.evaluateGuesses(guesses);
        assertTrue(results[results.length - 1].startsWith("Random Number: "),
                "Last element should start with 'Random Number: '");
    }

    /**
     * Test: Random number embedded in the last element should be between 50 and 90
     */
    @Test
    public void testRandomNumberInRange() {
        int[] guesses = {70};
        String[] results = Question10.evaluateGuesses(guesses);

        // Extract the random number from the last result element
        String lastElement = results[results.length - 1];
        int randomNum = Integer.parseInt(lastElement.replace("Random Number: ", "").trim());

        assertTrue(randomNum >= 50 && randomNum <= 90,
                "Random number should be between 50 and 90 inclusive");
    }

    /**
     * Test: Each feedback result must be "Too High", "Too Low", or "Correct"
     */
    @Test
    public void testFeedbackValues() {
        int[] guesses = {50, 60, 70, 80, 90};
        String[] results = Question10.evaluateGuesses(guesses);

        // Check all feedback entries (excluding last element which is the random number)
        for (int i = 0; i < results.length - 1; i++) {
            assertTrue(
                    results[i].equals("Too High") ||
                            results[i].equals("Too Low")  ||
                            results[i].equals("Correct"),
                    "Each result must be 'Too High', 'Too Low', or 'Correct'"
            );
        }
    }

    /**
     * Test: Null guesses array should throw IllegalArgumentException
     */
    @Test
    public void testNullGuesses() {
        assertThrows(IllegalArgumentException.class,
                () -> Question10.evaluateGuesses(null),
                "Null input should throw IllegalArgumentException");
    }

    /**
     * Test: Empty guesses array should throw IllegalArgumentException
     */
    @Test
    public void testEmptyGuesses() {
        assertThrows(IllegalArgumentException.class,
                () -> Question10.evaluateGuesses(new int[]{}),
                "Empty array should throw IllegalArgumentException");
    }
}
