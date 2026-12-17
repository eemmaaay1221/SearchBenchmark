package common;

@FunctionalInterface
public interface SearchAlgorithm {
    /**
     * Searches the supplied array without mutating it. One comparison is counted
     * for each inspected element, and the returned index refers to this array.
     */
    SearchResult search(int[] data, int target);
}
