package edu.lab.invariants;

import java.util.Arrays;

public class SortedIntList {
    private int[] data = new int[4];
    private int size = 0;

    public void insert(int value) {
        int oldSize = size;
        ensureCapacity();
        int pos = findInsertPosition(value);
        System.arraycopy(data, pos, data, pos + 1, size - pos);
        data[pos] = value;
        size++;
        assert size == oldSize + 1 : "size must grow by one";
        checkInvariant();
    }

    public int get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("index " + index + ", size " + size);
        }
        return data[index];
    }

    public int size() {
        return size;
    }

    boolean isSorted() {
        for (int i = 1; i < size; i++) {
            if (data[i - 1] > data[i]) return false;
        }
        return true;
    }

    private void checkInvariant() {
        assert isSorted() : "list must remain sorted: "
                + Arrays.toString(Arrays.copyOf(data, size));
    }

    private int findInsertPosition(int value) {
        int pos = 0;
        while (pos < size && data[pos] < value) pos++;
        assert pos >= 0 && pos <= size : "position out of range: " + pos;
        return pos;
    }

    private void ensureCapacity() {
        if (size == data.length) data = Arrays.copyOf(data, size * 2);
    }
}