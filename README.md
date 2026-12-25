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

### Algorithms & Key Procedures

| Algorithm / Procedure | Description | Module |
| :--- | :--- | :--- |
| Empty-State Guards | Throws `EmptyStructureException` on invalid reads or removals across empty structures | `exception` |
| List Traversal & Rotation | Index checks, `sama` equality comparisons, and circular `rotate` / `rotateForward` / `rotateBackward` | `linkedlist` |
| Wrap-Around & Priority Selection | Modulo FIFO indexing (`depan`, `belakang`, `jumlah`, `perbesar`) and minimum lookup via `cariIndeksTerkecil` | `queue` |
| Infix-to-Postfix Conversion | Validates `saldoKurung`, applies `prioritas`, and emits postfix tokens in `ExpressionConverter.infixToPostfix` | `stack` |
| Bubble Sort | Adjacent swaps in `Sorter.bubbleSort` with early exit via `tukarTerjadi` | `sorting` |
| Selection Sort | Picks the minimum element per pass using `idxMin` and `tukar` | `sorting` |
| Insertion Sort | Shifts sorted elements right to place `kunci` in `Sorter.insertionSort` | `sorting` |
| Merge Sort | Divide-and-conquer sorting via `salinInt`/`salinGeneric` and `gabungInt`/`gabungGeneric` | `sorting` |
| Quick Sort | Partition-based sorting in `quickSortInt` and `quickSortGeneric` | `sorting` |
| Heap Sort | Max-heap extraction backed by `heapifyInt` and `heapifyGeneric` | `sorting` |
| BST Mutation & Traversals | Recursive `insertRekursif`, `removeRekursif`, `findMinNode`, `heightRekursif`, and `inorder`/`preorder`/`postorder` | `tree` |
| BFS / DFS | Level-order `bfs` with `antrean`/`dikunjungi` and recursive `dfsRekursif` | `graph` |
| Dijkstra | Shortest-path search in `WeightedGraph.shortestPath` using `INF`, `jarak`, and `selesai` | `graph` |

## Repository Layout

```text
algodat-corelib/
├── README.md                  <- interactive overview & topic mapping
├── .gitignore                 <- excludes out/ and generated docs/api/
├── src/corelib/
│   ├── exception/             <- README.md, EmptyStructureException.java
│   ├── graph/                 <- README.md, WeightedGraph.java
│   ├── linkedlist/            <- README.md, Singly/Doubly/Circular variants
│   ├── queue/                 <- README.md, Linked/CircularArray/DoublyLinked/PriorityQueue
│   ├── sorting/               <- README.md, Sorter.java
│   ├── stack/                 <- README.md, LinkedStack/ArrayStack/ExpressionConverter
│   └── tree/                  <- README.md, BinaryTree.java
└── test/corelib/test/         <- 9 standalone *SelfTest.java runners