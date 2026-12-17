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
        long comparisons = 0;
        long start = System.nanoTime();
        for (int target : targets) {
            comparisons += algorithm.search(data, target).comparisons();
        }
        double seconds = (System.nanoTime() - start) / 1_000_000_000.0;
        double rate = seconds == 0 ? 0 : comparisons / seconds;
        double average = targets.length == 0 ? 0 : (double) comparisons / targets.length;
        double sortingSeconds = sortingNanos / 1_000_000_000.0;
        return new Measurement(data.length, name, targets.length, comparisons,
                seconds, rate, average, sortingSeconds);
    }

    /** Prints the comparative results table to the supplied stream. */
    public void printTable(List<Measurement> measurements, PrintStream output) {
        output.println("Dataset | Algorithm | Comparisons | Time (s) | Comparisons/s | Average Comparisons | Sorting Time (s)");
        for (Measurement row : measurements) {
            output.printf("%d | %s | %d | %s | %s | %s | %s%n",
                    row.datasetSize(), row.algorithm(), row.comparisons(), row.seconds(),
                    row.comparisonsPerSecond(), row.averageComparisons(), row.sortingSeconds());
        }
    }
}
