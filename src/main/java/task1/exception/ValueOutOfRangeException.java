package task1.exception;

public class ValueOutOfRangeException extends RuntimeException {
    public ValueOutOfRangeException(int value, int min, int max) {
        super("Значение " + value + " выходит за допустимый диапазон [" + min + "; " + max + "]");
    }
}
