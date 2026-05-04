package LinkedList;

// This interface represents the Linked List ADT.
public interface LinkedListADT {

    /**
     * Description: Adds the element to the list.
     * Precondition: None.
     */
    void add(int value);

    /**
     * Description: Adds the element at an index.
     * Precondition: None.
     */
    void insert(int index, int value);

    /**
     * Description: Removes the element at an index.
     * Precondition: The index must exist.
     */
    void remove(int index);

    /**
     * Description: Returns the element at an index.
     * Precondition: The index must exist.
     */
    int get(int index);

    /**
     * Description: Returns the size of the list.
     * Precondition: None.
     */
    int size();

    /**
     * Description: Checks whether the structure has values or not.
     * Precondition: None.
     */
    boolean isEmpty();
}