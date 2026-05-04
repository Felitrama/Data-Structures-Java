package PriorityQueue;

public class StaticPriorityQueueADT implements PriorityQueueADT {
    private static final int CAPACITY = 100;
    private int[] values;
    private int[] priorities;
    private int count;

    public StaticPriorityQueueADT() {
        values = new int[CAPACITY];
        priorities = new int[CAPACITY];
        count = 0;
    }

    @Override
    public int getElement() {
        if (isEmpty()) {
            return -1;
        }
        int position = getHighestPriorityIndex();
        return values[position];
    }

    @Override
    public int getPriority() {
        if (isEmpty()) {
            return -1;
        }
        int position = getHighestPriorityIndex();
        return priorities[position];
    }

    @Override
    public void add(int value, int priority) {
        if (count < CAPACITY) {
            values[count] = value;
            priorities[count] = priority;
            count++;
        }
    }

    @Override
    public void remove() {
        if (!isEmpty()) {
            int position = getHighestPriorityIndex();
            for (int i = position; i < count - 1; i++) {
                values[i] = values[i + 1];
                priorities[i] = priorities[i + 1];
            }
            count--;
        }
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    private int getHighestPriorityIndex() {
        int position = 0;
        for (int i = 1; i < count; i++) {
            if (priorities[i] > priorities[position]) {
                position = i;
            }
        }
        return position;
    }
}