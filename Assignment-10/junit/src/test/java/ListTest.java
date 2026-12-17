import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class ListTest {
    static SortedIntegerList list;

    @BeforeAll
    public static void setup() {
        // allocate list with 100 elements with values 0..99
        list = new SortedIntegerList(100);
    }

    // Equivalence class 1: valid positions 0..99
    @Test
    public void validPositionInTheMiddle() {
        assertEquals(50, list.getElement(50));
    }

    @Test
    public void lowerBoundFirstElement() {
        assertEquals(0, list.getElement(0));
    }

    @Test
    public void justAboveLowerBound() {
        assertEquals(1, list.getElement(1));
    }

    @Test
    public void justBelowUpperBound() {
        assertEquals(98, list.getElement(98));
    }

    @Test
    public void upperBoundLastElement() {
        assertEquals(99, list.getElement(99));
    }

    // Equivalence class 2: invalid positions below 0
    @Test
    public void negativePosition() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.getElement(-50));
    }

    @Test
    public void justBelowLowerBound() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.getElement(-1));
    }

    @Test
    public void smallestPossibleInt() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.getElement(Integer.MIN_VALUE));
    }

    // Equivalence class 3: invalid positions above 99
    @Test
    public void positionTooLarge() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.getElement(150));
    }

    @Test
    public void justAboveUpperBound() {
        assertThrows(IndexOutOfBoundsException.class, () -> list.getElement(100));
    }

    @Test
    public void largestPossibleInt() {
        assertThrows(IndexOutOfBoundsException.class,
                () -> list.getElement(Integer.MAX_VALUE));
    }
}
