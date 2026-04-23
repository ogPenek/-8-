import java.util.Comparator;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестування сортування MyVector ===\n");

        MyVector<String> names = new MyVector<>(10);
        names.add("Banana");
        names.add("Apple");
        names.add("Cherry");
        names.add("Date");

        System.out.println("До сортування:");
        names.print();

        names.sort();
        System.out.println("Після sort() (алфавіт):");
        names.print();

        names.sort(new Comparator<String>() {
            @Override
            public int compare(String s1, String s2) {
                return Integer.compare(s1.length(), s2.length());
            }
        });
        System.out.println("Після sort(Comparator) (за довжиною):");
        names.print();
    }
}