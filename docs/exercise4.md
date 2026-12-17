# Exercise 4 - Performance benchmark

Each row shows one dataset size and one search algorithm.

- Comparisons counts all the values checked across all searches.
- Time (s) shows how long the searches took.
- Comparisons/s is the total comparisons divided by search time.
- Average Comparisons is the total comparisons divided by the number of searches.
- Sorting Time (s) shows how long it took to prepare the sorted copy.

A higher rate can still mean a longer search time. For example, checking
1,000 values at 500 comparisons per second takes 2 seconds. Checking only
100 values at 100 comparisons per second takes 1 second.

Compare search times for the same dataset and targets. If you need to sort
the data first, add the sorting time once to get the total time.

Run the tests with `mvn -Dtest=BenchmarkTest test`.
