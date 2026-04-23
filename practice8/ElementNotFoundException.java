public class ElementNotFoundException extends Exception {
    public ElementNotFoundException(Object element) {
        super("Об'єкт '" + element + "' не знайдено у векторі!");
    }
}