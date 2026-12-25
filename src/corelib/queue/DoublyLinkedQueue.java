package corelib.queue;

import corelib.exception.EmptyStructureException;

/**
 * Antrean dua arah (deque) sederhana berbasis node ganda.
 *
 * @param <T> tipe data elemen
 */
public class DoublyLinkedQueue<T> {
    private static class Node<E> {
        E data;
        Node<E> prev;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> depan;
    private Node<T> belakang;
    private int jumlah;

    /** Membuat deque kosong. */
    public DoublyLinkedQueue() {
    }

    /** Menambah elemen di depan. */
    public void addFront(T item) {
        Node<T> baru = new Node<>(item);
        if (depan == null) {
            depan = baru;
            belakang = baru;
        } else {
            baru.next = depan;
            depan.prev = baru;
            depan = baru;
        }
        jumlah++;
    }

    /** Menambah elemen di belakang. */
    public void addRear(T item) {
        Node<T> baru = new Node<>(item);
        if (belakang == null) {
            depan = baru;
            belakang = baru;
        } else {
            belakang.next = baru;
            baru.prev = belakang;
            belakang = baru;
        }
        jumlah++;
    }

    /** Menghapus elemen di depan. */
    public T removeFront() {
        if (isEmpty()) {
            throw new EmptyStructureException("DoublyLinkedQueue kosong");
        }
        T nilai = depan.data;
        if (depan == belakang) {
            depan = null;
            belakang = null;
        } else {
            depan = depan.next;
            depan.prev = null;
        }
        jumlah--;
        return nilai;
    }

    /** Menghapus elemen di belakang. */
    public T removeRear() {
        if (isEmpty()) {
            throw new EmptyStructureException("DoublyLinkedQueue kosong");
        }
        T nilai = belakang.data;
        if (depan == belakang) {
            depan = null;
            belakang = null;
        } else {
            belakang = belakang.prev;
            belakang.next = null;
        }
        jumlah--;
        return nilai;
    }

    /** Melihat elemen di depan. */
    public T peekFront() {
        if (isEmpty()) {
            throw new EmptyStructureException("DoublyLinkedQueue kosong");
        }
        return depan.data;
    }

    /** Melihat elemen di belakang. */
    public T peekRear() {
        if (isEmpty()) {
            throw new EmptyStructureException("DoublyLinkedQueue kosong");
        }
        return belakang.data;
    }

    /** Mengembalikan jumlah elemen. */
    public int size() {
        return jumlah;
    }

    /** Mengecek apakah kosong. */
    public boolean isEmpty() {
        return jumlah == 0;
    }

    /** Mengosongkan deque. */
    public void clear() {
        depan = null;
        belakang = null;
        jumlah = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> cur = depan;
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
}