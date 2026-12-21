import java.util.Scanner;

// задача об общих командах
public class Lcs2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String a = scanner.next();
        String b = scanner.next();

        // поиск общей подпоследовательности
        LcsSolver solver = new LcsSolver();
        LcsResult result = solver.solve(a, b);

        // длина и сама подпоследовательность
        System.out.println(result.length);
        System.out.println(result.sequence);
    }
}
