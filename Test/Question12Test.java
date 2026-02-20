/**
 * File: Question12Test.java
 * Description: JUnit 5 test class for Question12 - separateOddEven().
 *              Tests odd extraction, even extraction, empty results,
 *              negative numbers, and null input.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question12Test {

    /** Test: Extract odds from {1,2,3,4,5} → {1,3,5} */
    @Test
    public void testReturnOdds() {
        int[] input = {1, 2, 3, 4, 5};
        int[] result = Question12.separateOddEven(input, true);
        assertArrayEquals(new int[]{1, 3, 5}, result,
                "Odd numbers from {1,2,3,4,5} should be {1,3,5}");
    }

    /** Test: Extract evens from {1,2,3,4,5} → {2,4} */
    @Test
    public void testReturnEvens() {
        int[] input = {1, 2, 3, 4, 5};
        int[] result = Question12.separateOddEven(input, false);
        assertArrayEquals(new int[]{2, 4}, result,
                "Even numbers from {1,2,3,4,5} should be {2,4}");
    }

    /** Test: All odd array → evens returns empty array */
    @Test
    public void testAllOddReturnsEmptyEvens() {
        int[] input = {1, 3, 5, 7};
        int[] result = Question12.separateOddEven(input, false);
        assertEquals(0, result.length,
                "No evens in all-odd array; result should be empty");
    }

    /** Test: All even array → odds returns empty array */
    @Test
    public void testAllEvenReturnsEmptyOdds() {
        int[] input = {2, 4, 6, 8};
        int[] result = Question12.separateOddEven(input, true);
        assertEquals(0, result.length,
                "No odds in all-even array; result should be empty");
    }

    /** Test: Negative numbers included → handled correctly */
    @Test
    public void testNegativeNumbers() {
        int[] input = {-3, -2, -1, 0, 1, 2, 3};
        int[] evens = Question12.separateOddEven(input, false);
        assertArrayEquals(new int[]{-2, 0, 2}, evens,
                "Even numbers including negatives should be {-2, 0, 2}");
    }

    /** Test: Null array → IllegalArgumentException */
    @Test
    public void testNullArray() {
        assertThrows(IllegalArgumentException.class,
                () -> Question12.separateOddEven(null, true),
                "Null array should throw IllegalArgumentException");
    }
}
