package exercise3;

import common.SearchResult;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@Disabled("Enable when Exercise 3 is implemented")
class BinarySearchTest {
    private final BinarySearch search = new BinarySearch();

    @Test
    void sortsACopyAndPreservesTheOriginalArray() {
        int[] data = {9, -4, 1, 1};
        int[] sorted = search.sortedCopy(data);
        assertNotSame(data, sorted);
        assertArrayEquals(new int[]{-4, 1, 1, 9}, sorted);
        assertArrayEquals(new int[]{9, -4, 1, 1}, data);
    }

    @Test
    void findsTheMiddleElementWithOneComparison() {
        assertEquals(new SearchResult(1, 1), search.search(new int[]{1, 3, 9}, 3));
    }

    @Test
    void findsEitherEndpointWithTwoComparisons() {
        int[] data = {1, 3, 9};
        assertEquals(new SearchResult(0, 2), search.search(data, 1));
        assertEquals(new SearchResult(2, 2), search.search(data, 9));
    }

    @Test
    void returnsAMissAfterCheckingTwoMidpoints() {
        assertEquals(new SearchResult(-1, 2), search.search(new int[]{1, 3, 9}, 2));
    }

    @Test
    void countsZeroComparisonsForAnEmptyArray() {
        assertEquals(new SearchResult(-1, 0), search.search(new int[0], 2));
    }
}
