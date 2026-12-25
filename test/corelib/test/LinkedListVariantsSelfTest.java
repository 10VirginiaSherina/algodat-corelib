package corelib.test;

import corelib.exception.EmptyStructureException;
import corelib.linkedlist.CircularDoublyLinkedList;
import corelib.linkedlist.CircularSinglyLinkedList;
import corelib.linkedlist.DoublyLinkedList;

public final class LinkedListVariantsSelfTest {
    private LinkedListVariantsSelfTest() {
    }

    public static void main(String[] args) {
        testDoubly();
        testCircularSingly();
        testCircularDoubly();
        System.out.println("LinkedListVariantsSelfTest: ALL PASSED");
    }

    private static void testDoubly() {
        DoublyLinkedList<Integer> list = new DoublyLinkedList<>();
        boolean kenaError = false;
        try {
            list.getFirst();
        } catch (EmptyStructureException e) {
            kenaError = true;
        }
        if (!kenaError) {
            throw new AssertionError("Doubly getFirst kosong harus lempar exception");
        }

        list.addLast(10);
        list.addFirst(5);
        list.addLast(20);
        list.insertAt(2, 15);

        cek("[5, 10, 15, 20]", list.toForwardString(), "Urutan maju salah");
        cek("[20, 15, 10, 5]", list.toBackwardString(), "Urutan mundur salah");
        cek(2, list.indexOf(15), "indexOf(15) salah");
        cek(15, list.getAt(2), "getAt(2) salah");
        cek(true, list.remove(10), "remove(10) salah");
        cek(5, list.removeFirst(), "removeFirst salah");
        cek(20, list.removeLast(), "removeLast salah");
        cek("[15]", list.toString(), "Sisa doubly salah");
    }

    private static void testCircularSingly() {
        CircularSinglyLinkedList<String> list = new CircularSinglyLinkedList<>();
        boolean kenaError = false;
        try {
            list.getLast();
        } catch (EmptyStructureException e) {
            kenaError = true;
        }
        if (!kenaError) {
            throw new AssertionError("CircularSingly getLast kosong harus lempar exception");
        }

        list.addLast("A");
        list.addLast("B");
        list.addFirst("START");
        cek("[START, A, B]", list.toString(), "CircularSingly awal salah");

        list.rotate();
        cek("[A, B, START]", list.toString(), "Rotate CircularSingly salah");
        cek(true, list.contains("B"), "contains(B) salah");
        cek(true, list.remove("START"), "remove(START) salah");
        cek("A", list.removeFirst(), "removeFirst salah");
        cek("[B]", list.toString(), "Sisa CircularSingly salah");
    }

    private static void testCircularDoubly() {
        CircularDoublyLinkedList<Integer> list = new CircularDoublyLinkedList<>();
        boolean kenaError = false;
        try {
            list.removeFirst();
        } catch (EmptyStructureException e) {
            kenaError = true;
        }
        if (!kenaError) {
            throw new AssertionError("CircularDoubly removeFirst kosong harus lempar exception");
        }

        list.addLast(1);
        list.addLast(2);
        list.addLast(3);
        cek("[1, 2, 3]", list.toString(), "CircularDoubly maju salah");
        cek("[3, 2, 1]", list.toBackwardString(), "CircularDoubly mundur salah");

        list.rotateForward();
        cek("[2, 3, 1]", list.toString(), "rotateForward salah");
        list.rotateBackward();
        cek("[1, 2, 3]", list.toString(), "rotateBackward salah");

        cek(3, list.removeLast(), "removeLast salah");
        cek(1, list.removeFirst(), "removeFirst salah");
        cek(1, list.size(), "Size akhir salah");
    }

    private static void cek(Object expected, Object actual, String pesan) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(pesan + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}