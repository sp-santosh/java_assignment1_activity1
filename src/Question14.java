/**
 * File: Question14.java
 * Description: Calculates the average (arithmetic mean) of all numbers
 *              stored in a given ArrayList of Double values.
 *
 * Formula: average = sum of all elements / number of elements
 */
import java.util.ArrayList;

public class Question14 {

    /**
     * Calculates the average value of a given ArrayList of Double values.
     *
     * @param numbers - ArrayList containing Double values
     * @return the arithmetic mean as a double
     * @throws IllegalArgumentException if the list is null or empty
     */
    public static double calculateAverage(ArrayList<Double> numbers) {

        // Validate that the list is not null
        if (numbers == null) {
            throw new IllegalArgumentException("ArrayList must not be null.");
        }

        // Validate that the list has at least one element (avoid division by zero)
        if (numbers.isEmpty()) {
            throw new IllegalArgumentException(
                    "ArrayList must not be empty. Cannot compute average of 0 elements.");
        }

        // Sum all elements in the list
        double sum = 0.0;
        for (double num : numbers) {
            sum += num;
        }

        // Divide total sum by count of elements to get the arithmetic mean
        return sum / numbers.size();
    }

    /**
     * Main method to demonstrate the calculateAverage function.
     */
    public static void main(String[] args) {
        ArrayList<Double> nums = new ArrayList<>();
        nums.add(10.0);
        nums.add(20.0);
        nums.add(30.0);
        nums.add(40.0);

        // Expected: (10 + 20 + 30 + 40) / 4 = 25.0
        System.out.println("Average: " + calculateAverage(nums)); // 25.0

        ArrayList<Double> single = new ArrayList<>();
        single.add(42.0);
        System.out.println("Average of single element: " + calculateAverage(single)); // 42.0
    }
}
