package corelib.stack;

import corelib.exception.EmptyStructureException;

/**
 * Tumpukan LIFO berbasis simpul tertaut tunggal tanpa dependensi eksternal.
 *
 * @param <T> tipe elemen yang disimpan
 */
public class LinkedStack<T> {
    private static final class Node<E> {
        final E data;
        Node<E> next;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> top;
    private int size;

    /**
     * Memasukkan elemen baru ke puncak tumpukan.
     *
     * @param item elemen yang ditambahkan
     */
    public void push(T item) {
        Node<T> node = new Node<>(item);
        node.next = top;
        top = node;
        size++;
    }

    /**
     * Mengambil dan menghapus elemen teratas dari tumpukan.
     *
     * @return elemen teratas
     * @throws EmptyStructureException jika tumpukan kosong
     */
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStructureException("Stack is empty");
        }
        T value = top.data;
        top = top.next;
        size--;
        return value;
    }

    /**
     * Melihat elemen teratas tanpa menghapusnya.
     *
     * @return elemen teratas
     * @throws EmptyStructureException jika tumpukan kosong
     */
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStructureException("Stack is empty");
        }
        return top.data;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        top = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = top;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        return sb.append(']').toString();
    }
}