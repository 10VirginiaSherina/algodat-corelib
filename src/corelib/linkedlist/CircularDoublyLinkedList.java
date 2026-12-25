package corelib.linkedlist;

import corelib.exception.EmptyStructureException;

/**
 * Circular doubly linked list generik dengan penunjuk head dan tail.
 *
 * @param <T> tipe data elemen
 */
public class CircularDoublyLinkedList<T> {
    private static class Node<E> {
        E data;
        Node<E> prev;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /** Membuat list kosong. */
    public CircularDoublyLinkedList() {
    }

    /** Menambah elemen di awal. */
    public void addFirst(T item) {
        Node<T> baru = new Node<>(item);
        if (head == null) {
            head = baru;
            tail = baru;
            baru.next = baru;
            baru.prev = baru;
        } else {
            baru.next = head;
            baru.prev = tail;
            head.prev = baru;
            tail.next = baru;
            head = baru;
        }
        size++;
    }

    /** Menambah elemen di akhir. */
    public void addLast(T item) {
        Node<T> baru = new Node<>(item);
        if (head == null) {
            head = baru;
            tail = baru;
            baru.next = baru;
            baru.prev = baru;
        } else {
            baru.prev = tail;
            baru.next = head;
            tail.next = baru;
            head.prev = baru;
            tail = baru;
        }
        size++;
    }

    /** Mengambil elemen pertama. */
    public T getFirst() {
        if (head == null) {
            throw new EmptyStructureException("CircularDoublyLinkedList kosong");
        }
        return head.data;
    }

    /** Mengambil elemen terakhir. */
    public T getLast() {
        if (tail == null) {
            throw new EmptyStructureException("CircularDoublyLinkedList kosong");
        }
        return tail.data;
    }

    /** Menghapus elemen pertama. */
    public T removeFirst() {
        if (head == null) {
            throw new EmptyStructureException("CircularDoublyLinkedList kosong");
        }
        T nilai = head.data;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = tail;
            tail.next = head;
        }
        size--;
        return nilai;
    }

    /** Menghapus elemen terakhir. */
    public T removeLast() {
        if (tail == null) {
            throw new EmptyStructureException("CircularDoublyLinkedList kosong");
        }
        T nilai = tail.data;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = head;
            head.prev = tail;
        }
        size--;
        return nilai;
    }

    /** Menggeser satu langkah ke depan. */
    public void rotateForward() {
        if (head != null) {
            tail = head;
            head = head.next;
        }
    }

    /** Menggeser satu langkah ke belakang. */
    public void rotateBackward() {
        if (tail != null) {
            head = tail;
            tail = tail.prev;
        }
    }

    /** Representasi urutan mundur. */
    public String toBackwardString() {
        StringBuilder sb = new StringBuilder("[");
        if (tail != null) {
            Node<T> cur = tail;
            for (int i = 0; i < size; i++) {
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(cur.data);
                cur = cur.prev;
            }
        }
        sb.append(']');
        return sb.toString();
    }

    /** Mengembalikan jumlah elemen. */
    public int size() {
        return size;
    }

    /** Mengecek apakah list kosong. */
    public boolean isEmpty() {
        return size == 0;
    }

    /** Mengosongkan list. */
    public void clear() {
        head = null;
        tail = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        if (head != null) {
            Node<T> cur = head;
            for (int i = 0; i < size; i++) {
                if (sb.length() > 1) {
                    sb.append(", ");
                }
                sb.append(cur.data);
                cur = cur.next;
            }
        }
        sb.append(']');
        return sb.toString();
    }
}