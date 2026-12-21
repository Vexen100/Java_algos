import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// задача о подборе приборов
public class Knapsack3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int capacity = scanner.nextInt();

        // чтение веса и ценности
        List<Item> items = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            items.add(new Item(scanner.nextInt(), scanner.nextLong()));
        }

        // поиск оптимального набора
        KnapsackSolver solver = new KnapsackSolver();
        KnapsackResult result = solver.solve(items, capacity);

        // максимальная суммарная ценность
        System.out.println(result.maxValue);
        // вывод индексов
        for (int i = 0; i < result.selectedItem.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(result.selectedItem.get(i));
        }
        System.out.println();
    }
}
