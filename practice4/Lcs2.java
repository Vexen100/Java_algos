import java.util.Scanner;

public class Lcs2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String a = scanner.next();
        String b = scanner.next();

        LcsSolver solver = new LcsSolver();
        LcsResult result = solver.solve(a, b);

        System.out.println(result.length);
        System.out.println(result.sequence);
    }
}
