package task1.model;

import java.util.List;

public record SortRequest(SortingAlgorithm algorithm, List<Integer> values) {
    public SortRequest {
        values = List.copyOf(values);
    }
}
