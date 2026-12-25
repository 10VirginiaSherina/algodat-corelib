# Queue Module (`corelib.queue`)

Implements FIFO, circular-buffer, double-ended, and priority queue variants in pure Java with zero external dependencies, `EmptyStructureException` underflow guards, and no `System.out` calls inside library classes.

## Classes & Design Details

- **`LinkedQueue<T>`**: Node-based FIFO queue designed for sequential `enqueue`, `dequeue`, and `peek` operations without a fixed capacity ceiling.
- **`CircularArrayQueue<T>`**: Contiguous array-backed FIFO queue tracking `depan`, `belakang`, and `jumlah` with modulo wrap-around (`(index + 1) % data.length`). When `jumlah == data.length`, `perbesar` doubles array capacity and linearizes elements starting at `depan`.
- **`DoublyLinkedQueue<T>`**: Double-ended queue (deque) tracking `depan`, `belakang`, and `jumlah`, exposing `addFront`, `addRear`, `removeFront`, `removeRear`, `peekFront`, and `peekRear`.
- **`PriorityQueue<T extends Comparable<T>>`**: Array-backed priority queue (`data`, `jumlah`) where `dequeue` and `peek` select the minimum element via `cariIndeksTerkecil` and shift remaining items left. Rejects `null` entries with `IllegalArgumentException`.

## Interactive Notes

<details>
<summary>Design trade-offs & guard behavior</summary>

- Underflow on `dequeue` or `peek` throws `EmptyStructureException` across variants.
- `PriorityQueue` favors straightforward `cariIndeksTerkecil` readability and easy oral defense (`responsi`) over a binary heap sift implementation.
- `CircularArrayQueue.perbesar` prevents lost ordering when wrapping around the end of `data`.

</details>
