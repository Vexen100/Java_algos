import java.util.Comparator;
import java.util.NoSuchElementException;

// бинарная минимальная куча
public final class BinaryMinHeap<T> {
    // начальная вместимость кучи
    private static final int DEFAULT_CAPACITY = 8;

    // правило сравнения элементов
    private final Comparator<? super T> comparator;
    // хранение кучи в массиве
    private Object[] elements;
    // число элементов в куче
    private int size;

    // куча стандартной вместимости
    public BinaryMinHeap(Comparator<? super T> comparator) {
        this(comparator, DEFAULT_CAPACITY);
    }

    // создание пустой кучи
    public BinaryMinHeap(Comparator<? super T> comparator, int initialCapacity) {
        if (comparator == null) {
            throw new IllegalArgumentException("comparator must not be null");
        }
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("initialCapacity must be non-negative");
        }
        this.comparator = comparator;
        this.elements = new Object[Math.max(1, initialCapacity)];
    }

    // проверка пустоты кучи
    public boolean isEmpty() { return size == 0; }
    // получение числа элементов
    public int size() { return size; }

    // добавление и подъём элемента
    public void add(T value) {
        if (value == null) {
            throw new IllegalArgumentException("heap does not accept null values");
        }
        ensureCapacity();
        elements[size] = value;
        siftUp(size++);
    }

    // извлечение минимума
    public T removeMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("heap is empty");
        }

        T minimum = elementAt(0);
        size--;
        if (size > 0) {
            // перенос последнего элемента в корень
            elements[0] = elements[size];
            elements[size] = null;
            siftDown(0);
        } else {
            elements[0] = null;
        }
        return minimum;
    }

    // подъём элемента
    private void siftUp(int index) {
        while (index > 0) {
            // индекс родителя
            int parent = (index - 1) / 2;
            if (comparator.compare(elementAt(index), elementAt(parent)) >= 0) return;
            swap(index, parent);
            index = parent;
        }
    }

    // спуск элемента
    private void siftDown(int index) {
        while (true) {
            // индексы потомков
            int left = index * 2 + 1;
            if (left >= size) return;
            int right = left + 1;
            // выбор меньшего потомка
            int smallerChild = right < size
                    && comparator.compare(elementAt(right), elementAt(left)) < 0
                    ? right : left;
            if (comparator.compare(elementAt(index), elementAt(smallerChild)) <= 0) return;
            swap(index, smallerChild);
            index = smallerChild;
        }
    }

    // обмен элементов
    private void swap(int first, int second) {
        Object value = elements[first];
        elements[first] = elements[second];
        elements[second] = value;
    }

    // расширение массива
    private void ensureCapacity() {
        if (size == elements.length) {
            // расширение без переполнения
            int newCapacity = elements.length <= Integer.MAX_VALUE / 2
                    ? elements.length * 2 : Integer.MAX_VALUE;
            if (newCapacity == elements.length) {
                throw new IllegalStateException("heap capacity limit reached");
            }
            Object[] expanded = new Object[newCapacity];
            System.arraycopy(elements, 0, expanded, 0, size);
            elements = expanded;
        }
    }

    // приведение элемента к типу
    @SuppressWarnings("unchecked")
    private T elementAt(int index) {
        return (T) elements[index];
    }
}
