package task1.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class SelectionSorter implements Sorter {
    @Override
    public List<Integer> sort(List<Integer> values) {
        List<Integer> result = new ArrayList<>(values);
        for (int start = 0; start < result.size() - 1; start++) {
            int minimum = start;
            for (int i = start + 1; i < result.size(); i++) {
                if (result.get(i) < result.get(minimum)) {
                    minimum = i;
                }
            }
            Collections.swap(result, start, minimum);
        }
        return result;
    }
}
