# Exercise 4 — Performance benchmark

Branch `feature/exercise-4-benchmark`

Work in `Benchmark.java`, `BenchmarkTest.java`, and this guide.

Implement `measure` by timing the search loop with `System.nanoTime()` and
summing comparison counts in a `long`. The caller supplies the measured
sorting duration in nanoseconds. Use these formulas.

```java
double seconds = (endTime - startTime) / 1_000_000_000.0;
double comparisonsPerSecond = seconds == 0 ? 0 : comparisons / seconds;
double averageComparisons = searches == 0 ? 0 : (double) comparisons / searches;
double sortingSeconds = sortingNanos / 1_000_000_000.0;
```

Implement `printTable` with these columns in order.

| Dataset | Algorithm | Comparisons | Time (s) | Comparisons/s | Average Comparisons | Sorting Time (s) |
| --- | --- | --- | --- | --- | --- | --- |

Use small lambda implementations of `SearchAlgorithm` for unit tests. Assert
counts and arithmetic without timing thresholds. Enable the starter tests
and run `mvn -Dtest=BenchmarkTest test`. Include passing test output in the
pull request. Interpret the integrated results once both searches are
available. A higher comparison rate alone does not imply lower search time.
