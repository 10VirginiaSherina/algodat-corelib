package corelib.test;

import corelib.exception.EmptyStructureException;
import corelib.graph.WeightedGraph;

public final class GraphSelfTest {
    private GraphSelfTest() {
    }

    public static void main(String[] args) {
        WeightedGraph<String> graph = new WeightedGraph<>(false);

        boolean kenaError = false;
        try {
            graph.bfs("A");
        } catch (EmptyStructureException e) {
            kenaError = true;
        }
        if (!kenaError) {
            throw new AssertionError("bfs pada graph kosong harus lempar exception");
        }

        graph.addEdge("A", "B", 4);
        graph.addEdge("A", "C", 2);
        graph.addEdge("C", "B", 1);
        graph.addEdge("B", "D", 5);
        graph.addEdge("C", "D", 8);
        graph.addVertex("E");

        cek(5, graph.vertexCount(), "jumlah vertex salah");
        cek(true, graph.hasVertex("C"), "hasVertex(C) salah");
        cek("A C B D", graph.bfs("A"), "BFS salah");
        cek("A C D B", graph.dfs("A"), "DFS salah");
        cek(0, graph.shortestPath("A", "A"), "jarak ke diri sendiri harus 0");
        cek(3, graph.shortestPath("A", "B"), "shortestPath A->B harus 3");
        cek(8, graph.shortestPath("A", "D"), "shortestPath A->D harus 8");
        cek(-1, graph.shortestPath("A", "E"), "vertex terpisah harus -1");

        System.out.println("GraphSelfTest: ALL PASSED");
    }

    private static void cek(Object expected, Object actual, String pesan) {
        if (expected == null ? actual != null : !expected.equals(actual)) {
            throw new AssertionError(pesan + " (expected=" + expected + ", actual=" + actual + ")");
        }
    }
}