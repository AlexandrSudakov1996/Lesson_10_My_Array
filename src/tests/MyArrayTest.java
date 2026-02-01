package tests;

import methods.MyArray;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


public class MyArrayTest {

    @Test
    void testAdd() {
        MyArray<Integer> arr = new MyArray<>();
        assertTrue(arr.add(10));
        assertTrue(arr.add(20));
        assertEquals(2, arr.size());
        assertEquals(10, arr.get(0));
        assertEquals(20, arr.get(1));
    }

    @Test
    void testAddNull() {
        MyArray<Integer> arr = new MyArray<>();
        assertFalse(arr.add(null));
        assertEquals(0, arr.size());
    }

    @Test
    void testAddByIndex() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);
        arr.add(3);
        arr.add(5);

        assertTrue(arr.add(1, 2)); // вставка в середину

        assertEquals(4, arr.size());
        assertEquals(1, arr.get(0));
        assertEquals(2, arr.get(1));
        assertEquals(3, arr.get(2));
        assertEquals(5, arr.get(3));
    }

    @Test
    void testAddByIndexInvalid() {
        MyArray<Integer> arr = new MyArray<>();
        assertFalse(arr.add(-1, 10));
        assertFalse(arr.add(5, 10));
    }

    @Test
    void testIndexOf() {
        MyArray<String> arr = new MyArray<>();
        arr.add("A");
        arr.add("B");
        arr.add("C");

        assertEquals(1, arr.indexOf("B"));
        assertEquals(-1, arr.indexOf("Z"));
    }

    @Test
    void testLastIndexOf() {
        MyArray<String> arr = new MyArray<>();
        arr.add("A");
        arr.add("B");
        arr.add("A");

        assertEquals(2, arr.lastIndexOF("A"));
        assertEquals(1, arr.lastIndexOF("B"));
        assertEquals(-1, arr.lastIndexOF("Z"));
    }

    @Test
    void testRemoveByIndex() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(10);
        arr.add(20);
        arr.add(30);

        assertEquals(20, arr.remove(1));
        assertEquals(2, arr.size());
        assertEquals(30, arr.get(1));
    }

    @Test
    void testRemoveByObject() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(10);
        arr.add(20);
        arr.add(30);

        assertTrue(arr.remove((Integer) 20));
        assertFalse(arr.remove((Integer) 99));
        assertEquals(2, arr.size());
    }

    @Test
    void testContains() {
        MyArray<String> arr = new MyArray<>();
        arr.add("X");
        arr.add("Y");

        assertTrue(arr.contains("X"));
        assertFalse(arr.contains("Z"));
    }

    @Test
    void testToArray() {
        MyArray<Integer> arr = new MyArray<>();
        arr.add(1);
        arr.add(2);

        Object[] a = arr.toArray();
        assertArrayEquals(new Object[]{1, 2}, a);
    }

    @Test
    void testAddAll() {
        MyArray<Integer> a = new MyArray<>();
        a.add(1);
        a.add(2);

        MyArray<Integer> b = new MyArray<>();
        b.add(3);
        b.add(4);

        assertTrue(a.addAll(b));
        assertEquals(4, a.size());
        assertEquals(3, a.get(2));
        assertEquals(4, a.get(3));
    }

    @Test
    void testAddAllByIndex() {
        MyArray<Integer> a = new MyArray<>();
        a.add(1);
        a.add(4);

        MyArray<Integer> b = new MyArray<>();
        b.add(2);
        b.add(3);

        assertTrue(a.addAll(1, b));

        assertEquals(4, a.size());
        assertEquals(1, a.get(0));
        assertEquals(2, a.get(1));
        assertEquals(3, a.get(2));
        assertEquals(4, a.get(3));
    }

    @Test
    void testRemoveAll() {
        MyArray<Integer> a = new MyArray<>();
        a.add(1);
        a.add(2);
        a.add(3);
        a.add(2);
        a.add(4);

        MyArray<Integer> b = new MyArray<>();
        b.add(2);
        b.add(4);

        assertTrue(a.removeAll(b));

        assertEquals(2, a.size());
        assertEquals(1, a.get(0));
        assertEquals(3, a.get(1));
    }

    @Test
    void testRemoveAllNothingRemoved() {
        MyArray<Integer> a = new MyArray<>();
        a.add(1);
        a.add(2);

        MyArray<Integer> b = new MyArray<>();
        b.add(99);

        assertFalse(a.removeAll(b));
        assertEquals(2, a.size());
    }
}