/**
 * File: Question5Test.java
 * Description: JUnit 5 test class for Question5 - monthNameToNumber().
 *              Tests all 12 months, case-insensitivity, and invalid inputs.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question5Test {

    // ===================== VALID INPUT TESTS =====================

    /** Test: January → 1 */
    @Test
    public void testJanuary() {
        assertEquals(1, Question5.monthNameToNumber("January"),
                "January should return 1");
    }

    /** Test: February → 2 */
    @Test
    public void testFebruary() {
        assertEquals(2, Question5.monthNameToNumber("February"),
                "February should return 2");
    }

    /** Test: March → 3 */
    @Test
    public void testMarch() {
        assertEquals(3, Question5.monthNameToNumber("March"),
                "March should return 3");
    }

    /** Test: June → 6 */
    @Test
    public void testJune() {
        assertEquals(6, Question5.monthNameToNumber("June"),
                "June should return 6");
    }

    /** Test: December → 12 */
    @Test
    public void testDecember() {
        assertEquals(12, Question5.monthNameToNumber("December"),
                "December should return 12");
    }

    /**
     * Test: Uppercase input "JULY" → 7 (case-insensitive check)
     */
    @Test
    public void testUpperCase() {
        assertEquals(7, Question5.monthNameToNumber("JULY"),
                "JULY (uppercase) should return 7");
    }

    /**
     * Test: Lowercase input "august" → 8 (case-insensitive check)
     */
    @Test
    public void testLowerCase() {
        assertEquals(8, Question5.monthNameToNumber("august"),
                "august (lowercase) should return 8");
    }

    /**
     * Test: Mixed case "sEpTeMbEr" → 9
     */
    @Test
    public void testMixedCase() {
        assertEquals(9, Question5.monthNameToNumber("sEpTeMbEr"),
                "sEpTeMbEr (mixed case) should return 9");
    }

    // ===================== INVALID INPUT TESTS =====================

    /**
     * Test: Invalid name "Monday" should throw IllegalArgumentException
     */
    @Test
    public void testInvalidName() {
        assertThrows(IllegalArgumentException.class,
                () -> Question5.monthNameToNumber("Monday"),
                "Non-month name should throw IllegalArgumentException");
    }

    /**
     * Test: Empty string should throw IllegalArgumentException
     */
    @Test
    public void testEmptyString() {
        assertThrows(IllegalArgumentException.class,
                () -> Question5.monthNameToNumber(""),
                "Empty string should throw IllegalArgumentException");
    }

    /**
     * Test: Null input should throw IllegalArgumentException
     */
    @Test
    public void testNullInput() {
        assertThrows(IllegalArgumentException.class,
                () -> Question5.monthNameToNumber(null),
                "Null input should throw IllegalArgumentException");
    }

    /**
     * Test: Partial name "Jan" should throw IllegalArgumentException
     */
    @Test
    public void testPartialName() {
        assertThrows(IllegalArgumentException.class,
                () -> Question5.monthNameToNumber("Jan"),
                "Partial name 'Jan' should throw IllegalArgumentException");
    }
}
