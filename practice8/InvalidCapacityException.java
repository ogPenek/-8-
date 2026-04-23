public class InvalidCapacityException extends RuntimeException {
    public InvalidCapacityException(int capacity) {
        super("Помилка: Початкова місткість не може бути: " + capacity);
    }
}