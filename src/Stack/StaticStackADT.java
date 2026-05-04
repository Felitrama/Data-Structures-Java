package Stack;

public class StaticStackADT implements StackADT {
    private static final int CAPACITY = 100;
    private int[] stack;
    private int top;

    public StaticStackADT() {
        stack = new int[CAPACITY];
        top = 0;
    }

    @Override
    public int getElement() {
        if (isEmpty()) {
            return -1;
        }
        return stack[top - 1];
    }

    @Override
    public void add(int value) {
        if (top < CAPACITY) {
            stack[top] = value;
            top++;
        }
    }

    @Override
    public void remove() {
        if (!isEmpty()) {
            top--;
        }
    }

    @Override
    public boolean isEmpty() {
        return top == 0;
    }
}