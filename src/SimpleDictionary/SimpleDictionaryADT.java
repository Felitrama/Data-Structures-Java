package SimpleDictionary;

import Set.SetADT;

public interface SimpleDictionaryADT {
    /**
     * Description: Adds an element to the structure. Precondition: The structure must not exceed its capacity. If the
     * value exists, it overwrites the content.
     */
    void add(int key, int value);

    /**
     * Description: Removes the element from the structure, if it does not exist it does nothing. Precondition: The
     * structure must have elements.
     */
    void remove(int key);

    /**
     * Description: Returns the value of a key. Precondition: The structure must have elements and the key must exist.
     */
    int get(int key);

    /**
     * Description: Returns the set of keys. Precondition: None.
     */
    SetADT getKeys();

    /**
     * Description: Checks whether the structure has values or not. Precondition: None.
     */
    boolean isEmpty();
}