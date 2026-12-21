import java.util.Scanner;

// задача о путях в сетке
public class GridPaths1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();

        // чтение клеток сетки
        char[][] grid = new char[rows][cols];
        for (int i = 0; i < rows; i++) {
            String line = scanner.next();
            for (int j = 0; j < cols; j++) {
                grid[i][j] = line.charAt(j);
            }
        }

        // подсчёт путей
        GridPathsSolver solver = new GridPathsSolver();
        System.out.println(solver.solve(grid));
    }
}
