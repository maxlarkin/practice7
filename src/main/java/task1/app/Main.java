package task1.app;

import task1.exception.InvalidSortRequestException;
import task1.exception.ValueOutOfRangeException;
import task1.model.SortRequest;
import task1.model.SortResult;
import task1.service.SortRequestParser;
import task1.service.SortService;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        SortRequestParser parser = new SortRequestParser();
        SortService service = new SortService();

        List<String> requests = args.length > 0 ? List.of(args) : demoRequests();
        for (String request : requests) {
            System.out.println("Запрос: " + request);
            try {
                SortRequest sortRequest = parser.parse(request);
                SortResult result = service.sort(sortRequest.algorithm(), sortRequest.values());
                System.out.printf("%s (%s): %s -> %s%n",
                        result.algorithm().title(),
                        result.algorithm().complexity(),
                        result.source(),
                        result.sorted());
            } catch (InvalidSortRequestException e) {
                System.out.println("Ошибка запроса: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Ошибка значения: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Недопустимые данные: " + e.getMessage());
            } catch (ValueOutOfRangeException e) {
                System.out.println("Нарушено правило: " + e.getMessage());
            }
            System.out.println();
        }
    }

    private static List<String> demoRequests() {
        return List.of(
                "Пузырьковая сортировка: 5, -2, 9, 1, 5",
                "Сортировка выбором: 3, 1, 2",
                "Быстрая сортировка: 1, 2, 3",
                "Пузырьковая сортировка: 4, два, 8",
                "Сортировка выбором 1, 2, 3",
                "Пузырьковая сортировка: 10, 5000, 20",
                "Сортировка выбором:"
        );
    }
}
