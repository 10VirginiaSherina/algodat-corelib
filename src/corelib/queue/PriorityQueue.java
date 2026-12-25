package corelib.queue;

import corelib.exception.EmptyStructureException;

/**
 * Antrean prioritas sederhana (nilai terkecil keluar lebih dulu).
 *
 * @param <T> tipe data yang bisa dibandingkan
 */
public class PriorityQueue<T extends Comparable<T>> {
    private Object[] data;
    private int jumlah;

    /** Membuat priority queue kosong. */
    public PriorityQueue() {
        this.data = new Object[8];
    }

    /** Menambah elemen baru. */
    public void enqueue(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item tidak boleh null");
        }
        if (jumlah == data.length) {
            Object[] baru = new Object[data.length * 2];
            for (int i = 0; i < jumlah; i++) {
                baru[i] = data[i];
            }
            data = baru;
        }
        data[jumlah] = item;
        jumlah++;
    }

    /** Mengambil dan menghapus elemen dengan nilai terkecil. */
    @SuppressWarnings("unchecked")
    public T dequeue() {
        if (isEmpty()) {
            throw new EmptyStructureException("PriorityQueue kosong");
        }
        int idxMin = cariIndeksTerkecil();
        T hasil = (T) data[idxMin];
        for (int i = idxMin; i < jumlah - 1; i++) {
            data[i] = data[i + 1];
        }
        data[jumlah - 1] = null;
        jumlah--;
        return hasil;
    }

    /** Melihat elemen dengan nilai terkecil. */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStructureException("PriorityQueue kosong");
        }
        return (T) data[cariIndeksTerkecil()];
    }

    /** Mengembalikan jumlah elemen. */
    public int size() {
        return jumlah;
    }

    /** Mengecek apakah kosong. */
    public boolean isEmpty() {
        return jumlah == 0;
    }

    /** Mengosongkan antrean. */
    public void clear() {
        for (int i = 0; i < jumlah; i++) {
            data[i] = null;
        }
        jumlah = 0;
    }

    @SuppressWarnings("unchecked")
    private int cariIndeksTerkecil() {
        int idxMin = 0;
        for (int i = 1; i < jumlah; i++) {
            T calon = (T) data[i];
            T terbaik = (T) data[idxMin];
            if (calon.compareTo(terbaik) < 0) {
                idxMin = i;
            }
        }
        return idxMin;
    }
}