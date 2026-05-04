package Stack;

public interface StackADT {
    /**
     * Description: Returns the last element of the structure.
     * Precondition: The structure must have elements.
     */
    int getElement();

    /**
     * Description: Adds an element to the end of the structure.
     * Precondition: The structure must not exceed its capacity.
     */
    void add(int value);

    /**
     * Description: Removes the last existing element.
     * Precondition: The structure must have elements.
     */
    void remove();

    /**
     * Description: Checks whether the structure has values or not.
     * Precondition: None.
     */
    boolean isEmpty();
}