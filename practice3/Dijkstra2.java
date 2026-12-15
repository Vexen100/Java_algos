import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Dijkstra2 {
    private static class Edge {
        int to;
        long weight;

        Edge(int to, long weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    private static class State {
        int vertex;
        long distance;

        State(int vertex, long distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }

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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int s = scanner.nextInt();

        List<List<Edge>> graph = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            graph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            long w = scanner.nextLong();
            if (w < 0) throw new IllegalArgumentException("отрицательный вес");
            graph.get(u).add(new Edge(v, w));
            graph.get(v).add(new Edge(u, w));
        }

        long[] distance = new long[n];
        boolean[] reachable = new boolean[n];
        BinaryMinHeap<State> queue = new BinaryMinHeap<>(
                Comparator.comparingLong((State a) -> a.distance).thenComparingInt(a -> a.vertex));
        reachable[s] = true;
        queue.add(new State(s, 0));

        // алгоритм дейкстры
        while (!queue.isEmpty()) {
            State current = queue.removeMin();
            if (current.distance != distance[current.vertex]) continue;

            for (Edge edge : graph.get(current.vertex)) {
                if (current.distance > Long.MAX_VALUE - edge.weight) continue;
                long next = current.distance + edge.weight;
                if (!reachable[edge.to] || next < distance[edge.to]) {
                    distance[edge.to] = next;
                    reachable[edge.to] = true;
                    queue.add(new State(edge.to, next));
                }
            }
        }

        int unreachable = 0;
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) output.append(' ');
            if (reachable[i]) {
                output.append(distance[i]);
            } else {
                output.append(-1);
                unreachable++;
            }
        }
        output.append(" unreachable=").append(unreachable);
        System.out.println(output);
    }
}
