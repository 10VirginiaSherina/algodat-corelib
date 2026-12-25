# corelib.tree

> Recursive Binary Search Tree Operations · String-Based Traversals · Explicit Height & Minimum Helpers

Implements `BinaryTree` with recursive mutation, predecessor/successor-style minimum lookup, height calculation, and traversal formatting without embedding `System.out` inside core logic.

## Core Operations

| Operation | Entry / Helper | Notes |
| :--- | :--- | :--- |
| Insertion | `insertRekursif` | Places keys recursively while preserving BST ordering |
| Deletion | `removeRekursif` | Handles leaf, single-child, and two-child removal cases |
| Minimum Lookup | `findMinNode` | Walks left descendants to locate the smallest subtree node |
| Height Calculation | `heightRekursif` | Computes subtree depth from recursive child heights |

## Traversals

| Traversal | Order | Output Style |
| :--- | :--- | :--- |
| In-Order | `inorder` | Left -> root -> right (sorted sequence on valid BSTs) |
| Pre-Order | `preorder` | Root -> left -> right (useful for structural snapshots) |
| Post-Order | `postorder` | Left -> right -> root (bottom-up teardown/evaluation) |

## Interactive Design Notes

<details>
<summary><strong>Deletion &amp; Minimum Guard</strong> — <code>removeRekursif</code> with <code>findMinNode</code></summary>

- Removing a node with two children delegates subtree replacement to `findMinNode` so BST ordering stays intact.
- Returning formatted traversal strings instead of printing directly makes assertions in `TreeSelfTest` straightforward.

</details>

<details>
<summary><strong>Depth &amp; Balance Caveat</strong> — <code>heightRekursif</code> on skewed inputs</summary>

- `heightRekursif` measures recursion depth directly, so monotonic insertions degrade toward linear call-stack usage without self-balancing rotations.

</details>

## Verification

Run the tree self-test from the repository root:

```powershell
java -ea -cp out corelib.test.TreeSelfTest