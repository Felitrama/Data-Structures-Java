package BinaryTree;

public class StaticBinaryTreeADT implements BinaryTreeADT {
    private static final int MAX = 1000;

    private final int[] values;
    private final int[] left;
    private final int[] right;

    private int rootIndex;
    private int count;

    public StaticBinaryTreeADT() {
        values = new int[MAX];
        left = new int[MAX];
        right = new int[MAX];
        rootIndex = -1;
        count = 0;

        for (int i = 0; i < MAX; i++) {
            left[i] = -1;
            right[i] = -1;
        }
    }
    @Override
    public int getRoot() {
        if (rootIndex == -1) return -1;
        return values[rootIndex];
    }
    @Override
    public BinaryTreeADT getLeft() {
        if (rootIndex == -1 || left[rootIndex] == -1) {
            return new StaticBinaryTreeADT();
        }
        return subTree(left[rootIndex]);
    }
    @Override
    public BinaryTreeADT getRight() {
        if (rootIndex == -1 || right[rootIndex] == -1) {
            return new StaticBinaryTreeADT();
        }
        return subTree(right[rootIndex]);
    }

    private StaticBinaryTreeADT subTree(int index) {
        StaticBinaryTreeADT tree = new StaticBinaryTreeADT();
        copySubtree(index, tree);
        return tree;
    }

    private void copySubtree(int index, StaticBinaryTreeADT dest) {
        if (index == -1) return;
        dest.add(values[index]);
        copySubtree(left[index], dest);
        copySubtree(right[index], dest);
    }
    @Override
    public void add(int value) {
        if (count >= MAX) return;

        if (rootIndex == -1) {
            rootIndex = 0;
            values[0] = value;
            count = 1;
            return;
        }

        int current = rootIndex;
        while (true) {
            if (value < values[current]) {
                if (left[current] == -1) {
                    left[current] = count;
                    values[count] = value;
                    count++;
                    return;
                } else {
                    current = left[current];
                }
            } else if (value > values[current]) {
                if (right[current] == -1) {
                    right[current] = count;
                    values[count] = value;
                    count++;
                    return;
                } else {
                    current = right[current];
                }
            } else {
                return;
            }
        }
    }
    @Override
    public void remove(int value) {
        rootIndex = removeRecursive(rootIndex, value);
    }

    private int removeRecursive(int index, int value) {
        if (index == -1) return -1;

        if (value < values[index]) {
            left[index] = removeRecursive(left[index], value);
        } else if (value > values[index]) {
            right[index] = removeRecursive(right[index], value);
        } else {
            // Case 1: no children
            if (left[index] == -1 && right[index] == -1) {
                return -1;
            }
            // Case 2: one child
            else if (left[index] == -1) {
                return right[index];
            } else if (right[index] == -1) {
                return left[index];
            }
            // Case 3: two children
            else {
                int minIndex = findMin(right[index]);
                values[index] = values[minIndex];
                right[index] = removeRecursive(right[index], values[minIndex]);
            }
        }
        return index;
    }
    private int findMin(int index) {
        while (left[index] != -1) {
            index = left[index];
        }
        return index;
    }
    @Override
    public boolean isEmpty() {
        return rootIndex == -1;
    }

}
