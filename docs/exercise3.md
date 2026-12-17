# Exercise 3 — Binary search

Branch `feature/exercise-3-binary`

## Prepare the array

`sortedCopy` copies the array and sorts the copy from smallest to largest.
The original array stays the same. Copying takes O(n) time and O(n) extra
space. Sorting takes O(n log n) time. You can reuse the sorted copy for
many searches.

## Search the sorted copy

`search` checks the middle value and counts one comparison per check.
If the value matches, it returns its index in the sorted copy. Otherwise,
it skips half of the remaining values. This is why the search takes
O(log n) time in the worst case. If the target is missing, the index is
`-1`. An empty array needs zero comparisons.

Run the tests with `mvn -Dtest=BinarySearchTest test`.
