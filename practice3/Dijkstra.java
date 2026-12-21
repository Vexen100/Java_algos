import java.util.Arrays;
import java.util.Comparator;

// алгоритм дейкстры
public final class Dijkstra {
    // запрет создания объекта алгоритма
    private Dijkstra() { }

    // кратчайшие пути от старта
    public static DijkstraResult search(Graph graph, int source) {
        GraphChecks.requireVertex(graph, source);
        validateNonNegativeWeights(graph);

        int n = graph.vertexCount();
        // расстояния и предшественники
        long[] distance = new long[n];
        int[] parent = new int[n];
        // вершины, до которых найден слишком длинный путь
        boolean[] overflow = new boolean[n];
        // начальные расстояния
        Arrays.fill(distance, DijkstraResult.UNREACHABLE);
        Arrays.fill(parent, -1);
        distance[source] = 0;

        // приоритет по расстоянию и номеру
        BinaryMinHeap<Entry> queue = new BinaryMinHeap<>(
                Comparator.comparingLong(Entry::distance).thenComparingInt(Entry::vertex));
        queue.add(new Entry(source, 0));
        // поиск кратчайших путей
        while (!queue.isEmpty()) {
            Entry current = queue.removeMin(); // ближайшая вершина
            if (current.distance != distance[current.vertex]) continue; // устаревшая запись

            graph.forEachOutgoing(current.vertex, (to, weight) -> {
                long candidate;
                // сложение с проверкой переполнения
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
                    // новая запись в куче
                    queue.add(new Entry(to, candidate));
                }
            });
        }
        // ошибка только если не найден путь в пределах long
        for (int vertex = 0; vertex < n; vertex++) {
            if (overflow[vertex] && distance[vertex] == DijkstraResult.UNREACHABLE) {
                // нет представимого пути
                throw new ArithmeticException("path length exceeds long range");
            }
        }
        return new DijkstraResult(source, distance, parent);
    }

    // проверка неотрицательных весов
    private static void validateNonNegativeWeights(Graph graph) {
        for (int vertex = 0; vertex < graph.vertexCount(); vertex++) {
            graph.forEachOutgoing(vertex, (to, weight) -> {
                if (weight < 0) {
                    throw new IllegalArgumentException("Dijkstra does not support negative weights");
                }
            });
        }
    }

    // запись кучи: номер вершины и текущее расстояние
    private record Entry(int vertex, long distance) { }
}
