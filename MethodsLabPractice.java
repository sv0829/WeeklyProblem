import java.util.Scanner;

public class MethodsLabPractice {

    // ============================
    // STATIC METHOD (Addition)
    // ============================
    public static int addNumbers(int a, int b) {
        return a + b;
    }

    // ============================
    // METHOD USED MULTIPLE TIMES
    // ============================
    public static void printLine() {
        System.out.println("----------------------------");
    }

    // ============================
    // DYNAMIC METHOD (User Input Based)
    // ============================
    public static int findMax(int a, int b, int c) {
        int maxValue = a;

        if (b > maxValue) {
            maxValue = b;
        }
        if (c > maxValue) {
            maxValue = c;
        }

        return maxValue;
    }

    // ============================
    // RECURSIVE METHOD (Factorial)
    // ============================
    public static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // ============================
    // RECURSIVE METHOD (Fibonacci)
    // ============================
    public static int fibonacci(int n) {
        if (n <= 1) {
            return n;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    // ============================
    // USING MATH CLASS
    // ============================
    public static void mathOperations(double num1, double num2) {

        System.out.println("Power: " + Math.pow(num1, num2));
        System.out.println("Square Root: " + Math.sqrt(num1));
        System.out.println("Maximum: " + Math.max(num1, num2));
        System.out.println("Minimum: " + Math.min(num1, num2));
        System.out.println("Random Number: " + Math.random());
    }

    // ============================
    // MAIN METHOD
    // ============================
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        printLine();
        System.out.println("ENTER TWO NUMBERS:");
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();

        // Using static method
        int sum = addNumbers(num1, num2);
        System.out.println("Sum: " + sum);

        printLine();

        // Dynamic method
        System.out.println("ENTER THIRD NUMBER:");
        int num3 = scanner.nextInt();

        int max = findMax(num1, num2, num3);
        System.out.println("Maximum: " + max);

        printLine();

        // Recursive method - factorial
        System.out.println("ENTER NUMBER FOR FACTORIAL:");
        int factNum = scanner.nextInt();

        if (factNum < 0) {
            System.err.println("Error: Factorial not defined for negative numbers");
            System.exit(0);
        }

        int factResult = factorial(factNum);
        System.out.println("Factorial: " + factResult);

        printLine();

        // Recursive method - Fibonacci
        System.out.println("ENTER POSITION FOR FIBONACCI:");
        int fibNum = scanner.nextInt();

        if (fibNum < 0) {
            System.err.println("Error: Invalid input for Fibonacci");
            System.exit(0);
        }

        int fibResult = fibonacci(fibNum);
        System.out.println("Fibonacci: " + fibResult);

        printLine();

        // Math class usage
        System.out.println("MATH OPERATIONS:");
        mathOperations(num1, num2);

        printLine();

        scanner.close();
    }
}