package corelib.queue;

import corelib.exception.EmptyStructureException;

/**
 * Antrean FIFO berbasis array melingkar sederhana.
 *
 * @param <T> tipe data elemen
 */
public class CircularArrayQueue<T> {
    private Object[] data;
    private int depan;
    private int belakang;
    private int jumlah;

    /** Membuat antrean dengan kapasitas awal 8. */
    public CircularArrayQueue() {
        this.data = new Object[8];
    }

    /** Membuat antrean dengan kapasitas awal tertentu. */
    public CircularArrayQueue(int kapasitasAwal) {
        if (kapasitasAwal < 1) {
            kapasitasAwal = 1;
        }
        this.data = new Object[kapasitasAwal];
    }

    /** Menambah elemen di belakang. */
    public void enqueue(T item) {
        if (jumlah == data.length) {
            perbesar();
        }
        data[belakang] = item;
        belakang = (belakang + 1) % data.length;
        jumlah++;
    }

    /** Menghapus dan mengembalikan elemen paling depan. */
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyStructureException("CircularArrayQueue kosong");
        }
        T hasil = (T) data[depan];
        data[depan] = null;
        depan = (depan + 1) % data.length;
        jumlah--;
        return hasil;
    }

    /** Melihat elemen paling depan. */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStructureException("CircularArrayQueue kosong");
        }
        return (T) data[depan];
    }

    /** Mengembalikan jumlah elemen. */
    public int size() {
        return jumlah;
    }

    /** Mengecek apakah antrean kosong. */
    public boolean isEmpty() {
        return jumlah == 0;
    }

    /** Mengosongkan antrean. */
    public void clear() {
        for (int i = 0; i < data.length; i++) {
            data[i] = null;
        }
        depan = 0;
        belakang = 0;
        jumlah = 0;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < jumlah; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(data[(depan + i) % data.length]);
        }
        sb.append(']');
        return sb.toString();
    }

    private void perbesar() {
        Object[] baru = new Object[data.length * 2];
        for (int i = 0; i < jumlah; i++) {
            baru[i] = data[(depan + i) % data.length];
        }
        data = baru;
        depan = 0;
        belakang = jumlah;
    }
}