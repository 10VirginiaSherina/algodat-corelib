package corelib.test;

import corelib.exception.EmptyStructureException;
import corelib.stack.LinkedStack;

public final class StackSelfTest {
    private StackSelfTest() {
    }

    public static void main(String[] args) {
        LinkedStack<Integer> stack = new LinkedStack<>();
        assertTrue(stack.isEmpty(), "Stack baru harus kosong");
        assertEquals(0, stack.size(), "Size awal harus 0");

        expectEmptyException(stack::pop, "pop pada stack kosong");
        expectEmptyException(stack::peek, "peek pada stack kosong");

        stack.push(10);
        stack.push(20);
        stack.push(30);
        assertEquals("[30, 20, 10]", stack.toString(), "Urutan LIFO (top ke bottom) tidak sesuai");
        assertEquals(30, stack.peek(), "Peek harus mengembalikan 30");
        assertEquals(30, stack.pop(), "Pop pertama harus 30");
        assertEquals(2, stack.size(), "Size setelah pop harus 2");

        stack.clear();
        assertTrue(stack.isEmpty(), "Stack harus kosong setelah clear()");
        assertEquals("[]", stack.toString(), "String setelah clear() harus []");

        stack.push(99);
        assertEquals(1, stack.size(), "Reuse setelah clear() gagal");
        assertEquals(99, stack.pop(), "Nilai reuse tidak sesuai");

        System.out.println("StackSelfTest: ALL PASSED");
    }

    private static void expectEmptyException(Runnable action, String context) {
        try {
            action.run();
            throw new AssertionError("Diharapkan EmptyStructureException pada: " + context);
        } catch (EmptyStructureException expected) {
            // Lolos sesuai kontrak
        }
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(message + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}