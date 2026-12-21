import java.util.Scanner;

// задача о стоимости переправ
public class Dijkstra2 {
    // ввод переправ, поиск и вывод расстояний
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // вершины, рёбра и старт
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int s = scanner.nextInt();

        // односторонние переправы
        Graph graph = new AdjacencyListGraph(n, true);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), scanner.nextLong());
        }

        // поиск кратчайших путей
        DijkstraResult result = Dijkstra.search(graph, s);
        long[] distance = result.distances();
        // подсчёт недостижимых
        int unreachable = 0;
        StringBuilder output = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) output.append(' ');
            output.append(distance[i]);
            if (distance[i] == -1) unreachable++;
        }
        output.append(" unreachable=").append(unreachable);
        System.out.println(output);
    }
}
