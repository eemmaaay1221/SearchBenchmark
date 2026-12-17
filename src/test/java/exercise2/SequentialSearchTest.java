package exercise2;

import common.SearchResult;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

@Disabled("Enable when Exercise 2 is implemented")
class SequentialSearchTest {
    private final SequentialSearch search = new SequentialSearch();

    @Test
    void findsTheFirstElementWithOneComparison() {
        assertEquals(new SearchResult(0, 1), search.search(new int[]{4, 1, 9}, 4));
    }

    @Test
    void returnsTheFirstMatchingIndexForDuplicates() {
        assertEquals(new SearchResult(1, 2), search.search(new int[]{4, 9, 9}, 9));
    }

    @Test
    void countsAllComparisonsForTheLastElement() {
        assertEquals(new SearchResult(2, 3), search.search(new int[]{4, 1, 9}, 9));
    }

    @Test
    void countsAllComparisonsForAMiss() {
        assertEquals(new SearchResult(-1, 3), search.search(new int[]{4, 1, 9}, 8));
    }

    @Test
    void countsZeroComparisonsForAnEmptyArray() {
        assertEquals(new SearchResult(-1, 0), search.search(new int[0], 8));
    }
}
