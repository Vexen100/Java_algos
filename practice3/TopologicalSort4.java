import java.util.List;
import java.util.Scanner;

// задача о сборке проекта
public class TopologicalSort4 {
    // ввод зависимостей и вывод порядка
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // число модулей и зависимостей
        int n = scanner.nextInt();
        int m = scanner.nextInt();
        // зависимости модулей
        Graph graph = new AdjacencyListGraph(n, true);
        for (int i = 0; i < m; i++) {
            graph.addEdge(scanner.nextInt(), scanner.nextInt(), 1);
        }

        // построение порядка сборки
        TopologicalSortResult result = TopologicalSort.sort(graph);
        List<Integer> order = result.order();
        // проверка цикла
        if (!result.acyclic()) {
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
