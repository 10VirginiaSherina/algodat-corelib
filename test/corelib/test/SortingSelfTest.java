package corelib.test;

import corelib.sorting.Sorter;

public final class SortingSelfTest {
    private SortingSelfTest() {
    }

    public static void main(String[] args) {
        int[] target = {1, 2, 3, 5, 8, 9};

        int[] a = {5, 2, 9, 1, 8, 3};
        Sorter.bubbleSort(a);
        cekInt(target, a, "bubbleSort(int[])");

        int[] b = {5, 2, 9, 1, 8, 3};
        Sorter.selectionSort(b);
        cekInt(target, b, "selectionSort(int[])");

        int[] c = {5, 2, 9, 1, 8, 3};
        Sorter.insertionSort(c);
        cekInt(target, c, "insertionSort(int[])");

        int[] d = {5, 2, 9, 1, 8, 3};
        Sorter.mergeSort(d);
        cekInt(target, d, "mergeSort(int[])");

        int[] e = {5, 2, 9, 1, 8, 3};
        Sorter.quickSort(e);
        cekInt(target, e, "quickSort(int[])");

        int[] f = {5, 2, 9, 1, 8, 3};
        Sorter.heapSort(f);
        cekInt(target, f, "heapSort(int[])");

        Integer[] g = {5, 2, 9, 1, 8, 3};
        Sorter.mergeSort(g);
        if (g[0] != 1 || g[5] != 9) {
            throw new AssertionError("mergeSort(T[]) gagal");
        }

        String[] kata = {"pisang", "apel", "mangga"};
        Sorter.quickSort(kata);
        if (!"apel".equals(kata[0]) || !"mangga".equals(kata[1]) || !"pisang".equals(kata[2])) {
            throw new AssertionError("quickSort(T[]) gagal");
        }

        System.out.println("SortingSelfTest: ALL PASSED");
    }

    private static void cekInt(int[] expected, int[] actual, String nama) {
        if (expected.length != actual.length) {
            throw new AssertionError(nama + ": panjang beda");
        }
        for (int i = 0; i < expected.length; i++) {
            if (expected[i] != actual[i]) {
                throw new AssertionError(nama + " gagal di index " + i);
            }
        }
    }
}