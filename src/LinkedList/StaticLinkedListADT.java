package LinkedList;

public class StaticLinkedListADT implements LinkedListADT {
    private static final int CAPACITY = 100;
    private int[] values;
    private int[] next;
    private int start;
    private int count;
    private int free;

    public StaticLinkedListADT() {
        values = new int[CAPACITY];
        next = new int[CAPACITY];

        for (int i = 0; i < CAPACITY; i++) {
            next[i] = i + 1;
        }

        next[CAPACITY - 1] = -1;
        start = -1;
        count = 0;
        free = 0;
    }

    @Override
    public void add(int value) {
        insert(count, value);
    }

    @Override
    public void insert(int index, int value) {
        if (index < 0 || index > count || free == -1) {
            return;
        }

        int newNode = free;
        free = next[free];
        values[newNode] = value;

        if (index == 0) {
            next[newNode] = start;
            start = newNode;
        } else {
            int current = start;

            for (int i = 0; i < index - 1; i++) {
                current = next[current];
            }

            next[newNode] = next[current];
            next[current] = newNode;
        }

        count++;
    }

    @Override
    public void remove(int index) {
        if (index < 0 || index >= count || start == -1) {
            return;
        }

        int removed;

        if (index == 0) {
            removed = start;
            start = next[start];
        } else {
            int current = start;

            for (int i = 0; i < index - 1; i++) {
                current = next[current];
            }

            removed = next[current];
            next[current] = next[removed];
        }

        next[removed] = free;
        free = removed;
        count--;
    }

    @Override
    public int get(int index) {
        if (index < 0 || index >= count || start == -1) {
            return -1;
        }

        int current = start;

        for (int i = 0; i < index; i++) {
            current = next[current];
        }

        return next[current];
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }
}