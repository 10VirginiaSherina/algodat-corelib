package corelib.test;

import corelib.exception.EmptyStructureException;
import corelib.linkedlist.SinglyLinkedList;

public final class LinkedListSelfTest {
    private LinkedListSelfTest() {
    }

    public static void main(String[] args) {
        SinglyLinkedList<String> list = new SinglyLinkedList<>();
        assertTrue(list.isEmpty(), "List baru harus kosong");
        expectEmptyException(list::getFirst, "getFirst pada list kosong");
        expectEmptyException(list::getLast, "getLast pada list kosong");
        expectIndexException(() -> list.getAt(0), "getAt(0) pada list kosong");

        list.addLast("A");
        list.addLast("B");
        list.addFirst("Z");
        list.insertAt(2, "X");
        assertEquals("[Z, A, X, B]", list.toString(), "Urutan list tidak sesuai");
        assertEquals("Z", list.getFirst(), "getFirst harus Z");
        assertEquals("B", list.getLast(), "getLast harus B");
        assertEquals("X", list.getAt(2), "getAt(2) harus X");
        assertTrue(list.contains("A"), "contains(A) harus true");
        assertEquals(2, list.indexOf("X"), "indexOf(X) harus 2");
        assertEquals(-1, list.indexOf("Q"), "indexOf(Q) harus -1");

        assertTrue(list.remove("A"), "remove(A) harus true");
        assertFalse(list.remove("Q"), "remove(Q) harus false");
        assertEquals("X", list.removeAt(1), "removeAt(1) harus X");
        assertEquals("[Z, B]", list.toString(), "Isi setelah hapus tidak sesuai");

        list.clear();
        assertTrue(list.isEmpty(), "List harus kosong setelah clear()");
        list.addLast("NEW");
        assertEquals(1, list.size(), "Reuse setelah clear() gagal");
        assertEquals("NEW", list.getFirst(), "Nilai reuse tidak sesuai");

        System.out.println("LinkedListSelfTest: ALL PASSED");
    }

    private static void expectEmptyException(Runnable action, String context) {
        try {
            action.run();
            throw new AssertionError("Diharapkan EmptyStructureException pada: " + context);
        } catch (EmptyStructureException expected) {
            // Lolos
        }
    }

    private static void expectIndexException(Runnable action, String context) {
        try {
            action.run();
            throw new AssertionError("Diharapkan IndexOutOfBoundsException pada: " + context);
        } catch (IndexOutOfBoundsException expected) {
            // Lolos
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}