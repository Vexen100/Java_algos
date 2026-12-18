import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class KnapsackSolver {
    public KnapsackResult solve(List<Item> items, int capacity) {
        int n = items.size();
        long[][] dp = new long[n + 1][capacity + 1];

        // заполнение таблицы
        for (int i = 1; i <= n; i++) {
            Item item = items.get(i - 1);
            for (int w = 0; w <= capacity; w++) {
                // без предмета
                dp[i][w] = dp[i - 1][w];
                // с предметом
                if (item.weight <= w) {
                    dp[i][w] = Math.max(dp[i][w],
                            Math.addExact(dp[i - 1][w - item.weight], item.value));
                }
            }
        }

        // восстановление ответа
        List<Integer> selectedItem = new ArrayList<>();
        int w = capacity;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selectedItem.add(i - 1);
                w -= items.get(i - 1).weight;
            }
        }

        // исходный порядок
        Collections.reverse(selectedItem);
        return new KnapsackResult(dp[n][capacity], selectedItem);
    }
}
