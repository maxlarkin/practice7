package task1.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BubbleSorter implements Sorter {
    @Override
    public List<Integer> sort(List<Integer> values) {
        List<Integer> result = new ArrayList<>(values);
        for (int end = result.size() - 1; end > 0; end--) {
            boolean swapped = false;
            for (int i = 0; i < end; i++) {
                if (result.get(i) > result.get(i + 1)) {
                    Collections.swap(result, i, i + 1);
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
        return result;
    }
}
