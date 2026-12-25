# Graph Module (`corelib.graph`)

Implements a zero-dependency weighted graph in pure Java using adjacency lists, manual index queues, recursion, and dense Dijkstra shortest-path computation without `java.util` or console output inside library classes.

## Classes & Design Details

- **`WeightedGraph<T>`**: Stores vertex labels in `vertices`, adjacency-list heads in `adj` (linked `Edge` nodes with `tujuan`, `bobot`, and `berikutnya`), a `directed` mode flag, and `jumlahVertex`.
  - **Vertex & Edge Management**: `addVertex` registers unique vertices (resizing via `perbesarKapasitas` when full); `addEdge` rejects negative weights, validates endpoints with `wajibIndex`, and mirrors the edge in reverse when `!directed`.
  - **Queries & Reset**: `hasVertex`, `vertexCount`, and `clear` expose graph state and reset internal arrays cleanly.
  - **Traversals**: `bfs` traverses level-by-level using an index queue (`antrean`, `depan`, `belakang`) and `dikunjungi` array; `dfs` delegates to recursive `dfsRekursif`.
  - **Shortest Path**: `shortestPath(T asal, T tujuan)` computes the shortest path weight using `INF`, `jarak`, and `selesai`, returning `-1` when no path exists.

## Interactive Notes

<details>
<summary>Edge cases & lookup behavior</summary>

- `wajibIndex` throws `EmptyStructureException` when the graph is empty and `IllegalArgumentException` for unknown vertices.
- Calling `addEdge` repeatedly on the same pair prepends another `Edge` node rather than overwriting earlier weights.
- Negative weights are rejected upfront so Dijkstra assumptions remain intact.

</details>
