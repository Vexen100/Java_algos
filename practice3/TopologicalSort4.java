import java.util.ArrayList;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Scanner;

public class TopologicalSort4 {
    static List<Integer> sort(Graph graph) {
        if (!graph.isDirected()) {
            throw new IllegalArgumentException("topological sort requires a directed graph");
        }
        int n = graph.vertexCount();
        int[] indegree = new int[n];
        for (int vertex = 0; vertex < n; vertex++) {
            graph.forEachOutgoing(vertex, (to, weight) -> indegree[to]++);
        }

        PriorityQueue<Integer> ready = new PriorityQueue<>();
        for (int vertex = 0; vertex < n; vertex++) {
            if (indegree[vertex] == 0) ready.add(vertex);
        }

        // алгоритм кана
        List<Integer> order = new ArrayList<>(n);
        while (!ready.isEmpty()) {
            int vertex = ready.remove();
            order.add(vertex);
            graph.forEachOutgoing(vertex, (to, weight) -> {
                if (--indegree[to] == 0) ready.add(to);
            });
        }
        return order;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        Graph graph = new AdjacencyListGraph(n, true);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), 1);
        }

        List<Integer> order = sort(graph);
        if (order.size() != n) {
            System.out.println("CYCLE");
        } else {
            StringBuilder output = new StringBuilder();
            for (int i = 0; i < order.size(); i++) {
                if (i > 0) output.append(' ');
                output.append(order.get(i));
            }
            System.out.println(output);
        }
    }
}
