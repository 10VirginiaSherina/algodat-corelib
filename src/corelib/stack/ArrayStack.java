package corelib.stack;

import corelib.exception.EmptyStructureException;

/**
 * Stack LIFO sederhana berbasis array dinamis.
 *
 * @param <T> tipe data elemen
 */
public class ArrayStack<T> {
    private Object[] data;
    private int atas;

    /** Membuat stack dengan kapasitas awal 8. */
    public ArrayStack() {
        this.data = new Object[8];
    }

    /** Menambah elemen ke puncak stack. */
    public void push(T item) {
        if (atas == data.length) {
            Object[] baru = new Object[data.length * 2];
            for (int i = 0; i < atas; i++) {
                baru[i] = data[i];
            }
            data = baru;
        }
        data[atas] = item;
        atas++;
    }

    /** Menghapus dan mengembalikan elemen puncak. */
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStructureException("ArrayStack kosong");
        }
        atas--;
        T hasil = (T) data[atas];
        data[atas] = null;
        return hasil;
    }

    /** Melihat elemen puncak tanpa menghapus. */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStructureException("ArrayStack kosong");
        }
        return (T) data[atas - 1];
    }

    /** Mengembalikan jumlah elemen. */
    public int size() {
        return atas;
    }

    /** Mengecek apakah stack kosong. */
    public boolean isEmpty() {
        return atas == 0;
    }

    /** Mengosongkan stack. */
    public void clear() {
        for (int i = 0; i < atas; i++) {
            data[i] = null;
        }
        atas = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < atas; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(data[i]);
        }
        sb.append(']');
        return sb.toString();
    }
}