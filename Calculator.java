import java.util.Scanner;

/*
 * simple calculator program
 */

public class Calculator {

  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    int firstNumber;
    int secondNumber;
    int choice;

    System.out.println("Simple Calculator");
    System.out.println("1. Add");
    System.out.println("2. Subtract");

    System.out.print("Choose option: ");
    choice = input.nextInt();

    System.out.print("Enter first number: ");
    firstNumber = input.nextInt();

    System.out.print("Enter second number: ");
    secondNumber = input.nextInt();

    if (choice == 1) {

      System.out.println("Answer: " + add(firstNumber, secondNumber));

    } else if (choice == 2) {

      System.out.println("Answer: " + subtract(firstNumber, secondNumber));

    } else {

      System.out.println("Invalid option");
    }

    input.close();
  }

  /*
   * Adds two numbers
   */
  public static int add(int a, int b) {

    return a + b;
  }

  /*
   * Subtracts two numbers
   */
  public static int subtract(int a, int b) {

    return a - b;
  }
}