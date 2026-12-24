package pavlov24.graph;

/** Очередь целых чисел для BFS; её вместимости хватает на все вершины графа. */
final class IntQueue {
    private final int[] values;
    private int head;
    private int tail;

    // выделение массива для очереди
    public IntQueue(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Вместимость не может быть отрицательной");
        values = new int[capacity];
    }

    // проверка пустой очереди
    public boolean isEmpty() { return head == tail; }

    // добавление в конец очереди
    public void add(int value) {
        if (tail == values.length) throw new IllegalStateException("Очередь переполнена");
        values[tail++] = value;
    }

    // извлечение из начала очереди
    public int remove() {
        if (isEmpty()) throw new IllegalStateException("Очередь пуста");
        return values[head++];
    }
}
