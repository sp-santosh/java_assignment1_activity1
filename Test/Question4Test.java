/**
 * File: Question4Test.java
 * Description: JUnit 5 test class for Question4 - findMedian().
 *              Tests various orderings, equal numbers, negatives, and decimals.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question4Test {

    // ===================== VALID INPUT TESTS =====================

    /**
     * Test: Ascending order (1, 2, 3) → median is 2
     */
    @Test
    public void testAscendingOrder() {
        assertEquals(2.0, Question4.findMedian(1, 2, 3),
                "Median of 1,2,3 should be 2.0");
    }

    /**
     * Test: Descending order (3, 2, 1) → median is 2
     */
    @Test
    public void testDescendingOrder() {
        assertEquals(2.0, Question4.findMedian(3, 2, 1),
                "Median of 3,2,1 should be 2.0");
    }

    /**
     * Test: Mixed order (3, 1, 2) → median is 2
     */
    @Test
    public void testMixedOrder() {
        assertEquals(2.0, Question4.findMedian(3, 1, 2),
                "Median of 3,1,2 should be 2.0");
    }

    /**
     * Test: All equal numbers (5, 5, 5) → median is 5
     */
    @Test
    public void testAllEqual() {
        assertEquals(5.0, Question4.findMedian(5, 5, 5),
                "Median of 5,5,5 should be 5.0");
    }

    /**
     * Test: Two equal numbers (3, 3, 1) → median is 3
     */
    @Test
    public void testTwoEqual() {
        assertEquals(3.0, Question4.findMedian(3, 3, 1),
                "Median of 3,3,1 should be 3.0");
    }

    /**
     * Test: Negative numbers (-5, -1, -3) → median is -3
     */
    @Test
    public void testNegativeNumbers() {
        assertEquals(-3.0, Question4.findMedian(-5, -1, -3),
                "Median of -5,-1,-3 should be -3.0");
    }

    /**
     * Test: Mixed positive and negative (-1, 0, 1) → median is 0
     */
    @Test
    public void testMixedPositiveNegative() {
        assertEquals(0.0, Question4.findMedian(-1, 0, 1),
                "Median of -1,0,1 should be 0.0");
    }

    /**
     * Test: Decimal values (1.5, 2.5, 3.5) → median is 2.5
     */
    @Test
    public void testDecimalValues() {
        assertEquals(2.5, Question4.findMedian(1.5, 2.5, 3.5),
                "Median of 1.5,2.5,3.5 should be 2.5");
    }

    /**
     * Test: Large numbers (10, 3, 7) → median is 7
     */
    @Test
    public void testLargeNumbers() {
        assertEquals(7.0, Question4.findMedian(10, 3, 7),
                "Median of 10,3,7 should be 7.0");
    }
}
