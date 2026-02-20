/**
 * File: Question6.java
 * Description: Calculates the result of raising a base number (e)
 *              to the power of an exponent (x), i.e., e^x.
 *              Uses Java's built-in Math.pow() method.
 */
public class Question6 {

    /**
     * Calculates base raised to the power of exponent.
     *
     * @param base     - the base number (e)
     * @param exponent - the exponent (x)
     * @return the result of base^exponent as a double
     */
    public static double calculatePower(double base, double exponent) {
        // Math.pow(a, b) computes a raised to the power b
        // It handles negative exponents, decimals, and zero correctly
        return Math.pow(base, exponent);
    }

    /**
     * Main method to demonstrate the calculatePower function.
     */
    public static void main(String[] args) {
        System.out.println("2^10  = " + calculatePower(2, 10));   // 1024.0
        System.out.println("3^0   = " + calculatePower(3, 0));    // 1.0
        System.out.println("2^-2  = " + calculatePower(2, -2));   // 0.25
        System.out.println("5^3   = " + calculatePower(5, 3));    // 125.0
        System.out.println("9^0.5 = " + calculatePower(9, 0.5));  // 3.0 (square root)
    }
}
