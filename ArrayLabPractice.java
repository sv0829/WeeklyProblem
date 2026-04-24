import java.util.Scanner;

public class ArrayLabPractice {

    public static void main(String[] args) {

        // Scanner for user input
        Scanner scanner = new Scanner(System.in);

        // ============================
        // 1. CREATE AND ACCESS 1D ARRAY
        // ============================
        System.out.println("Enter size of array:");

        int size = scanner.nextInt();

        // Input validation
        if (size <= 0) {
            System.err.println("Error: Size must be greater than 0");
            System.exit(0);
        } 

        int[] numbers = new int[size];

        // ============================
        // 2. INPUT VALUES INTO ARRAY
        // ============================
        System.out.println("Enter " + size + " elements:");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }

        // ============================
        // 3. DISPLAY ARRAY USING LOOP
        // ============================
        System.out.println("Array Elements:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.println("Index " + i + ": " + numbers[i]);
        }

        // ============================
        // 4. MODIFY ARRAY VALUES
        // ============================
        System.out.println("Modifying array: Multiplying each element by 2");

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = numbers[i] * 2;
        }

        // Display modified array
        System.out.println("Modified Array:");

        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();

        // ============================
        // 5. FIND SUM USING LENGTH PROPERTY
        // ============================
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        System.out.println("Sum of elements: " + sum);

        // ============================
        // 6. 2D ARRAY (MATRIX)
        // ============================
        System.out.println("\nEnter rows for matrix:");
        int rows = scanner.nextInt();

        System.out.println("Enter columns for matrix:");
        int cols = scanner.nextInt();

        // Validation
        if (rows <= 0 || cols <= 0) {
            System.err.println("Error: Rows and Columns must be > 0");
            System.exit(0);
        }

        int[][] matrix = new int[rows][cols];

        // ============================
        // 7. INPUT MATRIX VALUES
        // ============================
        System.out.println("Enter matrix elements:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        // ============================
        // 8. DISPLAY MATRIX
        // ============================
        System.out.println("Matrix:");

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }

        // ============================
        // 9. FIND SUM OF MATRIX
        // ============================
        int matrixSum = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                matrixSum += matrix[i][j];
            }
        }

        System.out.println("Sum of matrix elements: " + matrixSum);

        // ============================
        // 10. FIND MAX ELEMENT IN MATRIX
        // ============================
        int max = matrix[0][0];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                }
            }
        }

        System.out.println("Maximum element in matrix: " + max);

        // Close scanner
        scanner.close();
    }
} 