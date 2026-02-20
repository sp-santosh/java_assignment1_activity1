/**
 * File: Question14Test.java
 * Description: JUnit 5 test class for Question14 - calculateAverage().
 *              Tests standard inputs, single element, negative numbers,
 *              decimals, and invalid inputs.
 */
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

public class Question14Test {

    private static final double DELTA = 0.0001;

    /** Test: Average of {10, 20, 30, 40} = 25.0 */
    @Test
    public void testStandardAverage() {
        ArrayList<Double> nums = new ArrayList<>();
        nums.add(10.0); nums.add(20.0); nums.add(30.0); nums.add(40.0);
        assertEquals(25.0, Question14.calculateAverage(nums), DELTA,
                "Average of {10,20,30,40} should be 25.0");
    }

    /** Test: Average of a single element {42.0} = 42.0 */
    @Test
    public void testSingleElement() {
        ArrayList<Double> nums = new ArrayList<>();
        nums.add(42.0);
        assertEquals(42.0, Question14.calculateAverage(nums), DELTA,
                "Average of a single element {42.0} should be 42.0");
    }

    /** Test: Average of {-10, 10} = 0.0 (negatives cancel) */
    @Test
    public void testNegativeNumbers() {
        ArrayList<Double> nums = new ArrayList<>();
        nums.add(-10.0);
        nums.add(10.0);
        assertEquals(0.0, Question14.calculateAverage(nums), DELTA,
                "Average of {-10, 10} should be 0.0");
    }

    /** Test: Average of {1.5, 2.5, 3.5} = 2.5 */
    @Test
    public void testDecimalAverage() {
        ArrayList<Double> nums = new ArrayList<>();
        nums.add(1.5); nums.add(2.5); nums.add(3.5);
        assertEquals(2.5, Question14.calculateAverage(nums), DELTA,
                "Average of {1.5, 2.5, 3.5} should be 2.5");
    }

    /** Test: All same values {5, 5, 5} = 5.0 */
    @Test
    public void testAllSameValues() {
        ArrayList<Double> nums = new ArrayList<>();
        nums.add(5.0); nums.add(5.0); nums.add(5.0);
        assertEquals(5.0, Question14.calculateAverage(nums), DELTA,
                "Average of all 5s should be 5.0");
    }

    /** Test: Null list → IllegalArgumentException */
    @Test
    public void testNullList() {
        assertThrows(IllegalArgumentException.class,
                () -> Question14.calculateAverage(null),
                "Null list should throw IllegalArgumentException");
    }

    /** Test: Empty list → IllegalArgumentException */
    @Test
    public void testEmptyList() {
        assertThrows(IllegalArgumentException.class,
                () -> Question14.calculateAverage(new ArrayList<>()),
                "Empty list should throw IllegalArgumentException");
    }
}
