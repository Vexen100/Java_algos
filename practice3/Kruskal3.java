import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Kruskal3 {
    private static class DisjointSetUnion {
        private final int[] parent;
        private final byte[] rank;

        DisjointSetUnion(int size) {
            parent = new int[size];
            rank = new byte[size];
            for (int i = 0; i < size; i++) parent[i] = i;
        }

        int find(int value) {
            if (parent[value] != value) parent[value] = find(parent[value]);
            return parent[value];
        }

        boolean union(int first, int second) {
            int rootFirst = find(first);
            int rootSecond = find(second);
            if (rootFirst == rootSecond) return false;
            if (rank[rootFirst] < rank[rootSecond]) {
                parent[rootFirst] = rootSecond;
            } else if (rank[rootFirst] > rank[rootSecond]) {
                parent[rootSecond] = rootFirst;
            } else {
                parent[rootSecond] = rootFirst;
                rank[rootFirst]++;
            }
            return true;
        }
    }

    record Result(long cost, int edges) { }

    static Result minimumSpanningForest(EdgeGraph graph) {
        if (graph.isDirected()) {
            throw new IllegalArgumentException("Kruskal requires an undirected graph");
        }
        List<WeightedEdge> sortedEdges = new ArrayList<>();
        graph.forEachEdge(sortedEdges::add);
        sortedEdges.sort(Comparator.comparingLong(WeightedEdge::weight)
                .thenComparingInt(WeightedEdge::from)
                .thenComparingInt(WeightedEdge::to));

        DisjointSetUnion dsu = new DisjointSetUnion(graph.vertexCount());
        long cost = 0;
        int selected = 0;

        // алгоритм краскала
        for (WeightedEdge edge : sortedEdges) {
            if (dsu.union(edge.from(), edge.to())) {
                cost = Math.addExact(cost, edge.weight());
                selected++;
            }
        }
        return new Result(cost, selected);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        EdgeGraph graph = new EdgeListGraph(n, false);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), scanner.nextLong());
        }

        Result result = minimumSpanningForest(graph);
        System.out.println("cost=" + result.cost() + " edges=" + result.edges());
    }
}
