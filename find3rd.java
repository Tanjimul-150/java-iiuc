import java.util.Scanner;

public class find3rd {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter three digits (a b c): ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        if (a == b) {
            System.out.println("Odd one: " + c);
        } else if (a == c) {
            System.out.println("Odd one: " + b);
        } else {
            System.out.println("Odd one: " + a);
        }
    }
}
