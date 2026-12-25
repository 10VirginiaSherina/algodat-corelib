# algodat-corelib

> Pure Java Data Structures & Algorithms Library · Zero External Dependencies · Defensive `EmptyStructureException` · No `System.out` in Core Classes

Built as a self-contained coursework library in **corelib** where every module favors readable invariants, generic `<T>` support where appropriate, and standalone `-ea` verification in `test/corelib/test/`.

## Topic Mapping

### Structures

| Structure | Package | Order / Mode | Underlying Design | Docs |
| :--- | :--- | :--- | :--- | :--- |
| `EmptyStructureException` | `corelib.exception` | Guard | Unchecked `RuntimeException` for empty states | [README](src/corelib/exception/README.md) |
| `SinglyLinkedList<T>` | `corelib.linkedlist` | Linear | Forward `Node<E>` chain (`head`, `size`, `sama`) | [README](src/corelib/linkedlist/README.md) |
| `DoublyLinkedList<T>` | `corelib.linkedlist` | Bidirectional | `Node<E>` with `prev`/`next` (`head`, `tail`, `size`) | [README](src/corelib/linkedlist/README.md) |
| `CircularSinglyLinkedList<T>` | `corelib.linkedlist` | Circular | `tail.next == head` with `rotate` | [README](src/corelib/linkedlist/README.md) |
| `CircularDoublyLinkedList<T>` | `corelib.linkedlist` | Circular Bi-dir | `tail.next == head` & `head.prev == tail` | [README](src/corelib/linkedlist/README.md) |
| `LinkedQueue<T>` | `corelib.queue` | FIFO | Linked nodes for sequential enqueue/dequeue | [README](src/corelib/queue/README.md) |
| `CircularArrayQueue<T>` | `corelib.queue` | FIFO Circular | Array wrap-around (`depan`, `belakang`, `jumlah`, `perbesar`) | [README](src/corelib/queue/README.md) |
| `DoublyLinkedQueue<T>` | `corelib.queue` | Deque | Doubly linked nodes (`depan`, `belakang`, `jumlah`) | [README](src/corelib/queue/README.md) |
| `PriorityQueue<T>` | `corelib.queue` | Priority (min) | Array-backed `cariIndeksTerkecil` selection | [README](src/corelib/queue/README.md) |
| `LinkedStack<T>` | `corelib.stack` | LIFO | Linked nodes for push/pop/peek | [README](src/corelib/stack/README.md) |
| `ArrayStack<T>` | `corelib.stack` | LIFO | Dynamic array (`atas`, `data`) + `ExpressionConverter` | [README](src/corelib/stack/README.md) |
| `BinaryTree<T>` | `corelib.tree` | BST | Recursive `Node<E>` (`root`, `size`, `insertRekursif`, `removeRekursif`) | [README](src/corelib/tree/README.md) |
| `WeightedGraph<T>` | `corelib.graph` | Directed / Undirected | Adjacency list (`vertices`, `adj`, `jumlahVertex`) | [README](src/corelib/graph/README.md) |

### Algorithms

| Algorithm | Entry Point | Input Types | Time (worst) | Extra Space | Docs |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Bubble Sort | `Sorter.bubbleSort` | `int[]`, `T[]` | `O(n^2)` | `O(1)` | [README](src/corelib/sorting/README.md) |
| Selection Sort | `Sorter.selectionSort` | `int[]`, `T[]` | `O(n^2)` | `O(1)` | [README](src/corelib/sorting/README.md) |
| Insertion Sort | `Sorter.insertionSort` | `int[]`, `T[]` | `O(n^2)` | `O(1)` | [README](src/corelib/sorting/README.md) |
| Merge Sort | `Sorter.mergeSort` | `int[]`, `T[]` | `O(n log n)` | `O(n)` | [README](src/corelib/sorting/README.md) |
| Quick Sort | `Sorter.quickSort` | `int[]`, `T[]` | `O(n^2)` | `O(log n)` avg | [README](src/corelib/sorting/README.md) |
| Heap Sort | `Sorter.heapSort` | `int[]`, `T[]` | `O(n log n)` | `O(1)` | [README](src/corelib/sorting/README.md) |
| BFS / DFS | `WeightedGraph.bfs` / `dfs` | Vertex `T` | `O(V + E)` | `O(V)` | [README](src/corelib/graph/README.md) |
| Dijkstra | `WeightedGraph.shortestPath` | Vertex `T` | `O(V^2 + E)` | `O(V)` | [README](src/corelib/graph/README.md) |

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
