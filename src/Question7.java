/**
 * File: Question7.java
 * Description: Counts how many prime numbers exist between 1 and N (inclusive).
 *              A prime number is a number greater than 1 that has no divisors
 *              other than 1 and itself.
 *
 * Algorithm: Sieve of Eratosthenes - an efficient algorithm that marks
 *            multiples of each prime as non-prime starting from 2.
 */
import java.util.Arrays;

public class Question7 {

    /**
     * Counts all prime numbers from 1 to N inclusive.
     *
     * @param n - the upper bound (must be >= 1)
     * @return count of prime numbers between 1 and N
     * @throws IllegalArgumentException if n is less than 1
     */
    public static int countPrimes(int n) {

        // N must be at least 1 to be meaningful
        if (n < 1) {
            throw new IllegalArgumentException(
                    "N must be >= 1. Received: " + n);
        }

        // There are no primes below 2
        if (n < 2) return 0;

        // Create a boolean array where index represents the number
        // Initially assume all numbers are prime (true)
        boolean[] isPrime = new boolean[n + 1];
        Arrays.fill(isPrime, true);

        // 0 and 1 are NOT prime numbers by definition
        isPrime[0] = false;
        isPrime[1] = false;

        // Sieve: for each number i starting from 2,
        // mark all multiples of i (starting from i*i) as NOT prime
        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                // Mark all multiples of i as composite (not prime)
                for (int multiple = i * i; multiple <= n; multiple += i) {
                    isPrime[multiple] = false;
                }
            }
        }

        // Count all positions still marked as prime
        int count = 0;
        for (boolean prime : isPrime) {
            if (prime) count++;
        }

        return count;
    }

    /**
     * Main method to demonstrate the countPrimes function.
     */
    public static void main(String[] args) {
        System.out.println("Primes up to 10:  " + countPrimes(10));  // 4 → (2,3,5,7)
        System.out.println("Primes up to 1:   " + countPrimes(1));   // 0
        System.out.println("Primes up to 20:  " + countPrimes(20));  // 8
        System.out.println("Primes up to 100: " + countPrimes(100)); // 25
    }
}
