package common;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public final class DatasetReader {
    private DatasetReader() {
    }

    /** Reads one signed integer per nonblank line, preserving file order. */
    public static int[] read(Path path) throws IOException {
        int[] data = new int[1024];
        int size = 0;
        try (BufferedReader reader = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                String value = line.strip();
                if (value.isEmpty()) {
                    continue;
                }
                if (size == data.length) {
                    data = Arrays.copyOf(data, data.length * 2);
                }
                try {
                    data[size] = Integer.parseInt(value);
                    size++;
                } catch (NumberFormatException exception) {
                    throw new IOException("Invalid integer in " + path + " at line " + lineNumber, exception);
                }
            }
        }
        return Arrays.copyOf(data, size);
    }
}
