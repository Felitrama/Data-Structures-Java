package Queue;

public class StaticQueueADT implements QueueADT {
    private static final int CAPACITY = 100;
    private int[] queue;
    private int start;
    private int end;
    private int count;

    public StaticQueueADT() {
        queue = new int[CAPACITY];
        start = 0;
        end = 0;
        count = 0;
    }

    @Override
    public int getElement() {
        if (isEmpty()) {
            return -1;
        }
        return queue[start];
    }

    @Override
    public void add(int value) {
        if (count < CAPACITY) {
            queue[end] = value;
            end = (end + 1) % CAPACITY;
            count++;
        }
    }

    @Override
    public void remove() {
        if (!isEmpty()) {
            start = (start + 1) % CAPACITY;
            count--;
        }
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }
}