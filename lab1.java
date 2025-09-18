import java.util.Scanner;

public class lab1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 5. Simple Calculator
        System.out.print("Enter first number: ");
        double x = sc.nextDouble();
        System.out.print("Enter second number: ");
        double y = sc.nextDouble();
        System.out.print("Choose operation (+, -, *, /): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+':
                System.out.println("Result: " + (x + y));
                break;
            case '-':
                System.out.println("Result: " + (x - y));
                break;
            case '*':
                System.out.println("Result: " + (x * y));
                break;
            case '/':
                if (y != 0)
                    System.out.println("Result: " + (x / y));
                else
                    System.out.println("Error! Division by zero.");
                break;
            default:
                System.out.println("Invalid operation!");
        }

        // 6. Print numbers from 1 to N
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        System.out.print("Numbers from 1 to " + n + ": ");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 7. Multiplication table
        System.out.print("Enter a number for multiplication table: ");
        int table = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            System.out.println(table + " x " + i + " = " + (table * i));
        }

        // 8. Factorial of a number
        System.out.print("Enter a number for factorial: ");
        int factNum = sc.nextInt();
        long fact = 1;
        for (int i = 1; i <= factNum; i++) {
            fact *= i;
        }
        System.out.println("Factorial of " + factNum + " = " + fact);

        // 9. Sum of all numbers from 1 to N
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println("Sum of numbers from 1 to " + n + " = " + sum);

    }
}
