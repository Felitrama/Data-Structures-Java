package SimpleDictionary;

import Set.StaticSetADT;
import Set.SetADT;

public class StaticSimpleDictionaryADT implements SimpleDictionaryADT {
    private static final int MAX = 1000; // max capacity
    private final int[] keys;
    private final int[] values;
    private int count;

    public StaticSimpleDictionaryADT() {
        keys = new int[MAX];
        values = new int[MAX];
        count = 0;
    }

    @Override
    public void add(int key, int value) {
        for (int i = 0; i < count; i++) {
            if (keys[i] == key) {
                values[i] = value;
                return;
            }
        }
        if (count < MAX) {
            keys[count] = key;
            values[count] = value;
            count++;
        }
    }

    @Override
    public void remove(int key) {
        for (int i = 0; i < count; i++) {
            if (keys[i] == key) {

                keys[i] = keys[count - 1];
                values[i] = values[count - 1];
                count--;
                return;
            }
        }
    }

    @Override
    public int get(int key) {
        for (int i = 0; i < count; i++) {
            if (keys[i] == key) {
                return values[i];
            }
        }
        throw new RuntimeException("Key not found: " + key);
    }

    @Override
    public SetADT getKeys() {
        SetADT result = new StaticSetADT();
        for (int i = 0; i < count; i++) {
            result.add(keys[i]);
        }
        return result;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }
}
