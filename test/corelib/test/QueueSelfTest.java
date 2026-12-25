package corelib.test;

import corelib.exception.EmptyStructureException;
import corelib.queue.LinkedQueue;

public final class QueueSelfTest {
    private QueueSelfTest() {
    }

    public static void main(String[] args) {
        LinkedQueue<String> queue = new LinkedQueue<>();
        assertTrue(queue.isEmpty(), "Queue baru harus kosong");
        assertEquals(0, queue.size(), "Size awal harus 0");

        expectEmptyException(queue::dequeue, "dequeue pada queue kosong");
        expectEmptyException(queue::peek, "peek pada queue kosong");

        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        assertEquals("[A, B, C]", queue.toString(), "Urutan FIFO tidak sesuai");
        assertEquals("A", queue.peek(), "Peek harus mengembalikan elemen terdepan");
        assertEquals("A", queue.dequeue(), "Dequeue pertama harus A");
        assertEquals(2, queue.size(), "Size setelah dequeue harus 2");

        queue.clear();
        assertTrue(queue.isEmpty(), "Queue harus kosong setelah clear()");
        assertEquals("[]", queue.toString(), "String setelah clear() harus []");

        queue.enqueue("Z");
        assertEquals(1, queue.size(), "Reuse setelah clear() gagal");
        assertEquals("Z", queue.dequeue(), "Nilai reuse tidak sesuai");

        System.out.println("QueueSelfTest: ALL PASSED");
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