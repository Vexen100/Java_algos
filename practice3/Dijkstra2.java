import java.util.Arrays;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Dijkstra2 {
    private record Entry(int vertex, long distance) { }

    private static final class BinaryMinHeap<T> {
        private static final int DEFAULT_CAPACITY = 8;

        private final Comparator<? super T> comparator;
        private Object[] elements;
        private int size;

        public BinaryMinHeap(Comparator<? super T> comparator) {
            this(comparator, DEFAULT_CAPACITY);
        }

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

        public boolean isEmpty() { return size == 0; }

        public void add(T value) {
            if (value == null) {
                throw new IllegalArgumentException("heap does not accept null values");
            }
            ensureCapacity();
            elements[size] = value;
            siftUp(size++);
        }

        public T removeMin() {
            if (isEmpty()) {
                throw new NoSuchElementException("heap is empty");
            }

            T minimum = elementAt(0);
            size--;
            if (size > 0) {
                elements[0] = elements[size];
                elements[size] = null;
                siftDown(0);
            } else {
                elements[0] = null;
            }
            return minimum;
        }

        private void siftUp(int index) {
            while (index > 0) {
                int parent = (index - 1) / 2;
                if (comparator.compare(elementAt(index), elementAt(parent)) >= 0) return;
                swap(index, parent);
                index = parent;
            }
        }

        private void siftDown(int index) {
            while (true) {
                int left = index * 2 + 1;
                if (left >= size) return;
                int right = left + 1;
                int smallerChild = right < size
                        && comparator.compare(elementAt(right), elementAt(left)) < 0
                        ? right : left;
                if (comparator.compare(elementAt(index), elementAt(smallerChild)) <= 0) return;
                swap(index, smallerChild);
                index = smallerChild;
            }
        }

        private void swap(int first, int second) {
            Object value = elements[first];
            elements[first] = elements[second];
            elements[second] = value;
        }

        private void ensureCapacity() {
            if (size == elements.length) {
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

        @SuppressWarnings("unchecked")
        private T elementAt(int index) {
            return (T) elements[index];
        }
    }

    static long[] search(Graph graph, int source) {
        if (source < 0 || source >= graph.vertexCount()) {
            throw new IndexOutOfBoundsException("vertex out of range: " + source);
        }
        validateNonNegativeWeights(graph);

        long[] distance = new long[graph.vertexCount()];
        Arrays.fill(distance, -1);
        distance[source] = 0;

        BinaryMinHeap<Entry> queue = new BinaryMinHeap<>(
                Comparator.comparingLong(Entry::distance).thenComparingInt(Entry::vertex));
        queue.add(new Entry(source, 0));

        // алгоритм дейкстры
        while (!queue.isEmpty()) {
            Entry current = queue.removeMin();
            if (current.distance != distance[current.vertex]) continue;

            graph.forEachOutgoing(current.vertex, (to, weight) -> {
                if (current.distance > Long.MAX_VALUE - weight) return;
                long candidate = current.distance + weight;
                if (distance[to] == -1 || candidate < distance[to]) {
                    distance[to] = candidate;
                    queue.add(new Entry(to, candidate));
                }
            });
        }
        // проверка переполнения
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            if (distance[vertex] == -1) continue;
            graph.forEachOutgoing(vertex, (to, weight) -> {
                if (distance[to] == -1) {
                    throw new ArithmeticException("path length exceeds long range");
                }
            });
        }
        return distance;
    }

    private static void validateNonNegativeWeights(Graph graph) {
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            graph.forEachOutgoing(vertex, (to, weight) -> {
                if (weight < 0) {
                    throw new IllegalArgumentException("отрицательный вес");
                }
            });
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int s = scanner.nextInt();

        Graph graph = new AdjacencyListGraph(n, false);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), scanner.nextLong());
        }

        long[] distance = search(graph, s);
        int unreachable = 0;
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) output.append(' ');
            output.append(distance[i]);
            if (distance[i] == -1) unreachable++;
        }
        output.append(" unreachable=").append(unreachable);
        System.out.println(output);
    }
}
