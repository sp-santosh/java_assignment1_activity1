/**
 * File: Question4.java
 * Description: Finds the median value among three given numbers.
 *              The median is the middle value when numbers are sorted.
 *
 * Approach: Use conditional logic to find which of the three
 *           numbers lies between the other two.
 */
public class Question4 {

    /**
     * Returns the median of three double values.
     *
     * @param a - first number
     * @param b - second number
     * @param c - third number
     * @return the median (middle) value among the three numbers
     */
    public static double findMedian(double a, double b, double c) {

        // Check if b lies between a and c (either a<=b<=c OR c<=b<=a)
        if ((a <= b && b <= c) || (c <= b && b <= a)) {
            return b; // b is the middle value
        }

        // Check if a lies between b and c (either b<=a<=c OR c<=a<=b)
        if ((b <= a && a <= c) || (c <= a && a <= b)) {
            return a; // a is the middle value
        }

        // If neither a nor b is the median, then c must be the middle value
        return c;
    }

    /**
     * Main method to demonstrate the findMedian function.
     */
    public static void main(String[] args) {
        System.out.println("Median of (1,2,3): " + findMedian(1, 2, 3)); // 2.0
        System.out.println("Median of (3,1,2): " + findMedian(3, 1, 2)); // 2.0
        System.out.println("Median of (5,5,5): " + findMedian(5, 5, 5)); // 5.0
        System.out.println("Median of (10,3,7):" + findMedian(10, 3, 7)); // 7.0
        System.out.println("Median of (-1,0,1):" + findMedian(-1, 0, 1)); // 0.0
    }
}
