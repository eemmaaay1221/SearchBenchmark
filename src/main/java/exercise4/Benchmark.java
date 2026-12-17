package exercise4;

import common.SearchAlgorithm;

import java.io.PrintStream;
import java.util.List;

public final class Benchmark {
    public record Measurement(int datasetSize, String algorithm, int searches,
                              long comparisons, double seconds, double comparisonsPerSecond,
                              double averageComparisons, double sortingSeconds) {
    }

    /**
     * Times one call per target with System.nanoTime() and sums the comparisons.
     * The sorting duration is measured by the caller and excluded from search time.
     * Use zero for the average with no searches and for throughput with zero elapsed time.
     */
    public Measurement measure(String name, SearchAlgorithm algorithm, int[] data,
                               int[] targets, long sortingNanos) {
        // TODO: Exercise 4
        throw new UnsupportedOperationException("Exercise 4: measure benchmark results.");
    }

    /** Prints the comparative results table to the supplied stream. */
    public void printTable(List<Measurement> measurements, PrintStream output) {
        // TODO: Exercise 4
        throw new UnsupportedOperationException("Exercise 4: print the benchmark table.");
    }
}
