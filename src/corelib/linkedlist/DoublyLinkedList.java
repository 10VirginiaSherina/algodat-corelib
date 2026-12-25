package corelib.linkedlist;

import corelib.exception.EmptyStructureException;

/**
 * Linked list dua arah generik.
 *
 * @param <T> tipe data elemen
 */
public class DoublyLinkedList<T> {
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
    public DoublyLinkedList() {
    }

    /** Menambah elemen di awal. */
    public void addFirst(T item) {
        Node<T> baru = new Node<>(item);
        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            baru.next = head;
            head.prev = baru;
            head = baru;
        }
        size++;
    }

    /** Menambah elemen di akhir. */
    public void addLast(T item) {
        Node<T> baru = new Node<>(item);
        if (tail == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
        size++;
    }

    /** Menyisipkan elemen pada indeks tertentu. */
    public void insertAt(int index, T item) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index tidak valid: " + index);
        }
        if (index == 0) {
            addFirst(item);
            return;
        }
        if (index == size) {
            addLast(item);
            return;
        }
        Node<T> cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        Node<T> baru = new Node<>(item);
        baru.prev = cur.prev;
        baru.next = cur;
        cur.prev.next = baru;
        cur.prev = baru;
        size++;
    }

    /** Mengambil elemen pertama. */
    public T getFirst() {
        if (head == null) {
            throw new EmptyStructureException("DoublyLinkedList kosong");
        }
        return head.data;
    }

    /** Mengambil elemen terakhir. */
    public T getLast() {
        if (tail == null) {
            throw new EmptyStructureException("DoublyLinkedList kosong");
        }
        return tail.data;
    }

    /** Mengambil elemen pada indeks tertentu. */
    public T getAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index tidak valid: " + index);
        }
        Node<T> cur = head;
        for (int i = 0; i < index; i++) {
            cur = cur.next;
        }
        return cur.data;
    }

    /** Menghapus elemen pertama. */
    public T removeFirst() {
        if (head == null) {
            throw new EmptyStructureException("DoublyLinkedList kosong");
        }
        T nilai = head.data;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            head.prev = null;
        }
        size--;
        return nilai;
    }

    /** Menghapus elemen terakhir. */
    public T removeLast() {
        if (tail == null) {
            throw new EmptyStructureException("DoublyLinkedList kosong");
        }
        T nilai = tail.data;
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
        }
        size--;
        return nilai;
    }

    /** Menghapus kemunculan pertama nilai target. */
    public boolean remove(T target) {
        Node<T> cur = head;
        while (cur != null) {
            if (sama(cur.data, target)) {
                if (cur == head) {
                    removeFirst();
                } else if (cur == tail) {
                    removeLast();
                } else {
                    cur.prev.next = cur.next;
                    cur.next.prev = cur.prev;
                    size--;
                }
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    /** Mencari indeks pertama target, atau -1 jika tidak ada. */
    public int indexOf(T target) {
        int idx = 0;
        Node<T> cur = head;
        while (cur != null) {
            if (sama(cur.data, target)) {
                return idx;
            }
            cur = cur.next;
            idx++;
        }
        return -1;
    }

    /** Representasi urutan maju. */
    public String toForwardString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = head;
        while (cur != null) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(cur.data);
            cur = cur.next;
        }
        sb.append(']');
        return sb.toString();
    }

    /** Representasi urutan mundur. */
    public String toBackwardString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = tail;
        while (cur != null) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(cur.data);
            cur = cur.prev;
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
        return toForwardString();
    }

    private boolean sama(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }
}