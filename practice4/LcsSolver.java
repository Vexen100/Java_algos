// наибольшая общая подпоследовательность
public class LcsSolver {
    // решение для двух строк
    public LcsResult solve(String a, String b) {
        int n = a.length();
        int m = b.length();
        // длины для префиксов строк
        int[][] dp = new int[n + 1][m + 1];

        // заполнение таблицы
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                // совпадение последних символов
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                } else {
                    // исключение одного символа
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }

        // восстановление подпоследовательности
        StringBuilder sequence = new StringBuilder();
        int i = n;
        int j = m;
        while (i > 0 && j > 0) {
            if (a.charAt(i - 1) == b.charAt(j - 1)) {
                // добавление совпавшего символа
                sequence.append(a.charAt(i - 1));
                i--;
                j--;
            } else if (dp[i - 1][j] >= dp[i][j - 1]) {
                // переход к верхней ячейке
                i--;
            } else {
                // переход к левой ячейке
                j--;
            }
        }

        // разворот восстановленной строки
        return new LcsResult(dp[n][m], sequence.reverse().toString());
    }
}
