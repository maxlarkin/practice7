package task1.service;

import task1.exception.InvalidSortRequestException;
import task1.model.SortRequest;
import task1.model.SortingAlgorithm;

import java.util.ArrayList;
import java.util.List;

public class SortRequestParser {
    public SortRequest parse(String request) throws InvalidSortRequestException {
        if (request == null || request.isBlank()) {
            throw new InvalidSortRequestException("Запрос не может быть пустым");
        }

        int separator = request.indexOf(':');
        if (separator < 0) {
            throw new InvalidSortRequestException(
                    "Ожидается формат \"алгоритм: числа\", получено: " + request);
        }

        SortingAlgorithm algorithm = SortingAlgorithm.byTitle(request.substring(0, separator).trim());
        List<Integer> values = parseValues(request.substring(separator + 1));
        return new SortRequest(algorithm, values);
    }

    private List<Integer> parseValues(String text) {
        List<Integer> values = new ArrayList<>();
        for (String token : text.split(",")) {
            String trimmed = token.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            try {
                values.add(Integer.parseInt(trimmed));
            } catch (NumberFormatException e) {
                throw new NumberFormatException("Значение \"" + trimmed + "\" не является целым числом");
            }
        }
        return values;
    }
}
