package task1.model;

import java.util.List;

public record SortResult(SortingAlgorithm algorithm, List<Integer> source, List<Integer> sorted) {
    public SortResult {
        source = List.copyOf(source);
        sorted = List.copyOf(sorted);
    }
}
