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
