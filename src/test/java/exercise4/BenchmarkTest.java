package exercise4;

import common.SearchResult;
import exercise4.Benchmark.Measurement;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BenchmarkTest {
    private final Benchmark benchmark = new Benchmark();

    @Test
    void searchesOncePerTargetInOrder() {
        List<Integer> calls = new ArrayList<>();
        Measurement result = benchmark.measure("Example", (data, target) -> {
            calls.add(target);
            return new SearchResult(-1, 1);
        }, new int[]{5, 9}, new int[]{9, 11, 9}, 0);
        assertEquals(List.of(9, 11, 9), calls);
        assertEquals(3, result.searches());
        assertEquals(2, result.datasetSize());
    }

    @Test
    void sumsComparisonCountsUsingALongAndCalculatesTheAverage() {
        Measurement result = benchmark.measure("Example",
                (data, target) -> new SearchResult(-1, target == 6 ? Integer.MAX_VALUE : 2),
                new int[]{5}, new int[]{6, 7}, 0);
        assertEquals(2_147_483_649L, result.comparisons());
        assertEquals(1_073_741_824.5, result.averageComparisons());
    }

    @Test
    void convertsSortingTimeAndCalculatesSearchThroughput() {
        Measurement result = benchmark.measure("Example",
                (data, target) -> new SearchResult(-1, 1),
                new int[]{5}, new int[]{6}, 125_000_000L);
        assertEquals(0.125, result.sortingSeconds());
        assertTrue(result.seconds() >= 0);
        double expectedThroughput = result.seconds() == 0 ? 0 : result.comparisons() / result.seconds();
        assertEquals(expectedThroughput, result.comparisonsPerSecond());
    }

    @Test
    void usesZeroForAverageAndThroughputWithNoTargets() {
        Measurement result = benchmark.measure("Example", (data, target) -> {
            fail("The algorithm should not run when there are no targets");
            return new SearchResult(-1, 0);
        }, new int[]{5}, new int[0], 0);
        assertEquals(0, result.searches());
        assertEquals(0, result.comparisons());
        assertEquals(0.0, result.averageComparisons());
        assertEquals(0.0, result.comparisonsPerSecond());
    }

    @Test
    void printsTheMetricsAndAlgorithmName() {
        Measurement result = new Measurement(2, "Example", 1, 2, 0.5, 4, 2, 0);
        ByteArrayOutputStream bytes = new ByteArrayOutputStream();
        try (PrintStream output = new PrintStream(bytes, true, StandardCharsets.UTF_8)) {
            Measurement other = new Measurement(4, "Other", 2, 3, 1, 3, 1.5, 0.25);
            benchmark.printTable(List.of(result, other), output);
        }
        String table = bytes.toString(StandardCharsets.UTF_8);
        assertTrue(table.contains("Dataset"));
        assertTrue(table.contains("Comparisons/s"));
        assertTrue(table.contains("Average Comparisons"));
        assertTrue(table.contains("Sorting Time (s)"));
        List<String> lines = table.lines().toList();
        assertEquals(3, lines.size());
        assertEquals("2 | Example | 2 | 0.5 | 4.0 | 2.0 | 0.0", lines.get(1));
        assertEquals("4 | Other | 3 | 1.0 | 3.0 | 1.5 | 0.25", lines.get(2));
    }
}
