import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// поиск в ширину
public class BFS {

    // запрет создания объекта алгоритма
    private BFS() { }

    // расстояния и слои от старта
    public static BFSResult search(Graph graph, int start) {
        GraphChecks.requireVertex(graph, start);
        int n = graph.vertexCount();
        // расстояния и предшественники
        int[] distance = new int[n];
        int[] parent = new int[n];
        // непосещённые вершины
        Arrays.fill(distance, -1);
        Arrays.fill(parent, -1);

        // начальная вершина в очереди
        Queue queue = new Queue();
        queue.enqueue(start);
        distance[start] = 0;
        List<Integer> layers = new ArrayList<>();
        // обход в ширину
        while (!queue.isEmpty()) {
            int current = queue.dequeue();
            // подсчёт вершин слоя
            int depth = distance[current];
            if (layers.size() == depth) layers.add(0);
            layers.set(depth, layers.get(depth) + 1);
            graph.forEachOutgoing(
                    current,
                    (to, weight) -> {
                        // непосещённый сосед
                        if (distance[to] == -1) {
                            distance[to] = distance[current] + 1;
                            // запоминание предшественника
                            parent[to] = current;
                            queue.enqueue(to);
                        }
                    }
            );
        }

        // формирование результата
        return new BFSResult(start, distance, parent, layers);
    }
}
