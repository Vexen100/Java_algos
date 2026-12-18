import java.util.Arrays;
import java.util.Comparator;

public final class Dijkstra {
    private Dijkstra() { }

    public static DijkstraResult search(Graph graph, int source) {
        GraphChecks.requireVertex(graph, source);
        validateNonNegativeWeights(graph);

        int n = graph.vertexCount();
        long[] distance = new long[n];
        int[] parent = new int[n];
        boolean[] overflow = new boolean[n];
        Arrays.fill(distance, DijkstraResult.UNREACHABLE);
        Arrays.fill(parent, -1);
        distance[source] = 0;

        BinaryMinHeap<Entry> queue = new BinaryMinHeap<>(
                Comparator.comparingLong(Entry::distance).thenComparingInt(Entry::vertex));
        queue.add(new Entry(source, 0));
        // поиск кратчайших путей
        while (!queue.isEmpty()) {
            Entry current = queue.removeMin(); // ближайшая вершина
            if (current.distance != distance[current.vertex]) continue; // устаревшая запись

            graph.forEachOutgoing(current.vertex, (to, weight) -> {
                long candidate;
                try {
                    candidate = Math.addExact(current.distance, weight);
                } catch (ArithmeticException exception) {
                    // слишком длинный путь
                    overflow[to] = true;
                    return;
                }
                // улучшение расстояния
                if (distance[to] == DijkstraResult.UNREACHABLE || candidate < distance[to]) {
                    distance[to] = candidate;
                    parent[to] = current.vertex;
                    queue.add(new Entry(to, candidate));
                }
            });
        }
        // проверка достижимости
        for (int vertex = 0; vertex < n; vertex++) {
            if (overflow[vertex] && distance[vertex] == DijkstraResult.UNREACHABLE) {
                throw new ArithmeticException("path length exceeds long range");
            }
        }
        return new DijkstraResult(source, distance, parent);
    }

    private static void validateNonNegativeWeights(Graph graph) {
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            graph.forEachOutgoing(vertex, (to, weight) -> {
                if (weight < 0) {
                    throw new IllegalArgumentException("Dijkstra does not support negative weights");
                }
            });
        }
    }

    private record Entry(int vertex, long distance) { }
}
