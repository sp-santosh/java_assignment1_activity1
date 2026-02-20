/**
 * File: Question7Test.java
 * Description: JUnit 5 test class for Question7 - countPrimes().
 *              Tests boundary cases (1, 2), known ranges, and invalid input.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question7Test {

    /** Test: N=1 → 0 primes (no prime numbers below 2) */
    @Test
    public void testN1() {
        assertEquals(0, Question7.countPrimes(1),
                "There are no primes between 1 and 1");
    }

    /** Test: N=2 → 1 prime (only 2 is prime) */
    @Test
    public void testN2() {
        assertEquals(1, Question7.countPrimes(2),
                "There is exactly 1 prime (2) up to 2");
    }

    /** Test: N=10 → 4 primes: 2, 3, 5, 7 */
    @Test
    public void testN10() {
        assertEquals(4, Question7.countPrimes(10),
                "Primes up to 10 are: 2,3,5,7 → 4 primes");
    }

    /** Test: N=20 → 8 primes: 2,3,5,7,11,13,17,19 */
    @Test
    public void testN20() {
        assertEquals(8, Question7.countPrimes(20),
                "Primes up to 20 are: 2,3,5,7,11,13,17,19 → 8 primes");
    }

    /** Test: N=100 → 25 known primes */
    @Test
    public void testN100() {
        assertEquals(25, Question7.countPrimes(100),
                "There are exactly 25 primes up to 100");
    }

    /** Test: N=3 → 2 primes: 2, 3 */
    @Test
    public void testN3() {
        assertEquals(2, Question7.countPrimes(3),
                "Primes up to 3 are: 2,3 → 2 primes");
    }

    /** Test: Negative N should throw IllegalArgumentException */
    @Test
    public void testNegativeN() {
        assertThrows(IllegalArgumentException.class,
                () -> Question7.countPrimes(-5),
                "Negative N should throw IllegalArgumentException");
    }

    /** Test: N=0 should throw IllegalArgumentException */
    @Test
    public void testZeroN() {
        assertThrows(IllegalArgumentException.class,
                () -> Question7.countPrimes(0),
                "N=0 should throw IllegalArgumentException");
    }
}
