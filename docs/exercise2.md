# Exercise 2 — Sequential search

Branch `feature/exercise-2-sequential`

Work in `SequentialSearch.java`, `SequentialSearchTest.java`, and this guide.

Implement `SearchAlgorithm.search` on the original array. Scan left to right,
count each inspected element once, and return the first matching index.
Return `-1` after scanning all elements if the target is absent. An empty
array yields zero comparisons. Preserve the input order.

Enable the starter tests and run `mvn -Dtest=SequentialSearchTest test`.
Explain the worst-case O(n) complexity and include passing test output in the
pull request.

## Time complexity

- **Worst case O(n)** — If the target is absent or first appears at the last
  index, the search compares all n elements with the target exactly once.
- **Best case O(1)** — If the first element matches, the search returns after
  one comparison regardless of array length. An empty array takes zero comparisons.
