import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BFS {

    private BFS() { }

    public static BFSResult search(Graph graph, int start) {
        GraphChecks.requireVertex(graph, start);
        int n = graph.vertexCount();
        int[] distance = new int[n];
        int[] parent = new int[n];
        Arrays.fill(distance, -1);
        Arrays.fill(parent, -1);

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
                            parent[to] = current;
                            queue.enqueue(to);
                        }
                    }
            );
        }

        return new BFSResult(start, distance, parent, layers);
    }
}
