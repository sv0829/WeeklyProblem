/*************************************************
 * WEEK 3 & 4 JAVA CONTROL FLOW PRACTICE
 * Covers:
 * - boolean data type
 * - if / else if / else
 * - logical operators
 * - for & while loops
 * - break & continue
 * - switch statement
 *************************************************/

import java.util.Scanner;

/* =========================================
   LEVEL 1 PRACTICE PROBLEMS
   ========================================= */

/*
 * Program 1: Check Even or Odd
 * Concepts: if-else, boolean expression
 */
class EvenOrOdd {

    public static void main(String[] args) {

        int number = 10;
        boolean isEven = (number % 2 == 0);

        if (isEven) {
            System.out.println("Number is Even");
        } else {
            System.out.println("Number is Odd");
        }
    }
}

/*
 * Program 2: Check Voting Eligibility
 * Concepts: if-else, relational operator
 */
class VotingEligibility {

    public static void main(String[] args) {

        int age = 19;

        if (age >= 18) {
            System.out.println("Eligible to Vote");
        } else {
            System.out.println("Not Eligible to Vote");
        }
    }
}

/*
 * Program 3: Largest of Two Numbers
 * Concepts: if-else, comparison operators
 */
class LargestOfTwo {

    public static void main(String[] args) {

        int number1 = 25;
        int number2 = 40;

        if (number1 > number2) {
            System.out.println("Number1 is larger");
        } else {
            System.out.println("Number2 is larger");
        }
    }
}

/*
 * Program 4: Print Numbers using for Loop
 * Concepts: for loop
 */
class ForLoopExample {

    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            System.out.println("Value of i = " + i);
        }
    }
}

/* =========================================
   LEVEL 2 PRACTICE PROBLEMS
   ========================================= */

/*
 * Program 5: Check Grade using else-if ladder
 * Concepts: if, else if, else
 */
class GradeCalculator {

    public static void main(String[] args) {

        int marks = 78;

        if (marks >= 90) {
            System.out.println("Grade A");
        } else if (marks >= 75) {
            System.out.println("Grade B");
        } else if (marks >= 60) {
            System.out.println("Grade C");
        } else {
            System.out.println("Fail");
        }
    }
}

/*
 * Program 6: while Loop with continue
 * Concepts: while loop, continue
 */
class WhileLoopContinue {

    public static void main(String[] args) {

        int number = 0;

        while (number < 5) {
            number++;

            if (number == 3) {
                continue; // skip number 3
            }

            System.out.println("Number = " + number);
        }
    }
}

/* =========================================
   LEVEL 3 PRACTICE PROBLEM
   ========================================= */

/*
 * Program 7: Menu-driven Program using switch
 * Concepts: switch statement, break
 */
class SwitchExample {

    public static void main(String[] args) {

        int choice = 2;

        switch (choice) {

            case 1:
                System.out.println("Option 1 Selected");
                break;

            case 2:
                System.out.println("Option 2 Selected");
                break;

            case 3:
                System.out.println("Option 3 Selected");
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}  