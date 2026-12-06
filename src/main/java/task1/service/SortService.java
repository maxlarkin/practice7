package task1.service;

import task1.exception.ValueOutOfRangeException;
import task1.model.SortResult;
import task1.model.SortingAlgorithm;

import java.util.List;

public class SortService {
    public static final int MIN_VALUE = -1000;
    public static final int MAX_VALUE = 1000;

    public SortResult sort(SortingAlgorithm algorithm, List<Integer> values) {
        if (algorithm == null) {
            throw new IllegalArgumentException("Алгоритм сортировки не задан");
        }
        if (values == null || values.isEmpty()) {
            throw new IllegalArgumentException("Список значений не может быть пустым");
        }
        validateRange(values);

        Sorter sorter = switch (algorithm) {
            case SELECTION -> new SelectionSorter();
            case BUBBLE -> new BubbleSorter();
        };
        return new SortResult(algorithm, values, sorter.sort(values));
    }

    private void validateRange(List<Integer> values) {
        for (int value : values) {
            if (value < MIN_VALUE || value > MAX_VALUE) {
                throw new ValueOutOfRangeException(value, MIN_VALUE, MAX_VALUE);
            }
        }
    }
}
