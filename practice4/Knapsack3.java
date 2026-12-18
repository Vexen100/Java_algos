import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Knapsack3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int capacity = scanner.nextInt();

        List<Item> items = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            items.add(new Item(scanner.nextInt(), scanner.nextLong()));
        }

        KnapsackSolver solver = new KnapsackSolver();
        KnapsackResult result = solver.solve(items, capacity);

        System.out.println(result.maxValue);
        // вывод индексов
        for (int i = 0; i < result.selectedItem.size(); i++) {
            if (i > 0) System.out.print(" ");
            System.out.print(result.selectedItem.get(i));
        }
        System.out.println();
    }
}
