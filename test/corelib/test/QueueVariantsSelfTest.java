package corelib.test;

import corelib.exception.EmptyStructureException;
import corelib.queue.CircularArrayQueue;
import corelib.queue.DoublyLinkedQueue;
import corelib.queue.PriorityQueue;

public final class QueueVariantsSelfTest {
    private QueueVariantsSelfTest() {
    }

    public static void main(String[] args) {
        ujiCircular();
        ujiDoubly();
        ujiPriority();
        System.out.println("QueueVariantsSelfTest: ALL PASSED");
    }

    private static void ujiCircular() {
        CircularArrayQueue<Integer> q = new CircularArrayQueue<>(3);
        boolean kenaError = false;
        try {
            q.dequeue();
        } catch (EmptyStructureException e) {
            kenaError = true;
        }
        if (!kenaError) {
            throw new AssertionError("CircularArrayQueue kosong harus lempar exception");
        }

        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        cek(1, q.dequeue(), "dequeue #1 salah");
        q.enqueue(4);
        q.enqueue(5);
        cek("[2, 3, 4, 5]", q.toString(), "urutan circular salah");
        cek(2, q.peek(), "peek salah");
    }

    private static void ujiDoubly() {
        DoublyLinkedQueue<String> dq = new DoublyLinkedQueue<>();
        dq.addRear("B");
        dq.addFront("A");
        dq.addRear("C");
        cek("[A, B, C]", dq.toString(), "urutan deque salah");
        cek("C", dq.removeRear(), "removeRear salah");
        cek("A", dq.removeFront(), "removeFront salah");
        cek("[B]", dq.toString(), "sisa deque salah");
    }

    private static void ujiPriority() {
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.enqueue(40);
        pq.enqueue(10);
        pq.enqueue(30);
        pq.enqueue(20);
        cek(10, pq.peek(), "peek priority salah");
        cek(10, pq.dequeue(), "dequeue #1 salah");
        cek(20, pq.dequeue(), "dequeue #2 salah");
        cek(30, pq.dequeue(), "dequeue #3 salah");
        cek(40, pq.dequeue(), "dequeue #4 salah");
    }

    private static void cek(Object expected, Object actual, String pesan) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(pesan + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}