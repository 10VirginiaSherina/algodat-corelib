package corelib.graph;

import corelib.exception.EmptyStructureException;

/**
 * Graph berbobot sederhana (directed atau undirected) berbasis adjacency list
 * tanpa java.util dan tanpa System.out.
 *
 * @param <T> tipe data vertex
 */
public class WeightedGraph<T> {
    private static class Edge {
        int tujuan;
        int bobot;
        Edge berikutnya;

        Edge(int tujuan, int bobot, Edge berikutnya) {
            this.tujuan = tujuan;
            this.bobot = bobot;
            this.berikutnya = berikutnya;
        }
    }

    private final boolean directed;
    private Object[] vertices;
    private Edge[] adj;
    private int jumlahVertex;

    /** Membuat graph undirected dengan kapasitas awal 8. */
    public WeightedGraph() {
        this(false);
    }

    /** Membuat graph directed atau undirected. */
    public WeightedGraph(boolean directed) {
        this.directed = directed;
        this.vertices = new Object[8];
        this.adj = new Edge[8];
    }

    /** Menambah vertex baru (diabaikan jika sudah ada). */
    public void addVertex(T vertex) {
        if (vertex == null) {
            throw new IllegalArgumentException("Vertex tidak boleh null");
        }
        if (indexOf(vertex) != -1) {
            return;
        }
        if (jumlahVertex == vertices.length) {
            perbesarKapasitas();
        }
        vertices[jumlahVertex] = vertex;
        adj[jumlahVertex] = null;
        jumlahVertex++;
    }

    /** Menambah edge berbobot antar dua vertex. */
    public void addEdge(T dari, T ke, int bobot) {
        if (bobot < 0) {
            throw new IllegalArgumentException("Bobot tidak boleh negatif");
        }
        addVertex(dari);
        addVertex(ke);

        int idxDari = indexOf(dari);
        int idxKe = indexOf(ke);

        adj[idxDari] = new Edge(idxKe, bobot, adj[idxDari]);
        if (!directed && idxDari != idxKe) {
            adj[idxKe] = new Edge(idxDari, bobot, adj[idxKe]);
        }
    }

    /** Mengecek apakah vertex ada di graph. */
    public boolean hasVertex(T vertex) {
        return indexOf(vertex) != -1;
    }

    /** Mengembalikan jumlah vertex. */
    public int vertexCount() {
        return jumlahVertex;
    }

    /** Traversal BFS mulai dari vertex asal (dipisah spasi). */
    @SuppressWarnings("unchecked")
    public String bfs(T mulai) {
        int start = wajibIndex(mulai);
        boolean[] dikunjungi = new boolean[jumlahVertex];
        int[] antrean = new int[jumlahVertex];
        int depan = 0;
        int belakang = 0;

        dikunjungi[start] = true;
        antrean[belakang++] = start;

        StringBuilder hasil = new StringBuilder();
        while (depan < belakang) {
            int saatIni = antrean[depan++];
            if (hasil.length() > 0) {
                hasil.append(' ');
            }
            hasil.append((T) vertices[saatIni]);

            for (Edge e = adj[saatIni]; e != null; e = e.berikutnya) {
                if (!dikunjungi[e.tujuan]) {
                    dikunjungi[e.tujuan] = true;
                    antrean[belakang++] = e.tujuan;
                }
            }
        }
        return hasil.toString();
    }

    /** Traversal DFS mulai dari vertex asal (dipisah spasi). */
    @SuppressWarnings("unchecked")
    public String dfs(T mulai) {
        int start = wajibIndex(mulai);
        boolean[] dikunjungi = new boolean[jumlahVertex];
        StringBuilder hasil = new StringBuilder();
        dfsRekursif(start, dikunjungi, hasil);
        return hasil.toString();
    }

    @SuppressWarnings("unchecked")
    private void dfsRekursif(int idx, boolean[] dikunjungi, StringBuilder hasil) {
        dikunjungi[idx] = true;
        if (hasil.length() > 0) {
            hasil.append(' ');
        }
        hasil.append((T) vertices[idx]);

        for (Edge e = adj[idx]; e != null; e = e.berikutnya) {
            if (!dikunjungi[e.tujuan]) {
                dfsRekursif(e.tujuan, dikunjungi, hasil);
            }
        }
    }

    /**
     * Menghitung jarak terpendek dari vertex asal ke semua vertex (Dijkstra sederhana).
     * Mengembalikan -1 jika vertex tujuan tidak terjangkau.
     */
    public int shortestPath(T asal, T tujuan) {
        int idxAsal = wajibIndex(asal);
        int idxTujuan = wajibIndex(tujuan);

        final int INF = Integer.MAX_VALUE / 4;
        int[] jarak = new int[jumlahVertex];
        boolean[] selesai = new boolean[jumlahVertex];

        for (int i = 0; i < jumlahVertex; i++) {
            jarak[i] = INF;
        }
        jarak[idxAsal] = 0;

        for (int langkah = 0; langkah < jumlahVertex; langkah++) {
            int u = -1;
            int jarakMin = INF;
            for (int i = 0; i < jumlahVertex; i++) {
                if (!selesai[i] && jarak[i] < jarakMin) {
                    jarakMin = jarak[i];
                    u = i;
                }
            }
            if (u == -1) {
                break;
            }
            selesai[u] = true;

            for (Edge e = adj[u]; e != null; e = e.berikutnya) {
                if (!selesai[e.tujuan] && jarak[u] + e.bobot < jarak[e.tujuan]) {
                    jarak[e.tujuan] = jarak[u] + e.bobot;
                }
            }
        }

        return (jarak[idxTujuan] >= INF) ? -1 : jarak[idxTujuan];
    }

    /** Mengosongkan graph. */
    public void clear() {
        for (int i = 0; i < jumlahVertex; i++) {
            vertices[i] = null;
            adj[i] = null;
        }
        jumlahVertex = 0;
    }

    private int indexOf(T vertex) {
        if (vertex == null) {
            return -1;
        }
        for (int i = 0; i < jumlahVertex; i++) {
            if (vertex.equals(vertices[i])) {
                return i;
            }
        }
        return -1;
    }

    private int wajibIndex(T vertex) {
        if (jumlahVertex == 0) {
            throw new EmptyStructureException("WeightedGraph kosong");
        }
        int idx = indexOf(vertex);
        if (idx == -1) {
            throw new IllegalArgumentException("Vertex tidak ditemukan: " + vertex);
        }
        return idx;
    }

    private void perbesarKapasitas() {
        int kapasitasBaru = vertices.length * 2;
        Object[] verticesBaru = new Object[kapasitasBaru];
        Edge[] adjBaru = new Edge[kapasitasBaru];

        for (int i = 0; i < jumlahVertex; i++) {
            verticesBaru[i] = vertices[i];
            adjBaru[i] = adj[i];
        }
        vertices = verticesBaru;
        adj = adjBaru;
    }
}