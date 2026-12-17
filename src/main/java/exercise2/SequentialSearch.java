package exercise2;

import common.SearchAlgorithm;
import common.SearchResult;

public final class SequentialSearch implements SearchAlgorithm {
    /** Scans from left to right and returns the first matching index. */
    @Override
    public SearchResult search(int[] data, int target) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == target) {
                return new SearchResult(i, i + 1);
            }
        }
        return new SearchResult(-1, data.length);
    }
}
