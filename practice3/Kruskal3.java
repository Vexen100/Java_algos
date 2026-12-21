import java.util.Scanner;

// задача о сети датчиков
public class Kruskal3 {
    // ввод сети, построение остова и вывод
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // число вершин и рёбер
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        // рёбра сети
        EdgeGraph graph = new EdgeListGraph(n, false);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), scanner.nextLong());
        }

        // построение остова
        MinimumSpanningForest result = Kruskal.minimumSpanningForest(graph);
        // стоимость и рёбра
        System.out.println("cost=" + result.totalWeight() + " edges=" + result.edges().size());
    }
}
