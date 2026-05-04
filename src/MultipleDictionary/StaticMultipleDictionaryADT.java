package MultipleDictionary;

import Set.SetADT;
import Set.StaticSetADT;

public class StaticMultipleDictionaryADT implements MultipleDictionaryADT {
    private static final int MAX = 1000;
    private final int[] keys;
    private final int[] values;
    private int count;

    public StaticMultipleDictionaryADT() {
        keys = new int[MAX];
        values = new int[MAX];
        count = 0;
    }
    @Override
    public void add(int key, int value) {
        if (count < MAX) {
            keys[count] = key;
            values[count] = value;
            count++;
        }
    }
    @Override
    public void remove(int key) {
        int i = 0;
        while (i < count) {
            if (keys[i] == key) {
                // Replace with last element
                keys[i] = keys[count - 1];
                values[i] = values[count - 1];
                count--;
            } else {
                i++;
            }
        }
    }
    @Override
    public void remove(int key, int value) {
        for (int i = 0; i < count; i++) {
            if (keys[i] == key && values[i] == value) {
                keys[i] = keys[count - 1];
                values[i] = values[count - 1];
                count--;
                return;
            }
        }
    }
    @Override
    public int[] get(int key) {
        int cantidad = 0;

        for (int i = 0; i < count; i++) {
            if (keys[i] == key) {
                cantidad++;
            }
        }

        if (cantidad == 0) {
            throw new RuntimeException("Clave no encontrada: " + key);
        }

        int[] result = new int[cantidad];
        int pos = 0;
        for (int i = 0; i < count; i++) {
            if (keys[i] == key) {
                result[pos] = values[i];
                pos++;
            }
        }

        return result;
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
