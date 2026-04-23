public class VectorIndexOutOfBoundsException extends RuntimeException {
    public VectorIndexOutOfBoundsException(int index) {
        super("Невірний індекс: " + index);
    }
}