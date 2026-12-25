package corelib.linkedlist;

import corelib.exception.EmptyStructureException;

/**
 * Circular singly linked list generik dengan penunjuk head dan tail.
 *
 * @param <T> tipe data elemen
 */
public class CircularSinglyLinkedList<T> {
    private static class Node<E> {
        E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    /** Membuat list kosong. */
    public CircularSinglyLinkedList() {
    }

    /** Menambah elemen di awal. */
    public void addFirst(T item) {
        Node<T> baru = new Node<>(item);
        if (head == null) {
            head = baru;
            tail = baru;
            baru.next = baru;
        } else {
            baru.next = head;
            head = baru;
            tail.next = head;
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
        } else {
            tail.next = baru;
            baru.next = head;
            tail = baru;
        }
        size++;
    }

    /** Mengambil elemen pertama. */
    public T getFirst() {
        if (head == null) {
            throw new EmptyStructureException("CircularSinglyLinkedList kosong");
        }
        return head.data;
    }

    /** Mengambil elemen terakhir. */
    public T getLast() {
        if (tail == null) {
            throw new EmptyStructureException("CircularSinglyLinkedList kosong");
        }
        return tail.data;
    }

    /** Menghapus elemen pertama. */
    public T removeFirst() {
        if (head == null) {
            throw new EmptyStructureException("CircularSinglyLinkedList kosong");
        }
        T nilai = head.data;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            tail.next = head;
        }
        size--;
        return nilai;
    }

    /** Menghapus kemunculan pertama nilai target. */
    public boolean remove(T target) {
        if (head == null) {
            return false;
        }
        if (sama(head.data, target)) {
            removeFirst();
            return true;
        }
        Node<T> prev = head;
        Node<T> cur = head.next;
        while (cur != head) {
            if (sama(cur.data, target)) {
                prev.next = cur.next;
                if (cur == tail) {
                    tail = prev;
                }
                size--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    /** Menggeser head dan tail satu langkah ke depan. */
    public void rotate() {
        if (head != null) {
            tail = head;
            head = head.next;
        }
    }

    /** Mengecek apakah target ada di list. */
    public boolean contains(T target) {
        if (head == null) {
            return false;
        }
        Node<T> cur = head;
        do {
            if (sama(cur.data, target)) {
                return true;
            }
            cur = cur.next;
        } while (cur != head);
        return false;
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
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(cur.data);
                cur = cur.next;
            }
        }
        sb.append(']');
        return sb.toString();
    }

    private boolean sama(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }
}