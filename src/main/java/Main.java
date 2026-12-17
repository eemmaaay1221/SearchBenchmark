import common.DatasetReader;
import exercise1.TargetGenerator;
import exercise2.SequentialSearch;
import exercise3.BinarySearch;
import exercise4.Benchmark;
import exercise4.Benchmark.Measurement;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class Main {
    private static final int[] DATASET_SIZES = {1_000, 10_000, 100_000};
    private static final int TARGET_COUNT = 1_000;
    private static final long TARGET_SEED = 42L;

    private Main() {
    }

    public static void main(String[] args) throws IOException {
        boolean checkDatasets = args.length == 1 && args[0].equals("--check-datasets");
        if (args.length != 0 && !checkDatasets) {
            System.err.println("Usage: java -cp target/classes Main [--check-datasets]");
            return;
        }

        int[][] datasets = new int[DATASET_SIZES.length][];
        for (int i = 0; i < DATASET_SIZES.length; i++) {
            int expectedSize = DATASET_SIZES[i];
            Path path = Path.of("datasets", "data-" + expectedSize + ".txt");
            datasets[i] = DatasetReader.read(path);
            if (datasets[i].length != expectedSize) {
                throw new IOException(path + " must contain " + expectedSize + " integers");
            }
            if (checkDatasets) {
                System.out.println(path + " contains " + datasets[i].length + " integers.");
            }
        }

        if (checkDatasets) {
            return;
        }

        try {
            runBenchmark(datasets);
        } catch (UnsupportedOperationException pendingExercise) {
            System.err.println("Benchmark pending. " + pendingExercise.getMessage());
        }
    }

    private static void runBenchmark(int[][] datasets) {
        TargetGenerator generator = new TargetGenerator();
        SequentialSearch sequential = new SequentialSearch();
        BinarySearch binary = new BinarySearch();
        Benchmark benchmark = new Benchmark();
        List<Measurement> measurements = new ArrayList<>();

        for (int[] data : datasets) {
            int[] targets = generator.generate(data, TARGET_COUNT, TARGET_SEED);

            long sortStart = System.nanoTime();
            int[] sortedData = binary.sortedCopy(data);
            long sortNanos = System.nanoTime() - sortStart;

            measurements.add(benchmark.measure("Sequential", sequential, data, targets, 0));
            measurements.add(benchmark.measure("Binary", binary, sortedData, targets, sortNanos));
        }

        benchmark.printTable(measurements, System.out);
    }
}
