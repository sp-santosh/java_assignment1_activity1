/**
 * File: Question6Test.java
 * Description: JUnit 5 test class for Question6 - calculatePower().
 *              Tests positive, zero, negative, and decimal exponents.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question6Test {

    // delta is the acceptable floating-point tolerance for comparisons
    private static final double DELTA = 0.0001;

    /** Test: 2^10 = 1024 */
    @Test
    public void testPositiveExponent() {
        assertEquals(1024.0, Question6.calculatePower(2, 10), DELTA,
                "2^10 should equal 1024.0");
    }

    /** Test: Any number to the power of 0 = 1 */
    @Test
    public void testExponentZero() {
        assertEquals(1.0, Question6.calculatePower(5, 0), DELTA,
                "Any number to power 0 should equal 1.0");
    }

    /** Test: 2^-2 = 0.25 (negative exponent) */
    @Test
    public void testNegativeExponent() {
        assertEquals(0.25, Question6.calculatePower(2, -2), DELTA,
                "2^-2 should equal 0.25");
    }

    /** Test: 9^0.5 = 3.0 (square root via fractional exponent) */
    @Test
    public void testFractionalExponent() {
        assertEquals(3.0, Question6.calculatePower(9, 0.5), DELTA,
                "9^0.5 should equal 3.0 (square root of 9)");
    }

    /** Test: 0^5 = 0 */
    @Test
    public void testBaseZero() {
        assertEquals(0.0, Question6.calculatePower(0, 5), DELTA,
                "0^5 should equal 0.0");
    }

    /** Test: 1^1000 = 1 */
    @Test
    public void testBaseOne() {
        assertEquals(1.0, Question6.calculatePower(1, 1000), DELTA,
                "1^1000 should equal 1.0");
    }

    /** Test: (-2)^3 = -8 (negative base) */
    @Test
    public void testNegativeBase() {
        assertEquals(-8.0, Question6.calculatePower(-2, 3), DELTA,
                "(-2)^3 should equal -8.0");
    }
}
