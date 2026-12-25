package corelib.test;

import corelib.exception.EmptyStructureException;
import corelib.tree.BinaryTree;

public final class TreeSelfTest {
    private TreeSelfTest() {
    }

    public static void main(String[] args) {
        BinaryTree<Integer> tree = new BinaryTree<>();

        boolean kenaError = false;
        try {
            tree.findMin();
        } catch (EmptyStructureException e) {
            kenaError = true;
        }
        if (!kenaError) {
            throw new AssertionError("findMin pada tree kosong harus lempar exception");
        }

        //       50
        //      /  \
        //    30    70
        //   /  \     \
        //  20  40    80
        tree.insert(50);
        tree.insert(30);
        tree.insert(70);
        tree.insert(20);
        tree.insert(40);
        tree.insert(80);

        cek(6, tree.size(), "size awal salah");
        cek(3, tree.height(), "height salah");
        cek(20, tree.findMin(), "findMin salah");
        cek(80, tree.findMax(), "findMax salah");
        cek(true, tree.contains(40), "contains(40) salah");
        cek(false, tree.contains(99), "contains(99) salah");

        cek("20, 30, 40, 50, 70, 80", tree.inorder(), "inorder salah");
        cek("50, 30, 20, 40, 70, 80", tree.preorder(), "preorder salah");
        cek("20, 40, 30, 80, 70, 50", tree.postorder(), "postorder salah");

        // Hapus node dengan 2 anak (50)
        cek(true, tree.remove(50), "remove(50) salah");
        cek(5, tree.size(), "size setelah remove salah");
        cek("20, 30, 40, 70, 80", tree.inorder(), "inorder setelah remove salah");

        System.out.println("TreeSelfTest: ALL PASSED");
    }

    private static void cek(Object expected, Object actual, String pesan) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(pesan + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}