import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// рюкзак 0/1
public class KnapsackSolver {
    // оптимальный набор при заданной вместимости
    public KnapsackResult solve(List<Item> items, int capacity) {
        int n = items.size();
        // ценность по предметам и вместимости
        long[][] dp = new long[n + 1][capacity + 1];

        // заполнение таблицы
        for (int i = 1; i <= n; i++) {
            // текущий предмет
            Item item = items.get(i - 1);
            for (int w = 0; w <= capacity; w++) {
                // без предмета
                dp[i][w] = dp[i - 1][w];
                // с предметом
                if (item.weight <= w) {
                    // сумма с проверкой переполнения
                    dp[i][w] = Math.max(dp[i][w],
                            Math.addExact(dp[i - 1][w - item.weight], item.value));
                }
            }
        }

        // восстановление ответа
        List<Integer> selectedItem = new ArrayList<>();
        int w = capacity;
        for (int i = n; i > 0; i--) {
            // предмет улучшил результат
            if (dp[i][w] != dp[i - 1][w]) {
                selectedItem.add(i - 1);
                // остаток вместимости
                w -= items.get(i - 1).weight;
            }
        }

        // исходный порядок
        Collections.reverse(selectedItem);
        return new KnapsackResult(dp[n][capacity], selectedItem);
    }
}
