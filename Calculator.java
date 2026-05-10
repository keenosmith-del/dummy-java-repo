import java.util.Scanner;

/*
 * simple calculator program
 */

public class Calculator {

  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    int n1;
    int n2;
    int choice;

    System.out.println("Simple Calculator");
    System.out.println("1. Add");
    System.out.println("2. Subtract");

    System.out.print("Choose option: ");
    choice = input.nextInt();

    System.out.print("Enter first number: ");
    n1 = input.nextInt();

    System.out.print("Enter second number: ");
    n2 = input.nextInt();

    if (choice == 1) {

      System.out.println("Answer: " + add(n1, n2));

    } else if (choice == 2) {

      System.out.println("Answer: " + subtract(n1, n2));

    } else {

      System.out.println("Invalid option");
    }

    input.close();
  }

  public static int add(int a, int b) {

    return a + b;
  }

  public static int subtract(int a, int b) {

    return a - b;
  }
}