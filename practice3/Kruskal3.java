import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class Kruskal3 {
    private static class Edge {
        int u;
        int v;
        long weight;

        Edge(int u, int v, long weight) {
            this.u = u;
            this.v = v;
            this.weight = weight;
        }
    }

    private static class DSU {
        private final int[] parent;
        private final byte[] rank;

        DSU(int n) {
            parent = new int[n];
            rank = new byte[n];
            for (int i = 0; i < n; i++) parent[i] = i;
        }

        int find(int v) {
            if (parent[v] != v) parent[v] = find(parent[v]);
            return parent[v];
        }

        boolean union(int u, int v) {
            int rootFirst = find(u);
            int rootSecond = find(v);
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

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        Edge[] edges = new Edge[m];
        for (int i = 0; i < m; i++) {
            edges[i] = new Edge(scanner.nextInt(), scanner.nextInt(), scanner.nextLong());
        }

        Arrays.sort(edges, Comparator.comparingLong((Edge e) -> e.weight)
                .thenComparingInt(e -> e.u).thenComparingInt(e -> e.v));
        DSU dsu = new DSU(n);
        long cost = 0;
        int selected = 0;

        // алгоритм краскала
        for (Edge edge : edges) {
            if (dsu.union(edge.u, edge.v)) {
                cost = Math.addExact(cost, edge.weight);
                selected++;
            }
        }

        System.out.println("cost=" + cost + " edges=" + selected);
    }
}
