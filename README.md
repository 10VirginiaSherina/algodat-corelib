<<<<<<< HEAD

=======
# algodat-corelib

> Pure Java Data Structures & Algorithms Library · Zero External Dependencies · Defensive `EmptyStructureException` · No `System.out` in Core Classes

Built as a self-contained coursework library in **corelib** where every module favors readable invariants, generic `<T>` support where appropriate, and standalone `-ea` verification in `test/corelib/test/`.

## Topic Mapping

### Structures

| Structure | Docs |
| :--- | :--- |
| `EmptyStructureException` | [README](src/corelib/exception/README.md) |
| `SinglyLinkedList<T>` | [README](src/corelib/linkedlist/README.md) |
| `DoublyLinkedList<T>` | [README](src/corelib/linkedlist/README.md) |
| `CircularSinglyLinkedList<T>` | [README](src/corelib/linkedlist/README.md) |
| `CircularDoublyLinkedList<T>` | [README](src/corelib/linkedlist/README.md) |
| `LinkedQueue<T>` | [README](src/corelib/queue/README.md) |
| `CircularArrayQueue<T>` | [README](src/corelib/queue/README.md) |
| `DoublyLinkedQueue<T>` | [README](src/corelib/queue/README.md) |
| `PriorityQueue<T>` | [README](src/corelib/queue/README.md) |
| `LinkedStack<T>` | [README](src/corelib/stack/README.md) |
| `ArrayStack<T>` | [README](src/corelib/stack/README.md) |
| `BinaryTree<T>` | [README](src/corelib/tree/README.md) |
| `WeightedGraph<T>` | [README](src/corelib/graph/README.md) |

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
>>>>>>> 42c4e7d (Simplify README tables for Structures and Algorithms)
