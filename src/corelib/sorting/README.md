# corelib.sorting

> Consolidated `Sorter` Utilities · `int[]` and Generic `Comparable<T>` Overloads · Null-Safe Guarding via `cekNull`

Implements six classical sorting algorithms inside `Sorter` with explicit in-place swap/merge helpers so every pass remains readable and testable under `-ea`.

## Scope & Helpers

| Helper / Overload | Role | Notes |
| :--- | :--- | :--- |
| `cekNull` | Guard against `null` array references | Throws before mutating indices |
| `tukar` | In-place element swap | Shared by selection, quick, and heap routines |
| `tukarTerjadi` | Early-exit flag in `bubbleSort` | Stops extra passes on already-sorted input |
| `salinInt` / `salinGeneric` | Slice copy for divide-and-conquer | Pairs with `gabungInt` / `gabungGeneric` |
| `heapifyInt` / `heapifyGeneric` | Max-heap restoration | Backs `heapSort` extraction phases |

## Algorithms in `Sorter`

| Algorithm | Entry Points | Core Mechanism |
| :--- | :--- | :--- |
| Bubble Sort | `bubbleSort` | Adjacent swaps with early exit controlled by `tukarTerjadi` |
| Selection Sort | `selectionSort` | Tracks `idxMin` per pass and swaps via `tukar` |
| Insertion Sort | `insertionSort` | Shifts sorted prefix right to seat `kunci` |
| Merge Sort | `mergeSort` | Splits ranges and merges via `salinInt`/`salinGeneric` and `gabungInt`/`gabungGeneric` |
| Quick Sort | `quickSort` | Partitioning backed by `quickSortInt` and `quickSortGeneric` |
| Heap Sort | `heapSort` | Builds max-heap and extracts via `heapifyInt` and `heapifyGeneric` |

## Interactive Design Notes

<details>
<summary><strong>Quadratic vs. Divide-and-Conquer</strong> — when each path shines</summary>

- `bubbleSort`, `selectionSort`, and `insertionSort` keep overhead low on tiny inputs; `bubbleSort` exits early via `tukarTerjadi` when no swaps occur.
- `mergeSort` favors predictable merging through `salinInt`/`salinGeneric` and `gabungInt`/`gabungGeneric`, trading extra buffer allocation for structural clarity.

</details>

<details>
<summary><strong>Partition & Heap Trade-Offs</strong> — `quickSort` and `heapSort`</summary>

- `quickSortInt` and `quickSortGeneric` operate in-place around pivot boundaries using `tukar`.
- `heapSort` relies on `heapifyInt` and `heapifyGeneric` so heap invariants stay isolated from the outer sort loop.

</details>

## Verification

Run the sorting self-test alongside the rest of the suite from the repository root:

```powershell
java -ea -cp out corelib.test.SortingSelfTest