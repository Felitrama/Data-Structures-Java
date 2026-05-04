package BinaryTree;

public interface BinaryTreeADT {
    /**
     * Description: Returns the node value.
     */
    int getRoot();

    /**
     * Description: Returns the left node. Precondition: None, since it can be null if it is a leaf.
     */
    BinaryTreeADT getLeft();

    /**
     * Description: Returns the right node. Precondition: None, since it can be null if it is a leaf.
     */
    BinaryTreeADT getRight();

    /**
     * Description: Adds an element to the structure. Precondition: The structure must not exceed its capacity.
     */
    void add(int value);

    /**
     * Description: Removes the element from the structure. Precondition: The structure must have elements and the value
     * must exist.
     */
    void remove(int value);

    /**
     * Description: Checks whether the structure has values or not. Precondition: None.
     */
    boolean isEmpty();
}