/**
 * File: Question1Test.java
 * Description: JUnit 5 test class for Question1.
 *              Tests the secondsSinceMidnight() method with:
 *              - Valid boundary values (0,0,0) and (23,59,59)
 *              - Standard mid-day inputs
 *              - Invalid inputs for all three parameters
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question1Test {

    // ===================== VALID INPUT TESTS =====================

    /**
     * Test: Midnight (0 hours, 0 minutes, 0 seconds)
     * Expected: 0 seconds since midnight at midnight itself
     */
    @Test
    public void testMidnight() {
        assertEquals(0, Question1.secondsSinceMidnight(0, 0, 0),
                "At midnight, seconds since midnight should be 0");
    }

    /**
     * Test: Exactly 1 hour
     * Expected: 3600 seconds (1 hour x 3600)
     */
    @Test
    public void testOneHour() {
        assertEquals(3600, Question1.secondsSinceMidnight(1, 0, 0),
                "1 hour should equal 3600 seconds");
    }

    /**
     * Test: Standard time 10:30:45
     * Expected: (10 * 3600) + (30 * 60) + 45 = 36000 + 1800 + 45 = 37845
     */
    @Test
    public void testStandardTime() {
        assertEquals(37845, Question1.secondsSinceMidnight(10, 30, 45),
                "10:30:45 should equal 37845 seconds since midnight");
    }

    /**
     * Test: End of day (23:59:59)
     * Expected: (23 * 3600) + (59 * 60) + 59 = 82800 + 3540 + 59 = 86399
     */
    @Test
    public void testEndOfDay() {
        assertEquals(86399, Question1.secondsSinceMidnight(23, 59, 59),
                "23:59:59 should equal 86399 seconds since midnight");
    }

    /**
     * Test: Noon (12:00:00)
     * Expected: 12 * 3600 = 43200
     */
    @Test
    public void testNoon() {
        assertEquals(43200, Question1.secondsSinceMidnight(12, 0, 0),
                "12:00:00 (noon) should equal 43200 seconds");
    }

    /**
     * Test: Only minutes and seconds, no hours (0:45:30)
     * Expected: (0 * 3600) + (45 * 60) + 30 = 0 + 2700 + 30 = 2730
     */
    @Test
    public void testOnlyMinutesAndSeconds() {
        assertEquals(2730, Question1.secondsSinceMidnight(0, 45, 30),
                "0:45:30 should equal 2730 seconds");
    }

    // ===================== INVALID INPUT TESTS =====================

    /**
     * Test: Negative hours should throw IllegalArgumentException
     */
    @Test
    public void testNegativeHours() {
        assertThrows(IllegalArgumentException.class,
                () -> Question1.secondsSinceMidnight(-1, 0, 0),
                "Negative hours should throw IllegalArgumentException");
    }

    /**
     * Test: Hours greater than 23 should throw IllegalArgumentException
     */
    @Test
    public void testHoursOver23() {
        assertThrows(IllegalArgumentException.class,
                () -> Question1.secondsSinceMidnight(24, 0, 0),
                "Hours > 23 should throw IllegalArgumentException");
    }

    /**
     * Test: Negative minutes should throw IllegalArgumentException
     */
    @Test
    public void testNegativeMinutes() {
        assertThrows(IllegalArgumentException.class,
                () -> Question1.secondsSinceMidnight(10, -5, 0),
                "Negative minutes should throw IllegalArgumentException");
    }

    /**
     * Test: Minutes greater than 59 should throw IllegalArgumentException
     */
    @Test
    public void testMinutesOver59() {
        assertThrows(IllegalArgumentException.class,
                () -> Question1.secondsSinceMidnight(10, 60, 0),
                "Minutes > 59 should throw IllegalArgumentException");
    }

    /**
     * Test: Negative seconds should throw IllegalArgumentException
     */
    @Test
    public void testNegativeSeconds() {
        assertThrows(IllegalArgumentException.class,
                () -> Question1.secondsSinceMidnight(10, 30, -1),
                "Negative seconds should throw IllegalArgumentException");
    }

    /**
     * Test: Seconds greater than 59 should throw IllegalArgumentException
     */
    @Test
    public void testSecondsOver59() {
        assertThrows(IllegalArgumentException.class,
                () -> Question1.secondsSinceMidnight(10, 30, 60),
                "Seconds > 59 should throw IllegalArgumentException");
    }
}
