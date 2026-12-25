# Exception Module (`corelib.exception`)

Defines defensive exception types shared across `corelib` so empty-state errors stay explicit, consistent, and free of checked-exception boilerplate.

## Classes & Design Details

- **`EmptyStructureException`**: Extends `RuntimeException` and is thrown when reading, popping, removing, or traversing an empty structure. Provides constructors accepting a message (`String`) or a message and cause (`Throwable`), allowing callers and self-tests to catch empty-state violations directly.

## Interactive Notes

<details>
<summary>Why unchecked instead of checked?</summary>

Structures such as `SinglyLinkedList`, `CircularArrayQueue`, `PriorityQueue`, `BinaryTree`, and `WeightedGraph` keep their method signatures clean while still letting tests verify guards with `try / catch (EmptyStructureException)`.

</details>
