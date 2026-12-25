package corelib.sorting;

/**
 * Kumpulan 6 algoritma sorting dasar dalam satu kelas:
 * Bubble, Selection, Insertion, Merge, Quick, dan Heap Sort.
 * Zero-dependency, tanpa System.out, mendukung int[] dan generic T.
 */
public final class Sorter {
    private Sorter() {
    }

    // ================= 1. BUBBLE SORT =================

    public static void bubbleSort(int[] arr) {
        cekNull(arr);
        for (int i = 0; i < arr.length - 1; i++) {
            boolean tukarTerjadi = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    tukar(arr, j, j + 1);
                    tukarTerjadi = true;
                }
            }
            if (!tukarTerjadi) {
                break;
            }
        }
    }

    public static <T extends Comparable<T>> void bubbleSort(T[] arr) {
        cekNull(arr);
        for (int i = 0; i < arr.length - 1; i++) {
            boolean tukarTerjadi = false;
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    tukar(arr, j, j + 1);
                    tukarTerjadi = true;
                }
            }
            if (!tukarTerjadi) {
                break;
            }
        }
    }

    // ================= 2. SELECTION SORT =================

    public static void selectionSort(int[] arr) {
        cekNull(arr);
        for (int i = 0; i < arr.length - 1; i++) {
            int idxMin = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] < arr[idxMin]) {
                    idxMin = j;
                }
            }
            if (idxMin != i) {
                tukar(arr, i, idxMin);
            }
        }
    }

    public static <T extends Comparable<T>> void selectionSort(T[] arr) {
        cekNull(arr);
        for (int i = 0; i < arr.length - 1; i++) {
            int idxMin = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j].compareTo(arr[idxMin]) < 0) {
                    idxMin = j;
                }
            }
            if (idxMin != i) {
                tukar(arr, i, idxMin);
            }
        }
    }

    // ================= 3. INSERTION SORT =================

    public static void insertionSort(int[] arr) {
        cekNull(arr);
        for (int i = 1; i < arr.length; i++) {
            int kunci = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > kunci) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = kunci;
        }
    }

    public static <T extends Comparable<T>> void insertionSort(T[] arr) {
        cekNull(arr);
        for (int i = 1; i < arr.length; i++) {
            T kunci = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].compareTo(kunci) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = kunci;
        }
    }

    // ================= 4. MERGE SORT =================

    public static void mergeSort(int[] arr) {
        cekNull(arr);
        if (arr.length <= 1) {
            return;
        }
        int tengah = arr.length / 2;
        int[] kiri = salinInt(arr, 0, tengah);
        int[] kanan = salinInt(arr, tengah, arr.length);

        mergeSort(kiri);
        mergeSort(kanan);
        gabungInt(arr, kiri, kanan);
    }

    public static <T extends Comparable<T>> void mergeSort(T[] arr) {
        cekNull(arr);
        if (arr.length <= 1) {
            return;
        }
        int tengah = arr.length / 2;
        T[] kiri = salinGeneric(arr, 0, tengah);
        T[] kanan = salinGeneric(arr, tengah, arr.length);

        mergeSort(kiri);
        mergeSort(kanan);
        gabungGeneric(arr, kiri, kanan);
    }

    private static void gabungInt(int[] tujuan, int[] kiri, int[] kanan) {
        int i = 0, j = 0, k = 0;
        while (i < kiri.length && j < kanan.length) {
            tujuan[k++] = (kiri[i] <= kanan[j]) ? kiri[i++] : kanan[j++];
        }
        while (i < kiri.length) {
            tujuan[k++] = kiri[i++];
        }
        while (j < kanan.length) {
            tujuan[k++] = kanan[j++];
        }
    }

    @SuppressWarnings("unchecked")
    private static <T extends Comparable<T>> void gabungGeneric(T[] tujuan, T[] kiri, T[] kanan) {
        int i = 0, j = 0, k = 0;
        while (i < kiri.length && j < kanan.length) {
            if (kiri[i].compareTo(kanan[j]) <= 0) {
                tujuan[k++] = kiri[i++];
            } else {
                tujuan[k++] = kanan[j++];
            }
        }
        while (i < kiri.length) {
            tujuan[k++] = kiri[i++];
        }
        while (j < kanan.length) {
            tujuan[k++] = kanan[j++];
        }
    }

    // ================= 5. QUICK SORT =================

    public static void quickSort(int[] arr) {
        cekNull(arr);
        quickSortInt(arr, 0, arr.length - 1);
    }

    public static <T extends Comparable<T>> void quickSort(T[] arr) {
        cekNull(arr);
        quickSortGeneric(arr, 0, arr.length - 1);
    }

    private static void quickSortInt(int[] arr, int kiri, int kanan) {
        if (kiri >= kanan) {
            return;
        }
        int pivot = arr[kanan];
        int i = kiri;
        for (int j = kiri; j < kanan; j++) {
            if (arr[j] <= pivot) {
                tukar(arr, i, j);
                i++;
            }
        }
        tukar(arr, i, kanan);
        quickSortInt(arr, kiri, i - 1);
        quickSortInt(arr, i + 1, kanan);
    }

    private static <T extends Comparable<T>> void quickSortGeneric(T[] arr, int kiri, int kanan) {
        if (kiri >= kanan) {
            return;
        }
        T pivot = arr[kanan];
        int i = kiri;
        for (int j = kiri; j < kanan; j++) {
            if (arr[j].compareTo(pivot) <= 0) {
                tukar(arr, i, j);
                i++;
            }
        }
        tukar(arr, i, kanan);
        quickSortGeneric(arr, kiri, i - 1);
        quickSortGeneric(arr, i + 1, kanan);
    }

    // ================= 6. HEAP SORT =================

    public static void heapSort(int[] arr) {
        cekNull(arr);
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyInt(arr, n, i);
        }
        for (int i = n - 1; i > 0; i--) {
            tukar(arr, 0, i);
            heapifyInt(arr, i, 0);
        }
    }

    public static <T extends Comparable<T>> void heapSort(T[] arr) {
        cekNull(arr);
        int n = arr.length;
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapifyGeneric(arr, n, i);
        }
        for (int i = n - 1; i > 0; i--) {
            tukar(arr, 0, i);
            heapifyGeneric(arr, i, 0);
        }
    }

    private static void heapifyInt(int[] arr, int n, int akar) {
        int terbesar = akar;
        int kiri = 2 * akar + 1;
        int kanan = 2 * akar + 2;

        if (kiri < n && arr[kiri] > arr[terbesar]) {
            terbesar = kiri;
        }
        if (kanan < n && arr[kanan] > arr[terbesar]) {
            terbesar = kanan;
        }
        if (terbesar != akar) {
            tukar(arr, akar, terbesar);
            heapifyInt(arr, n, terbesar);
        }
    }

    private static <T extends Comparable<T>> void heapifyGeneric(T[] arr, int n, int akar) {
        int terbesar = akar;
        int kiri = 2 * akar + 1;
        int kanan = 2 * akar + 2;

        if (kiri < n && arr[kiri].compareTo(arr[terbesar]) > 0) {
            terbesar = kiri;
        }
        if (kanan < n && arr[kanan].compareTo(arr[terbesar]) > 0) {
            terbesar = kanan;
        }
        if (terbesar != akar) {
            tukar(arr, akar, terbesar);
            heapifyGeneric(arr, n, terbesar);
        }
    }

    // ================= HELPER =================

    private static void tukar(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static <T> void tukar(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    private static int[] salinInt(int[] arr, int mulai, int akhir) {
        int[] hasil = new int[akhir - mulai];
        for (int i = 0; i < hasil.length; i++) {
            hasil[i] = arr[mulai + i];
        }
        return hasil;
    }

    @SuppressWarnings("unchecked")
    private static <T> T[] salinGeneric(T[] arr, int mulai, int akhir) {
        T[] hasil = (T[]) new Comparable[akhir - mulai];
        for (int i = 0; i < hasil.length; i++) {
            hasil[i] = arr[mulai + i];
        }
        return hasil;
    }

    private static void cekNull(Object arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array tidak boleh null");
        }
    }
}