/**
 * A list of integers in ascending order.
 * The constructor fills the list with the values 0 .. size - 1.
 */
public class SortedIntegerList {

    private final int[] elements;

    /**
     * Creates a list with the given number of elements and fills it with 0 .. size - 1.
     *
     * @param size
     *            the number of elements in the list.
     */
    public SortedIntegerList(int size) {
        elements = new int[size];
        for (int i = 0; i < size; i++) {
            elements[i] = i;
        }
    }

    /**
     * Returns the element at the given position in the list.
     *
     * @param position
     *            the position of the list element to be returned.
     * @return the element at the given position in the list.
     *
     * @throws IndexOutOfBoundsException
     *             the exception is thrown if the given position
     *             is outside the bounds of the list.
     */
    public int getElement(int position) throws IndexOutOfBoundsException {
        if (position < 0 || position >= elements.length) {
            throw new IndexOutOfBoundsException("Position " + position
                    + " is outside the bounds 0.." + (elements.length - 1));
        }
        return elements[position];
    }
}
