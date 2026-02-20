/**
 * File: Question13Test.java
 * Description: JUnit 5 test class for Question13 - searchIn2DArray().
 *              Tests finding elements in various positions, element not found,
 *              first/last element, and null inputs.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question13Test {

    // Shared test matrix used across multiple tests
    private static final String[][] GRID = {
            {"apple",  "banana",     "cherry"},
            {"date",   "elderberry", "fig"},
            {"grape",  "honeydew",   "kiwi"}
    };

    /** Test: Find "elderberry" → should be at row=1, col=1 */
    @Test
    public void testFoundInMiddle() {
        int[] result = Question13.searchIn2DArray(GRID, "elderberry");
        assertNotNull(result, "Should find 'elderberry' in the matrix");
        assertArrayEquals(new int[]{1, 1}, result,
                "'elderberry' should be at row=1, col=1");
    }

    /** Test: Find first element "apple" → row=0, col=0 */
    @Test
    public void testFoundAtStart() {
        int[] result = Question13.searchIn2DArray(GRID, "apple");
        assertArrayEquals(new int[]{0, 0}, result,
                "'apple' should be at row=0, col=0");
    }

    /** Test: Find last element "kiwi" → row=2, col=2 */
    @Test
    public void testFoundAtEnd() {
        int[] result = Question13.searchIn2DArray(GRID, "kiwi");
        assertArrayEquals(new int[]{2, 2}, result,
                "'kiwi' should be at row=2, col=2");
    }

    /** Test: Search for element not in matrix → returns null */
    @Test
    public void testNotFound() {
        int[] result = Question13.searchIn2DArray(GRID, "mango");
        assertNull(result,
                "'mango' is not in the matrix and should return null");
    }

    /** Test: Null matrix → IllegalArgumentException */
    @Test
    public void testNullMatrix() {
        assertThrows(IllegalArgumentException.class,
                () -> Question13.searchIn2DArray(null, "apple"),
                "Null matrix should throw IllegalArgumentException");
    }

    /** Test: Null target → IllegalArgumentException */
    @Test
    public void testNullTarget() {
        assertThrows(IllegalArgumentException.class,
                () -> Question13.searchIn2DArray(GRID, null),
                "Null target should throw IllegalArgumentException");
    }
}
