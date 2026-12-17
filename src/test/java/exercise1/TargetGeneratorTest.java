package exercise1;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

@Disabled("Enable when Exercise 1 is implemented")
class TargetGeneratorTest {
    private final TargetGenerator generator = new TargetGenerator();
    private final int[] data = {12, -2, 8, 6, 40};

    @Test
    void producesExactlyOneThousandTargets() {
        assertEquals(1_000, generator.generate(data, 1_000, 42L).length);
    }

    @Test
    void producesTheSameTargetsForTheSameSeed() {
        assertArrayEquals(generator.generate(data, 1_000, 42L),
                generator.generate(data, 1_000, 42L));
    }

    @Test
    void beginsWithTheFirstMiddleAndLastValues() {
        int[] targets = generator.generate(data, 3, 42L);
        assertArrayEquals(new int[]{12, 8, 40}, targets);
    }

    @Test
    void includesAnAbsentValueAndPreservesTheDataset() {
        int[] original = data.clone();
        int[] targets = generator.generate(data, 10, 42L);
        assertTrue(Arrays.stream(targets).anyMatch(target ->
                Arrays.stream(original).noneMatch(value -> value == target)));
        assertArrayEquals(original, data);
    }

    @Test
    void allowsZeroTargetsAndRejectsInvalidRequests() {
        assertArrayEquals(new int[0], generator.generate(new int[0], 0, 42L));
        assertThrows(IllegalArgumentException.class, () -> generator.generate(data, -1, 42L));
        assertThrows(IllegalArgumentException.class, () -> generator.generate(new int[0], 1, 42L));
    }
}
