import java.util.Scanner;

public class Kruskal3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) return;

        int n = scanner.nextInt();
        int m = scanner.nextInt();
        EdgeGraph graph = new EdgeListGraph(n, false);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), scanner.nextLong());
        }

        MinimumSpanningForest result = Kruskal.minimumSpanningForest(graph);
        System.out.println("cost=" + result.totalWeight() + " edges=" + result.edges().size());
    }
}
