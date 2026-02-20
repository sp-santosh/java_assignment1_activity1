/**
 * File: Question11Test.java
 * Description: JUnit 5 test class for Question11 - reverseConcat().
 *              Tests multiple elements, single element, null, and empty array.
 */
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class Question11Test {

    /** Test: {"a","b","c","d"} → "dcba" */
    @Test
    public void testReverseLetters() {
        String[] arr = {"a", "b", "c", "d"};
        assertEquals("dcba", Question11.reverseConcat(arr),
                "Reversed letters should be 'dcba'");
    }

    /** Test: {"Hello", " ", "World"} → "World Hello" */
    @Test
    public void testReverseWords() {
        String[] arr = {"Hello", " ", "World"};
        assertEquals("World Hello", Question11.reverseConcat(arr),
                "Reversed words should be 'World Hello'");
    }

    /** Test: Single element array → returns the same element */
    @Test
    public void testSingleElement() {
        String[] arr = {"only"};
        assertEquals("only", Question11.reverseConcat(arr),
                "Single element array should return the element itself");
    }

    /** Test: {"1","2","3"} → "321" */
    @Test
    public void testReverseNumbers() {
        String[] arr = {"1", "2", "3"};
        assertEquals("321", Question11.reverseConcat(arr),
                "Reversed number strings should be '321'");
    }

    /** Test: Null array → IllegalArgumentException */
    @Test
    public void testNullArray() {
        assertThrows(IllegalArgumentException.class,
                () -> Question11.reverseConcat(null),
                "Null array should throw IllegalArgumentException");
    }

    /** Test: Empty array → IllegalArgumentException */
    @Test
    public void testEmptyArray() {
        assertThrows(IllegalArgumentException.class,
                () -> Question11.reverseConcat(new String[]{}),
                "Empty array should throw IllegalArgumentException");
    }
}
