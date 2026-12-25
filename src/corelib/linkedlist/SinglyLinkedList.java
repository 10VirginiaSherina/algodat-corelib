package corelib.linkedlist;

import corelib.exception.EmptyStructureException;

/**
 * Linked list satu arah generik.
 *
 * @param <T> tipe data elemen
 */
public class SinglyLinkedList<T> {
    private static class Node<E> {
        E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> head;
    private int size;

    /** Membuat list kosong. */
    public SinglyLinkedList() {
    }

    /** Menambah elemen di awal. */
    public void addFirst(T item) {
        Node<T> baru = new Node<>(item);
        baru.next = head;
        head = baru;
        size++;
    }

    /** Menambah elemen di akhir. */
    public void addLast(T item) {
        Node<T> baru = new Node<>(item);
        if (head == null) {
            head = baru;
            size++;
            return;
        }
        Node<T> sekarang = head;
        while (sekarang.next != null) {
            sekarang = sekarang.next;
        }
        sekarang.next = baru;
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
        Node<T> prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.next;
        }
        Node<T> baru = new Node<>(item);
        baru.next = prev.next;
        prev.next = baru;
        size++;
    }

    /** Mengambil elemen pertama. */
    public T getFirst() {
        if (head == null) {
            throw new EmptyStructureException("SinglyLinkedList kosong");
        }
        return head.data;
    }

    /** Mengambil elemen terakhir. */
    public T getLast() {
        if (head == null) {
            throw new EmptyStructureException("SinglyLinkedList kosong");
        }
        Node<T> sekarang = head;
        while (sekarang.next != null) {
            sekarang = sekarang.next;
        }
        return sekarang.data;
    }

    /** Mengambil elemen pada indeks tertentu. */
    public T getAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index tidak valid: " + index);
        }
        Node<T> sekarang = head;
        for (int i = 0; i < index; i++) {
            sekarang = sekarang.next;
        }
        return sekarang.data;
    }

    /** Menghapus elemen pertama. */
    public T removeFirst() {
        if (head == null) {
            throw new EmptyStructureException("SinglyLinkedList kosong");
        }
        T nilai = head.data;
        head = head.next;
        size--;
        return nilai;
    }

    /** Menghapus elemen pada indeks tertentu. */
    public T removeAt(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index tidak valid: " + index);
        }
        if (index == 0) {
            return removeFirst();
        }
        Node<T> prev = head;
        for (int i = 0; i < index - 1; i++) {
            prev = prev.next;
        }
        Node<T> targetNode = prev.next;
        T nilai = targetNode.data;
        prev.next = targetNode.next;
        size--;
        return nilai;
    }

    /** Menghapus kemunculan pertama nilai target. */
    public boolean remove(T target) {
        if (head == null) {
            return false;
        }
        if (sama(head.data, target)) {
            head = head.next;
            size--;
            return true;
        }
        Node<T> prev = head;
        Node<T> cur = head.next;
        while (cur != null) {
            if (sama(cur.data, target)) {
                prev.next = cur.next;
                size--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    /** Mengecek apakah target ada di list. */
    public boolean contains(T target) {
        return indexOf(target) != -1;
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
        size = 0;
    }

    @Override
    public String toString() {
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

    private boolean sama(T a, T b) {
        if (a == null) {
            return b == null;
        }
        return a.equals(b);
    }
}