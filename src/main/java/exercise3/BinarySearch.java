package exercise3;

import common.SearchAlgorithm;
import common.SearchResult;
import java.util.Arrays;

public final class BinarySearch implements SearchAlgorithm {
    /** Returns a new array sorted in ascending order. */
    public int[] sortedCopy(int[] data) {
        int[] copy = data.clone();
        Arrays.sort(copy);
        return copy;
    }

    /** Searches already sorted data. Any matching index is valid for duplicates. */
    @Override
    public SearchResult search(int[] data, int target) {
        int left = 0;
        int right = data.length - 1;
        int comparisons = 0;

        while (left <= right) {
            int middle = left + (right - left) / 2;
            comparisons++;

            if (data[middle] == target) {
                return new SearchResult(middle, comparisons);
            }
            if (data[middle] < target) {
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }
        return new SearchResult(-1, comparisons);
    }
}
