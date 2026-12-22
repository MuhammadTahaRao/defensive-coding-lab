package edu.lab.invariants;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SortedIntListTest {

    @Test
    void insertMaintainsSortedOrder() {
        SortedIntList list = new SortedIntList();
        list.insert(5);
        list.insert(1);
        list.insert(9);
        list.insert(3);
        assertEquals(4, list.size());
        assertTrue(list.isSorted());
        assertEquals(1, list.get(0));
        assertEquals(3, list.get(1));
        assertEquals(5, list.get(2));
        assertEquals(9, list.get(3));
    }

    @Test
    void getOutOfBoundsThrowsException() {
        SortedIntList list = new SortedIntList();
        list.insert(10);
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(99));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
    }
}