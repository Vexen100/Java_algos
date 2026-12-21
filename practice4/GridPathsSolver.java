// подсчёт путей по сетке
public class GridPathsSolver {
    // решение для заданной сетки
    public long solve(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        // число путей до каждой клетки
        long[][] dp = new long[rows][cols];

        // начальная клетка
        dp[0][0] = 1;

        // заполнение таблицы
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                // пропуск препятствий и старта
                if (grid[i][j] == '#' || (i == 0 && j == 0)) continue;

                // пути сверху и слева
                if (i > 0) dp[i][j] += dp[i - 1][j];
                if (j > 0) dp[i][j] += dp[i][j - 1];
            }
        }

        // пути до финиша
        return dp[rows - 1][cols - 1];
    }
}
