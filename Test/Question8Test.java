/**
 * File: Question8Test.java
 * Description: JUnit 5 test class for Question8 - countHalvings().
 *              Tests powers of 2, non-powers, decimals, and invalid inputs.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question8Test {

    /** Test: 8 → 4 → 2 → 1 → 0.5 → halved 4 times */
    @Test
    public void testEight() {
        assertEquals(4, Question8.countHalvings(8),
                "8 should be halved 4 times to go below 1");
    }

    /** Test: 1 → 0.5 → halved 1 time */
    @Test
    public void testOne() {
        assertEquals(1, Question8.countHalvings(1),
                "1 should be halved 1 time to go below 1");
    }

    /** Test: 16 → 8 → 4 → 2 → 1 → 0.5 → halved 5 times */
    @Test
    public void testSixteen() {
        assertEquals(5, Question8.countHalvings(16),
                "16 should be halved 5 times to go below 1");
    }

    /** Test: 2 → 1 → 0.5 → halved 2 times */
    @Test
    public void testTwo() {
        assertEquals(2, Question8.countHalvings(2),
                "2 should be halved 2 times to go below 1");
    }

    /** Test: 100 → eventually below 1 after 7 halvings */
    @Test
    public void testHundred() {
        assertEquals(7, Question8.countHalvings(100),
                "100 should require 7 halvings to go below 1");
    }

    /** Test: Negative number should throw IllegalArgumentException */
    @Test
    public void testNegativeNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> Question8.countHalvings(-5),
                "Negative number should throw IllegalArgumentException");
    }

    /** Test: Zero should throw IllegalArgumentException */
    @Test
    public void testZero() {
        assertThrows(IllegalArgumentException.class,
                () -> Question8.countHalvings(0),
                "Zero should throw IllegalArgumentException");
    }
}
