package Set;

public interface SetADT {
    /**
     * Description: Returns true if the value exists in the set. Precondition: None.
     */
    boolean exist(int value);

    /**
     * Description: Returns a random element from the structure. Precondition: The structure must have elements.
     */
    int choose();

    /**
     * Description: Adds an element to the structure. Precondition: The structure must not exceed its capacity. It
     * cannot have duplicates.
     */
    void add(int value);

    /**
     * Description: Removes the element from the structure, if it does not exist it does nothing. Precondition: The
     * structure must have elements.
     */
    void remove(int element);

    /**
     * Description: Checks whether the structure has values or not. Precondition: None.
     */
    boolean isEmpty();
}