# Linked List Module (`corelib.linkedlist`)

Implements four generic node-based list variants in pure Java with zero external dependencies, defensive `EmptyStructureException` guards, and no `System.out` calls inside library classes.

## Classes & Design Details

- **`SinglyLinkedList<T>`**: Forward-only `Node<E>` chain tracking `head` and `size`. Supports `addFirst`, `addLast`, `insertAt`, `getFirst`, `getLast`, `getAt`, `removeFirst`, `removeAt`, `remove`, `contains`, `indexOf`, `clear`, and null-safe `sama` equality checks.
- **`DoublyLinkedList<T>`**: Bidirectional `Node<E>` chain maintaining both `head` and `tail` with `prev` and `next` pointers. Adds `toForwardString` and `toBackwardString` alongside index-based insertion, lookup, removal, and `sama`.
- **`CircularSinglyLinkedList<T>`**: Circular singly linked list keeping `tail.next == head` whenever non-empty. Includes `rotate` to shift `head` and `tail` forward by one node.
- **`CircularDoublyLinkedList<T>`**: Circular doubly linked list keeping both `tail.next == head` and `head.prev == tail`. Includes `rotateForward`, `rotateBackward`, and `toBackwardString`.

## Interactive Notes

<details>
<summary>Bounds checks & pointer invariants</summary>

- Reading or removing from an empty list throws `EmptyStructureException`.
- Index-based operations (`insertAt`, `getAt`, `removeAt`) validate bounds and throw `IndexOutOfBoundsException` when out of range.
- Circular variants explicitly reset `head` and `tail` to `null` when the last remaining element is removed.

</details>
