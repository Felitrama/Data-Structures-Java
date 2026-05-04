package MultipleDictionary;

import Set.SetADT;

public interface MultipleDictionaryADT {
    /**
     * Description: Adds an element to the structure. Precondition: None, accepts duplicate values.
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
    int[] get(int key);

    /**
     * Description: Returns the set of keys. Precondition: None.
     */
    SetADT getKeys();

    /**
     * Description: Checks whether the structure has values or not. Precondition: None.
     */
    boolean isEmpty();

    /**
     * Description: Removes the element from the structure, if it does not exist it does nothing. Precondition: The
     * structure must have elements and they must exist.
     */
    void remove(int key, int value);
}