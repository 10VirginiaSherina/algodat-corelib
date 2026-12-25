# corelib.stack

> LIFO Stack Implementations & Expression Conversion · Defensive `EmptyStructureException` · Balanced Parenthesis Checks

Provides node-backed and array-backed stack abstractions alongside `ExpressionConverter` so push/pop invariants and infix-to-postfix transformations stay isolated and easy to verify.

## Components

| Component | Role | Key Details |
| :--- | :--- | :--- |
| `LinkedStack` | Pointer-based LIFO stack | Tracks top node and size with zero fixed-capacity ceiling |
| `ArrayStack` | Contiguous buffer LIFO stack | Uses `atas` to index the active top element and resizes on demand |
| `ExpressionConverter` | Infix-to-postfix pipeline | Coordinates `saldoKurung`, `prioritas`, and `infixToPostfix` |

## Key Procedures

| Procedure | Responsibility | Guard / Behavior |
| :--- | :--- | :--- |
| `saldoKurung` | Checks bracket/parenthesis balance | Rejects mismatched or unclosed delimiters early |
| `prioritas` | Resolves operator precedence | Orders arithmetic operators before emitting postfix tokens |
| `infixToPostfix` | Translates infix tokens to postfix | Relies on `saldoKurung` and `prioritas` for operator draining |

## Interactive Design Notes

<details>
<summary><strong>Linked vs. Array Top Tracking</strong> — pointer links vs. <code>atas</code></summary>

- `LinkedStack` avoids capacity shifts by linking nodes directly from the head, while `ArrayStack` keeps cache-friendly locality anchored by `atas`.
- Popping or peeking an empty stack raises `EmptyStructureException` consistently across both variants.

</details>

<details>
<summary><strong>Expression Parsing Flow</strong> — validation before emission</summary>

- `ExpressionConverter.infixToPostfix` verifies structure with `saldoKurung` first so malformed expressions fail loudly instead of producing partial output.
- Precedence comparisons inside `prioritas` keep operator-stack flushing deterministic.

</details>

## Verification

Run the stack self-test from the repository root:

```powershell
java -ea -cp out corelib.test.StackSelfTest