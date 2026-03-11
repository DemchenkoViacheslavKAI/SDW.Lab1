import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.setOut(new PrintStream(System.out, true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, StandardCharsets.UTF_8));

        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        Random random = new Random();

        int rows = 4, cols = 2;
        int[][] A = new int[rows][cols];

        // Заповнення матриці випадковими числами від -10 до 10
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                A[i][j] = random.nextInt(21) - 10;

        System.out.print("Введіть змінну Y: ");
        int Y = scanner.nextInt();

        // Підрахунок кількості елементів менших за Y
        int count = 0;
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                if (A[i][j] < Y) count++;

        // Формування масиву B
        int[] B = new int[count];
        int idx = 0;
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                if (A[i][j] < Y) B[idx++] = A[i][j];

        // Добуток елементів масиву B
        long product = 1;
        for (int val : B) product *= val;

        // Виведення матриці A
        System.out.println("\nМатриця A:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++)
                System.out.printf("%6d", A[i][j]);
            System.out.println();
        }

        // Виведення масиву B
        System.out.print("\nМасив B: ");
        if (count == 0) {
            System.out.println("(порожній — немає елементів менших за Y)");
        } else {
            for (int val : B) System.out.print(val + " ");
            System.out.println();
        }

        // Виведення добутку
        if (count > 0)
            System.out.println("\nДобуток елементів масиву B: " + product);
        else
            System.out.println("\nДобуток не визначений (масив B порожній).");

        scanner.close();
    }
}
