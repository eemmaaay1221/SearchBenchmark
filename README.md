# SearchBenchmark

SearchBenchmark is a Java 17 and Maven starter project for comparing sequential
and binary search over the same 1,000 reproducible targets per dataset.

## Build and run

Run these commands from the repository root with JDK 17 or later and Maven
3.9 or later.

```sh
mvn test
mvn package
java -cp target/classes Main --check-datasets
java -cp target/classes Main
```

The dataset check verifies that the three input files are readable and contain
1,000, 10,000, and 100,000 integers. The benchmark command reports a pending
exercise until all four implementations are integrated. The 20 starter test
cases are disabled in the baseline. Each contributor enables and runs the
tests for their exercise as part of their pull request.

## Shared contracts

- `DatasetReader` reads one signed integer per nonblank line, preserving file order.
  The baseline fixtures contain distinct, shuffled even integers. Keep the committed
  datasets identical on all exercise branches.
- `SearchAlgorithm.search(int[] data, int target)` returns a `SearchResult`
  with a zero-based index or `-1` for a miss. Count one comparison per
  inspected element. An empty array returns index `-1` with zero comparisons.
- `Main` generates one target array per dataset using seed `42` and passes
  it to both searches. Sequential search uses the original order and binary
  search uses a sorted copy. Each result index refers to the array that was searched.
- `Main` measures the creation of the sorted copy separately. The benchmark
  records total comparisons, elapsed search time in seconds, comparisons
  per second, average comparisons per search, and sorting time in seconds.

## GitHub Flow

Create each feature branch from the same boilerplate commit on `main`.

| Branch | Guide | Local test command |
| --- | --- | --- |
| `feature/exercise-1-dataset` | [Targets](docs/exercise1.md) | `mvn -Dtest=TargetGeneratorTest test` |
| `feature/exercise-2-sequential` | [Sequential search](docs/exercise2.md) | `mvn -Dtest=SequentialSearchTest test` |
| `feature/exercise-3-binary` | [Binary search](docs/exercise3.md) | `mvn -Dtest=BinarySearchTest test` |
| `feature/exercise-4-benchmark` | [Benchmark](docs/exercise4.md) | `mvn -Dtest=BenchmarkTest test` |

Each contributor edits the source, JUnit test class, and guide assigned to
their exercise. Push descriptive commits in English, open a pull request
against `main`, and include the local test output. Request a teammate's
review and merge after approval and a successful Maven check in GitHub Actions.

Example commits include `feat: implement sequential search`,
`test: add sequential search unit tests`, and
`docs: explain sequential search complexity`.
