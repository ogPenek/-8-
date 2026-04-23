import java.util.Comparator;

public class MyVector<E> {
    private Object[] data;
    private int size;

    public MyVector(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new InvalidCapacityException(initialCapacity);
        }
        this.data = new Object[initialCapacity];
        this.size = 0;
    }

    public void add(E element) {
        ensureCapacity();
        data[size++] = element;
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        if (index < 0 || index >= size) {
            throw new VectorIndexOutOfBoundsException(index);
        }
        return (E) data[index];
    }

    public void remove(int index) throws EmptyVectorException {
        if (size == 0) {
            throw new EmptyVectorException();
        }
        if (index < 0 || index >= size) {
            throw new VectorIndexOutOfBoundsException(index);
        }

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--size] = null; 
    }

    @SuppressWarnings("unchecked")
    public void sort() {
        if (size <= 1) return;
        
        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                Comparable<E> current = (Comparable<E>) data[j];
                if (current.compareTo((E) data[j + 1]) > 0) {
                    swap(j, j + 1);
                }
            }
        }
    }

    @SuppressWarnings("unchecked")
    public void sort(Comparator<? super E> comparator) {
        if (size <= 1) return;

        for (int i = 0; i < size - 1; i++) {
            for (int j = 0; j < size - i - 1; j++) {
                if (comparator.compare((E) data[j], (E) data[j + 1]) > 0) {
                    swap(j, j + 1);
                }
            }
        }
    }

    private void swap(int i, int j) {
        Object temp = data[i];
        data[i] = data[j];
        data[j] = temp;
    }


    public int size() {
        return size;
    }

    public void print() {
        System.out.print("[ ");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println("] (size: " + size + ")");
    }

    private void ensureCapacity() {
        if (size == data.length) {
            int newCap = (data.length == 0) ? 10 : data.length * 2;
            Object[] newData = new Object[newCap];
            System.arraycopy(data, 0, newData, 0, size);
            data = newData;
        }
    }
}