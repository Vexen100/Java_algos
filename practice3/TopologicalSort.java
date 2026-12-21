import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;

// алгоритм кана
public final class TopologicalSort {
    // запрет создания объекта алгоритма
    private TopologicalSort() { }

    // построение порядка зависимостей
    public static TopologicalSortResult sort(Graph graph) {
        GraphChecks.requireGraph(graph);
        if (!graph.isDirected()) {
            throw new IllegalArgumentException("topological sort requires a directed graph");
        }

        int n = graph.vertexCount();
        // входящие степени
        int[] indegree = new int[n];
        for (int vertex = 0; vertex < n; vertex++) {
            graph.forEachOutgoing(vertex, (to, weight) -> indegree[to]++);
        }

        // вершины без зависимостей
        // выбор вершины с меньшим номером
        PriorityQueue<Integer> ready = new PriorityQueue<>();
        for (int vertex = 0; vertex < n; vertex++) {
            if (indegree[vertex] == 0) ready.add(vertex);
        }

        // построение порядка
        List<Integer> order = new ArrayList<>(n);
        while (!ready.isEmpty()) {
            int vertex = ready.remove();
            // выполнение доступного модуля
            order.add(vertex);
            graph.forEachOutgoing(vertex, (to, weight) -> {
                // снятие зависимости
                if (--indegree[to] == 0) ready.add(to);
            });
        }
        // полный порядок или цикл
        return new TopologicalSortResult(order, order.size() == n);
    }
}
