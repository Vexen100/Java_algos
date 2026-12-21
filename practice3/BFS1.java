import java.util.Scanner;

// задача о переходах между этажами
public class BFS1 {
    // ввод графа, поиск и вывод ответа
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // параметры графа и поиска
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        int s = scanner.nextInt();
        int t = scanner.nextInt();

        // двусторонние переходы
        Graph graph = new AdjacencyListGraph(n, false);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), 1);
        }

        // запуск обхода
        BFSResult result = BFS.search(graph, s);
        // расстояние и слои
        StringBuilder output = new StringBuilder();
        output.append("distance=").append(result.distanceTo(t)).append(" layers=");
        for (int i = 0; i < result.layers().size(); i++) {
            if (i > 0) output.append(',');
            output.append(result.layers().get(i));
        }
        System.out.println(output);
    }
}
