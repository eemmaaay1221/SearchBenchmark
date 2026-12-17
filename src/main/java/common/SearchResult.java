package common;

/** A zero-based index (or -1 for a miss) and the number of elements inspected. */
public record SearchResult(int index, int comparisons) {
}
