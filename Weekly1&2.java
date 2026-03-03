/*************************************************
 * WEEK 1 & 2 JAVA PRACTICE PROBLEMS
 * Covers:
 * Comments, Data Types, Variables, Operators,
 * Operator Precedence, Type Conversion,
 * User Input, Best Coding Practices
 *************************************************/

import java.util.Scanner;

/* =========================================
   LEVEL 1 PRACTICE PROBLEMS
   ========================================= */

/*
 * Program 1: Add Two Numbers
 * Concepts: Variables, Data Types, Arithmetic Operator
 */
class AddTwoNumbers {

    public static void main(String[] args) {

        int number1 = 10;
        int number2 = 20;

        int sum = number1 + number2;

        System.out.println("Sum = " + sum);
    }
}

/*
 * Program 2: Area of Rectangle
 * Concepts: double, Variables, Arithmetic Operator
 */
class RectangleArea {

    public static void main(String[] args) {

        double length = 5.5;
        double width = 4.0;

        double area = length * width;

        System.out.println("Area of Rectangle = " + area);
    }
}

/*
 * Program 3: Operator Precedence
 * Concepts: Operator precedence (* before +)
 */
class OperatorPrecedenceExample {

    public static void main(String[] args) {

        int result = 10 + 5 * 2;

        System.out.println("Result = " + result);
    }
}

/*
 * Program 4: Type Conversion
 * Concepts: Implicit type casting
 */
class TypeConversionExample {

    public static void main(String[] args) {

        int number = 25;
        double convertedNumber = number;

        System.out.println("Converted Value = " + convertedNumber);
    }
}

/* =========================================
   LEVEL 2 PRACTICE PROBLEMS
   ========================================= */

/*
 * Program 5: User Input – Sum of Two Numbers
 * Concepts: Scanner, User Input, Arithmetic
 */
class UserInputSum {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = input.nextInt();

        System.out.print("Enter second number: ");
        int num2 = input.nextInt();

        int sum = num1 + num2;

        System.out.println("Sum = " + sum);
    }
}

/*
 * Program 6: Average of Three Numbers
 * Concepts: Scanner, Variables, Arithmetic
 */
class AverageOfThreeNumbers {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double num1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = input.nextDouble();

        System.out.print("Enter third number: ");
        double num3 = input.nextDouble();

        double average = (num1 + num2 + num3) / 3;

        System.out.println("Average = " + average);
    }
}

/* =========================================
   LEVEL 3 PRACTICE PROBLEM
   ========================================= */

/*
 * Program 7: Simple Calculator
 * Concepts: User Input, Variables, Arithmetic Operators
 */
class SimpleCalculator {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double number1 = input.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = input.nextDouble();

        double sum = number1 + number2;
        double difference = number1 - number2;
        double product = number1 * number2;
        double division = number1 / number2;

        System.out.println("Sum = " + sum);
        System.out.println("Difference = " + difference);
        System.out.println("Product = " + product);
        System.out.println("Division = " + division);
    }
}
