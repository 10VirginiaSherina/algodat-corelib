package corelib.tree;

import corelib.exception.EmptyStructureException;

/**
 * Binary Search Tree (BST) generik versi sederhana.
 * Zero-dependency, tanpa System.out (traversal mengembalikan String).
 *
 * @param <T> tipe data elemen yang dapat dibandingkan
 */
public class BinaryTree<T extends Comparable<T>> {
    private static class Node<E> {
        E data;
        Node<E> left;
        Node<E> right;

        Node(E data) {
            this.data = data;
        }
    }

    private Node<T> root;
    private int size;

    /** Membuat tree kosong. */
    public BinaryTree() {
    }

    /** Menambah elemen baru ke BST. */
    public void insert(T value) {
        if (value == null) {
            throw new IllegalArgumentException("Nilai tidak boleh null");
        }
        root = insertRekursif(root, value);
    }

    private Node<T> insertRekursif(Node<T> node, T value) {
        if (node == null) {
            size++;
            return new Node<>(value);
        }
        int cmp = value.compareTo(node.data);
        if (cmp < 0) {
            node.left = insertRekursif(node.left, value);
        } else if (cmp > 0) {
            node.right = insertRekursif(node.right, value);
        }
        // Jika sama (duplikat), diabaikan agar BST tetap bersih
        return node;
    }

    /** Mengecek apakah suatu nilai ada di dalam tree. */
    public boolean contains(T value) {
        if (value == null) {
            return false;
        }
        Node<T> cur = root;
        while (cur != null) {
            int cmp = value.compareTo(cur.data);
            if (cmp == 0) {
                return true;
            }
            cur = (cmp < 0) ? cur.left : cur.right;
        }
        return false;
    }

    /** Menghapus elemen dari tree (jika ada). */
    public boolean remove(T value) {
        if (value == null || root == null) {
            return false;
        }
        int sizeAwal = size;
        root = removeRekursif(root, value);
        return size < sizeAwal;
    }

    private Node<T> removeRekursif(Node<T> node, T value) {
        if (node == null) {
            return null;
        }
        int cmp = value.compareTo(node.data);
        if (cmp < 0) {
            node.left = removeRekursif(node.left, value);
        } else if (cmp > 0) {
            node.right = removeRekursif(node.right, value);
        } else {
            // Node ditemukan
            if (node.left == null) {
                size--;
                return node.right;
            }
            if (node.right == null) {
                size--;
                return node.left;
            }
            // Punya 2 anak: ambil nilai terkecil dari subtree kanan
            T pengganti = findMinNode(node.right).data;
            node.data = pengganti;
            node.right = removeRekursif(node.right, pengganti);
        }
        return node;
    }

    /** Mengambil nilai terkecil di dalam tree. */
    public T findMin() {
        if (root == null) {
            throw new EmptyStructureException("BinaryTree kosong");
        }
        return findMinNode(root).data;
    }

    private Node<T> findMinNode(Node<T> node) {
        Node<T> cur = node;
        while (cur.left != null) {
            cur = cur.left;
        }
        return cur;
    }

    /** Mengambil nilai terbesar di dalam tree. */
    public T findMax() {
        if (root == null) {
            throw new EmptyStructureException("BinaryTree kosong");
        }
        Node<T> cur = root;
        while (cur.right != null) {
            cur = cur.right;
        }
        return cur.data;
    }

    /** Menghitung tinggi tree (tree kosong = 0). */
    public int height() {
        return heightRekursif(root);
    }

    private int heightRekursif(Node<T> node) {
        if (node == null) {
            return 0;
        }
        int kiri = heightRekursif(node.left);
        int kanan = heightRekursif(node.right);
        return 1 + (kiri > kanan ? kiri : kanan);
    }

    /** Traversal Inorder (Kiri - Akar - Kanan), hasilnya terurut. */
    public String inorder() {
        StringBuilder sb = new StringBuilder();
        inorderRekursif(root, sb);
        return sb.toString();
    }

    private void inorderRekursif(Node<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        inorderRekursif(node.left, sb);
        appendData(sb, node.data);
        inorderRekursif(node.right, sb);
    }

    /** Traversal Preorder (Akar - Kiri - Kanan). */
    public String preorder() {
        StringBuilder sb = new StringBuilder();
        preorderRekursif(root, sb);
        return sb.toString();
    }

    private void preorderRekursif(Node<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        appendData(sb, node.data);
        preorderRekursif(node.left, sb);
        preorderRekursif(node.right, sb);
    }

    /** Traversal Postorder (Kiri - Kanan - Akar). */
    public String postorder() {
        StringBuilder sb = new StringBuilder();
        postorderRekursif(root, sb);
        return sb.toString();
    }

    private void postorderRekursif(Node<T> node, StringBuilder sb) {
        if (node == null) {
            return;
        }
        postorderRekursif(node.left, sb);
        postorderRekursif(node.right, sb);
        appendData(sb, node.data);
    }

    private void appendData(StringBuilder sb, T data) {
        if (sb.length() > 0) {
            sb.append(", ");
        }
        sb.append(data);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        root = null;
        size = 0;
    }

    @Override
    public String toString() {
        return "[" + inorder() + "]";
    }
}