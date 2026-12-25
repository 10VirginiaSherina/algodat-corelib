# algodat-corelib

> Pure Java Data Structures & Algorithms Library · Zero External Dependencies · Defensive `EmptyStructureException` · No `System.out` in Core Classes

Built as a self-contained coursework library in **corelib** where every module favors readable invariants, generic `<T>` support where appropriate, and standalone `-ea` verification in `test/corelib/test/`.

## Topic Mapping

### Structures

| Module | Docs |
| :--- | :--- |
| `exception` | [README](src/corelib/exception/README.md) |
| `linkedlist` | [README](src/corelib/linkedlist/README.md) |
| `queue` | [README](src/corelib/queue/README.md) |
| `stack` | [README](src/corelib/stack/README.md) |
| `sorting` | [README](src/corelib/sorting/README.md) |
| `tree` | [README](src/corelib/tree/README.md) |
| `graph` | [README](src/corelib/graph/README.md) |

### Algorithms

| Algorithm | Description | Docs |
| :--- | :--- | :--- |
| Bubble Sort | Adjacent swaps in `Sorter.bubbleSort` with early exit via `tukarTerjadi` | [README](src/corelib/sorting/README.md) |
| Selection Sort | Picks the minimum element per pass using `idxMin` and `tukar` | [README](src/corelib/sorting/README.md) |
| Insertion Sort | Shifts sorted elements right to place `kunci` in `Sorter.insertionSort` | [README](src/corelib/sorting/README.md) |
| Merge Sort | Divide-and-conquer sorting via `salinInt`/`salinGeneric` and `gabungInt`/`gabungGeneric` | [README](src/corelib/sorting/README.md) |
| Quick Sort | Partition-based sorting in `quickSortInt` and `quickSortGeneric` | [README](src/corelib/sorting/README.md) |
| Heap Sort | Max-heap extraction backed by `heapifyInt` and `heapifyGeneric` | [README](src/corelib/sorting/README.md) |
| BFS / DFS | Level-order `bfs` with `antrean`/`dikunjungi` and recursive `dfsRekursif` | [README](src/corelib/graph/README.md) |
| Dijkstra | Shortest-path search in `WeightedGraph.shortestPath` using `INF`, `jarak`, and `selesai` | [README](src/corelib/graph/README.md) |

## Repository Layout

```text
algodat-corelib/
|-- README.md                  <- interactive overview & topic mapping
|-- .gitignore                 <- excludes out/ and generated docs/api/
|-- src/corelib/
|   |-- exception/             <- README.md, EmptyStructureException.java
|   |-- graph/                 <- README.md, WeightedGraph.java
|   |-- linkedlist/            <- README.md, Singly/Doubly/Circular variants
|   |-- queue/                 <- README.md, Linked/CircularArray/DoublyLinked/PriorityQueue
|   |-- sorting/               <- README.md, Sorter.java
|   |-- stack/                 <- README.md, LinkedStack/ArrayStack/ExpressionConverter
|   `-- tree/                  <- README.md, BinaryTree.java
`-- test/corelib/test/         <- 9 standalone *SelfTest.java runners
```

## Interactive Module Notes

<details>
<summary><strong>Exception & Linked List</strong> - guards, pointers, and rotation</summary>

- `EmptyStructureException` keeps empty-state checks explicit without checked-exception clutter.
- `SinglyLinkedList`, `DoublyLinkedList`, `CircularSinglyLinkedList`, and `CircularDoublyLinkedList` preserve invariants on `head`, `tail`, and `size` while using `sama` for null-safe comparisons.
- [Open Linked List README](src/corelib/linkedlist/README.md) · [Open Exception README](src/corelib/exception/README.md)

</details>

<details>
<summary><strong>Queue & Stack</strong> - FIFO, deque, priority, LIFO, and infix-to-postfix</summary>

- `CircularArrayQueue` wraps indices with `depan`, `belakang`, and `jumlah`, resizing via `perbesar`.
- `PriorityQueue` picks the minimum element with `cariIndeksTerkecil`.
- `ExpressionConverter` converts infix expressions to postfix using `prioritas` and `saldoKurung`.
- [Open Queue README](src/corelib/queue/README.md) · [Open Stack README](src/corelib/stack/README.md)

</details>

<details>
<summary><strong>Sorting, Tree & Graph</strong> - consolidated algorithms, BST, and shortest paths</summary>

- `Sorter` groups six algorithms with `tukar`, `cekNull`, `gabungInt`/`gabungGeneric`, `salinInt`/`salinGeneric`, and `heapifyInt`/`heapifyGeneric`.
- `BinaryTree` implements `insertRekursif`, `removeRekursif`, `findMinNode`, `heightRekursif`, and string-based traversals.
- `WeightedGraph` runs `bfs`, `dfsRekursif`, and dense Dijkstra (`INF`, `jarak`, `selesai`).
- [Open Sorting README](src/corelib/sorting/README.md) · [Open Tree README](src/corelib/tree/README.md) · [Open Graph README](src/corelib/graph/README.md)

</details>

## Quick Verification (PowerShell)

Compile all sources and run all 9 self-tests using `javac -encoding UTF-8 -d out` and `java -ea -cp out corelib.test.<Name>SelfTest`.
