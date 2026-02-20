/**
 * File: Question3Test.java
 * Description: JUnit 5 test class for Question3 - compareToToday().
 *              Tests past, future, today, invalid format, and null inputs.
 */
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

public class Question3Test {

    // ===================== VALID INPUT TESTS =====================

    /**
     * Test: A clearly past date should return "Before today"
     */
    @Test
    public void testPastDate() {
        assertEquals("Before today", Question3.compareToToday("2000-01-01"),
                "Year 2000 is in the past and should return 'Before today'");
    }

    /**
     * Test: A clearly future date should return "After today"
     */
    @Test
    public void testFutureDate() {
        assertEquals("After today", Question3.compareToToday("2099-12-31"),
                "Year 2099 is in the future and should return 'After today'");
    }

    /**
     * Test: Today's date should return "Today"
     * We dynamically get today's date so this test always works correctly
     */
    @Test
    public void testToday() {
        String todayStr = LocalDate.now().toString(); // returns "yyyy-MM-dd"
        assertEquals("Today", Question3.compareToToday(todayStr),
                "Today's date should return 'Today'");
    }

    /**
     * Test: Yesterday's date should return "Before today"
     */
    @Test
    public void testYesterday() {
        String yesterday = LocalDate.now().minusDays(1).toString();
        assertEquals("Before today", Question3.compareToToday(yesterday),
                "Yesterday should return 'Before today'");
    }

    /**
     * Test: Tomorrow's date should return "After today"
     */
    @Test
    public void testTomorrow() {
        String tomorrow = LocalDate.now().plusDays(1).toString();
        assertEquals("After today", Question3.compareToToday(tomorrow),
                "Tomorrow should return 'After today'");
    }

    // ===================== INVALID INPUT TESTS =====================

    /**
     * Test: Wrong date format (dd/MM/yyyy) should throw IllegalArgumentException
     */
    @Test
    public void testWrongFormat() {
        assertThrows(IllegalArgumentException.class,
                () -> Question3.compareToToday("20/01/2025"),
                "Wrong format dd/MM/yyyy should throw IllegalArgumentException");
    }

    /**
     * Test: Invalid date (month 13) should throw IllegalArgumentException
     */
    @Test
    public void testInvalidMonth() {
        assertThrows(IllegalArgumentException.class,
                () -> Question3.compareToToday("2025-13-01"),
                "Month 13 does not exist and should throw IllegalArgumentException");
    }

    /**
     * Test: Null input should throw IllegalArgumentException
     */
    @Test
    public void testNullInput() {
        assertThrows(IllegalArgumentException.class,
                () -> Question3.compareToToday(null),
                "Null input should throw IllegalArgumentException");
    }

    /**
     * Test: Empty string should throw IllegalArgumentException
     */
    @Test
    public void testEmptyString() {
        assertThrows(IllegalArgumentException.class,
                () -> Question3.compareToToday(""),
                "Empty string should throw IllegalArgumentException");
    }
}
