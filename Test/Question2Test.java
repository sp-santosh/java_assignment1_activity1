/**
 * File: Question2Test.java
 * Description: JUnit 5 test class for Question2 - isLeapYear().
 *              Tests all four leap year rules and invalid inputs.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question2Test {

    // ===================== VALID INPUT TESTS =====================

    /**
     * Test: Year divisible by 400 → must be a leap year
     * 2000 is divisible by 400, so it IS a leap year
     */
    @Test
    public void testDivisibleBy400() {
        assertTrue(Question2.isLeapYear(2000),
                "2000 is divisible by 400 and should be a leap year");
    }

    /**
     * Test: Year divisible by 100 but NOT 400 → NOT a leap year
     * 1900 is divisible by 100 but not 400, so it is NOT a leap year
     */
    @Test
    public void testDivisibleBy100NotBy400() {
        assertFalse(Question2.isLeapYear(1900),
                "1900 is divisible by 100 but not 400, should NOT be a leap year");
    }

    /**
     * Test: Year divisible by 4 but NOT 100 → IS a leap year
     * 2024 is divisible by 4 but not 100, so it IS a leap year
     */
    @Test
    public void testDivisibleBy4NotBy100() {
        assertTrue(Question2.isLeapYear(2024),
                "2024 is divisible by 4 but not 100, should be a leap year");
    }

    /**
     * Test: Year not divisible by 4 → NOT a leap year
     * 2023 is not divisible by 4, so it is NOT a leap year
     */
    @Test
    public void testNotDivisibleBy4() {
        assertFalse(Question2.isLeapYear(2023),
                "2023 is not divisible by 4, should NOT be a leap year");
    }

    /**
     * Test: Year 1600 (divisible by 400) → IS a leap year
     */
    @Test
    public void test1600() {
        assertTrue(Question2.isLeapYear(1600),
                "1600 is divisible by 400 and should be a leap year");
    }

    /**
     * Test: Year 1800 (divisible by 100, not 400) → NOT a leap year
     */
    @Test
    public void test1800() {
        assertFalse(Question2.isLeapYear(1800),
                "1800 is divisible by 100 but not 400, should NOT be a leap year");
    }

    /**
     * Test: Year 2020 (divisible by 4, not 100) → IS a leap year
     */
    @Test
    public void test2020() {
        assertTrue(Question2.isLeapYear(2020),
                "2020 is divisible by 4 but not 100, should be a leap year");
    }

    // ===================== INVALID INPUT TESTS =====================

    /**
     * Test: Zero is not a valid year → should throw IllegalArgumentException
     */
    @Test
    public void testZeroYear() {
        assertThrows(IllegalArgumentException.class,
                () -> Question2.isLeapYear(0),
                "Year 0 should throw IllegalArgumentException");
    }

    /**
     * Test: Negative year → should throw IllegalArgumentException
     */
    @Test
    public void testNegativeYear() {
        assertThrows(IllegalArgumentException.class,
                () -> Question2.isLeapYear(-4),
                "Negative year should throw IllegalArgumentException");
    }
}
