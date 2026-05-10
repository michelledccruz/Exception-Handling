/***************************************************************
 * Name: Michelle Cruz
 * Date: May 10, 2026
 * Assignment: Project 4.2 - Exception Handling
 *
 * Main application class.
 * This program divides two numbers and uses exception handling
 * for non-numeric input and division by zero.
 ***************************************************************/

import java.util.InputMismatchException;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int choice = 0;

        System.out.println("Michelle Cruz - Project Week 4 - Exception Handling");
        System.out.println("Welcome to my calculator exception handling program.");
        System.out.println("This program divides two numbers and handles input errors.");
        System.out.println();

        while (choice != 2) {
            System.out.println("Menu");
            System.out.println("1. Divide two numbers");
            System.out.println("2. Quit");
            System.out.print("Please select an option: ");

            try {
                choice = input.nextInt();

                if (choice == 1) {
                    try {
                        System.out.print("Please enter the first number: ");
                        double num1 = input.nextDouble();

                        System.out.print("Please enter the second number: ");
                        double num2 = input.nextDouble();

                        if (num2 == 0) {
                            throw new ArithmeticException("Cannot divide by zero.");
                        }

                        double result = num1 / num2;
                        System.out.printf("Result: %.2f / %.2f = %.2f%n", num1, num2, result);

                    } catch (InputMismatchException e) {
                        System.out.println(e);
                        System.out.println("Error: Please enter numeric values only.");
                        input.nextLine();

                    } catch (ArithmeticException e) {
                        System.out.println(e);
                        System.out.println("Error: Please enter a second number that is not zero.");
                    }

                } else if (choice == 2) {
                    System.out.println("Thank you for using my calculator.");

                } else {
                    System.out.println("Invalid option. Please try again.");
                }

            } catch (InputMismatchException e) {
                System.out.println(e);
                System.out.println("Error: Please enter a valid menu number.");
                input.nextLine();
            }

            System.out.println();
        }

        input.close();
    }
}