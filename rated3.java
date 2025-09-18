import java.util.Scanner;

public class rated3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter prepared topic A: ");
        int A = sc.nextInt();

        System.out.print("Enter prepared topic B: ");
        int B = sc.nextInt();

        System.out.print("Enter prepared topic C: ");
        int C = sc.nextInt();

        System.out.print("Enter contest topic X: ");
        int X = sc.nextInt();

        if (X == A || X == B || X == C) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}
